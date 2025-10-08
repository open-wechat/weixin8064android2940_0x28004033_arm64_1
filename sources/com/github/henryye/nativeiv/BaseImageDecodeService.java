package com.github.henryye.nativeiv;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import com.github.henryye.nativeiv.api.IImageDecodeService;
import com.github.henryye.nativeiv.bitmap.BitmapType;
import com.github.henryye.nativeiv.bitmap.IBitmap;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ThreadPoolExecutor;
import t7.e;
import t7.i;
import t7.l;
import t7.o;
import t7.q;
import t7.s;
import u7.b;
import u7.d;
import w7.g;
import w7.h;
import x7.c;

/* loaded from: classes8.dex */
public class BaseImageDecodeService implements IImageDecodeService {
    private static final String TAG = "BaseImageDecodeService";
    private c mFallbackImageStreamFetcher;
    private final x7.a mHttpImageStreamFetcher;
    private LinkedList<c> mImageStreamFetcherList;
    private boolean mIsTrackInitImages = false;
    private b mDecodeSlave = null;
    private final List<d> mDecodeEventListeners = new LinkedList();
    private final d mCompactDecodeEventListener = new t7.b(this, null);

    public BaseImageDecodeService() {
        x7.a aVar = new x7.a();
        this.mHttpImageStreamFetcher = aVar;
        this.mImageStreamFetcherList = new LinkedList<>();
        addImageStreamFetcher(aVar, false);
        setBitmapDecodeSlave(new e());
    }

    private Bitmap.CompressFormat ensureCompressFormat(String str) {
        return "image/webp".equals(str) ? Bitmap.CompressFormat.WEBP : ("image/jpeg".equals(str) || "image/jpg".equals(str)) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
    }

    private int ensureQuality(float f16) {
        if (f16 < 0.0f || f16 > 1.0f) {
            f16 = 0.92f;
        }
        return (int) (f16 * 100.0f);
    }

    private void runInThreadPool(Object obj, Runnable runnable) {
        if (this.mHttpImageStreamFetcher.accept(obj)) {
            ((ThreadPoolExecutor) o.INSTANCE.f361947d).execute(runnable);
        } else {
            ((ThreadPoolExecutor) o.INSTANCE.f361948e).execute(runnable);
        }
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void addDecodeEventListener(d dVar) {
        this.mDecodeEventListeners.add(dVar);
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void addImageStreamFetcher(c cVar, boolean z16) {
        g.b(TAG, "hy: %d adding stream fetcher: %s %b", Integer.valueOf(hashCode()), cVar.getClass().getSimpleName(), Boolean.valueOf(z16));
        if (z16) {
            this.mFallbackImageStreamFetcher = cVar;
        } else {
            this.mImageStreamFetcherList.push(cVar);
        }
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public String encodeToBase64(Bitmap bitmap, int i16, float f16) throws IOException {
        if (bitmap != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0 && !bitmap.isRecycled()) {
            Bitmap.CompressFormat compressFormatEnsureCompressFormat = ensureCompressFormat(i16);
            int iEnsureQuality = ensureQuality(f16);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            boolean zCompress = bitmap.compress(compressFormatEnsureCompressFormat, iEnsureQuality, byteArrayOutputStream);
            try {
                byteArrayOutputStream.close();
            } catch (IOException e16) {
                g.a(TAG, "base64_encode IOException e %s", e16.toString());
                zCompress = false;
            }
            if (zCompress && byteArrayOutputStream.size() > 0) {
                return Base64.encodeToString(byteArrayOutputStream.toByteArray(), 2);
            }
            g.a(TAG, "base64_encode Bitmap compress error.", new Object[0]);
        }
        return null;
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public byte[] encodeToBuffer(Bitmap bitmap, int i16, float f16) throws IOException {
        if (bitmap != null && bitmap.getWidth() != 0 && bitmap.getHeight() != 0 && !bitmap.isRecycled()) {
            Bitmap.CompressFormat compressFormatEnsureCompressFormat = ensureCompressFormat(i16);
            int iEnsureQuality = ensureQuality(f16);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            boolean zCompress = bitmap.compress(compressFormatEnsureCompressFormat, iEnsureQuality, byteArrayOutputStream);
            try {
                byteArrayOutputStream.close();
            } catch (IOException e16) {
                g.a(TAG, "encodeToBuffer IOException e %s", e16.toString());
                zCompress = false;
            }
            if (zCompress && byteArrayOutputStream.size() > 0) {
                return byteArrayOutputStream.toByteArray();
            }
            g.a(TAG, "encodeToBuffer Bitmap compress error.", new Object[0]);
        }
        return null;
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void forceSetUseType(BitmapType bitmapType) {
        ((e) this.mDecodeSlave).f361933d = bitmapType;
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public Bitmap getBitmap(int i16, int i17) {
        s sVar;
        if (s.f361949b == null) {
            synchronized (s.class) {
                if (s.f361949b == null) {
                    s.f361949b = new s();
                }
                sVar = s.f361949b;
            }
        } else {
            sVar = s.f361949b;
        }
        ((q) sVar.f361950a).getClass();
        g.b("MiroMsg.MBBitmapPool", "hy: dummy getTask", new Object[0]);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i17));
        arrayList.add(Integer.valueOf(i16));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/github/henryye/nativeiv/MBBitmapPool$DefaultBitmapPoolInstance", "get", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/github/henryye/nativeiv/MBBitmapPool$DefaultBitmapPoolInstance", "get", "(II)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        return bitmapCreateBitmap;
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void init() {
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void loadBitmapAsync(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        loadBitmapAsync(str, new ImageDecodeConfig());
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public IBitmap loadBitmapSync(Object obj, ImageDecodeConfig imageDecodeConfig) {
        c next;
        ImageDecodeConfig imageDecodeConfig2 = imageDecodeConfig == null ? new ImageDecodeConfig() : imageDecodeConfig;
        Iterator<c> it = this.mImageStreamFetcherList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (next.accept(obj)) {
                break;
            }
        }
        if (next == null) {
            next = this.mFallbackImageStreamFetcher;
        }
        c cVar = next;
        if (cVar == null) {
            g.a(TAG, "No fit image stream fetcher found for %s", obj.toString());
            return null;
        }
        b bVar = this.mDecodeSlave;
        if (bVar != null) {
            e eVar = (e) bVar;
            if (!eVar.f361935f) {
                String string = obj.toString();
                u7.a aVar = new u7.a();
                int i16 = eVar.f361930a;
                aVar.f370402d = eVar.f361931b;
                aVar.f370401c = i16;
                aVar.f370405g = cVar.a();
                try {
                    x7.b bVarB = cVar.b(obj, imageDecodeConfig2);
                    if (bVarB.f421181a == null || !TextUtils.isEmpty(bVarB.f421182b)) {
                        aVar.f370406h = bVarB.f421182b;
                        eVar.f361934e.b(string, u7.c.NOT_EXIST, aVar);
                    } else {
                        InputStream inputStream = bVarB.f421181a;
                        l lVarA = eVar.a(eVar.f361932c, aVar);
                        lVarA.f361939a = eVar.f361933d;
                        lVarA.f361941c = eVar.f361934e;
                        IBitmap iBitmap = lVarA.f361940b;
                        if (iBitmap != null) {
                            iBitmap.recycle();
                        }
                        v7.d dVarA = inputStream != null ? lVarA.a(inputStream) : null;
                        if (dVarA == null) {
                            eVar.f361934e.b(string, u7.c.PRE_DECODE_ERROR, aVar);
                            return null;
                        }
                        long j16 = dVarA.f379573b;
                        aVar.f370404f = j16;
                        long j17 = dVarA.f379574c;
                        aVar.f370403e = j17;
                        if (dVarA.f379572a == v7.c.UNKNOWN) {
                            eVar.f361934e.b(string, u7.c.UNSUPPORTED_IMG_FORMAT, aVar);
                        } else {
                            if (j16 <= eVar.f361930a && j17 <= eVar.f361931b) {
                                eVar.b(lVarA, string, inputStream, imageDecodeConfig2, dVarA);
                                return lVarA.f361940b;
                            }
                            eVar.f361934e.b(string, u7.c.HUGE_SIZE, aVar);
                            lVarA.f361940b.recycle();
                        }
                    }
                } catch (Exception e16) {
                    eVar.f361934e.b(string, u7.c.THROW_EXCEPTION, aVar);
                    g.c("DefaultBitmapDecoder", e16, "ImageDecoder(%s) decode path[%s]", cVar, obj.toString());
                }
                return null;
            }
        }
        g.f389486a.w(TAG, "BitmapDecodeSlave destroyed", new Object[0]);
        return null;
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void release() {
        b bVar = this.mDecodeSlave;
        if (bVar != null) {
            e eVar = (e) bVar;
            eVar.f361935f = true;
            i iVar = eVar.f361932c;
            int i16 = 0;
            while (true) {
                SparseArray sparseArray = iVar.f361937b;
                if (i16 >= sparseArray.size()) {
                    break;
                }
                Map map = (Map) sparseArray.get(sparseArray.keyAt(i16));
                if (map != null) {
                    Iterator it = map.values().iterator();
                    while (it.hasNext()) {
                        ((v7.b) it.next()).destroy();
                    }
                }
                i16++;
            }
            Map map2 = iVar.f361936a;
            if (map2 != null) {
                Iterator it5 = ((HashMap) map2).values().iterator();
                while (it5.hasNext()) {
                    ((v7.b) it5.next()).destroy();
                }
            }
            this.mDecodeSlave = null;
        }
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void releaseBitmap(Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        g.b(TAG, "recycle because releaseBitmap", new Object[0]);
        bitmap.recycle();
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void removeDecodeEventListener(d dVar) {
        this.mDecodeEventListeners.remove(dVar);
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void removeImageStreamFetcher(c cVar, boolean z16) {
        g.b(TAG, "hy: %d removing stream fetcher: %s %b", Integer.valueOf(hashCode()), cVar.getClass().getSimpleName(), Boolean.valueOf(z16));
        if (z16) {
            this.mFallbackImageStreamFetcher = null;
        } else {
            this.mImageStreamFetcherList.remove(cVar);
        }
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void setBitmapDecodeSlave(b bVar) {
        this.mDecodeSlave = bVar;
        ((e) bVar).f361934e = this.mCompactDecodeEventListener;
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void setIdKeyReportDelegate(h hVar) {
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void setKvReportDelegate(w7.i iVar) {
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void setMaxDecodeDimension(int i16, int i17) {
        e eVar = (e) this.mDecodeSlave;
        eVar.f361930a = i16;
        eVar.f361931b = i17;
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void setNetworkTimeout(int i16, int i17) {
        x7.a aVar = this.mHttpImageStreamFetcher;
        aVar.getClass();
        if (i16 <= 0 || i17 <= 0) {
            return;
        }
        aVar.f421179a = i16;
        aVar.f421180b = i17;
        g.b("NativeImageHttpFetcher", "Http Timeout Set: connection[%d] read[%d]", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void loadBitmapAsync(String str, ImageDecodeConfig imageDecodeConfig) {
        loadBitmapAsync((Object) str, imageDecodeConfig);
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public void loadBitmapAsync(Object obj, ImageDecodeConfig imageDecodeConfig) {
        if (imageDecodeConfig == null) {
            imageDecodeConfig = new ImageDecodeConfig();
        }
        runInThreadPool(obj, new t7.d(this, obj, imageDecodeConfig));
    }

    private Bitmap.CompressFormat ensureCompressFormat(int i16) {
        if (i16 == 1) {
            return Bitmap.CompressFormat.WEBP;
        }
        if (i16 != 2) {
            return Bitmap.CompressFormat.PNG;
        }
        return Bitmap.CompressFormat.JPEG;
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public IBitmap loadBitmapSync(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        return loadBitmapSync(str, new ImageDecodeConfig());
    }

    @Override // com.github.henryye.nativeiv.api.IImageDecodeService
    public IBitmap loadBitmapSync(String str, ImageDecodeConfig imageDecodeConfig) {
        return loadBitmapSync((Object) str, imageDecodeConfig);
    }
}
