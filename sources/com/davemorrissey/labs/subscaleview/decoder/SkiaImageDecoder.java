package com.davemorrissey.labs.subscaleview.decoder;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import com.davemorrissey.labs.subscaleview.view.SubsamplingScaleImageView;
import com.tencent.mm.sdk.platformtools.x8;
import ie0.a;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import je0.c;

/* loaded from: classes6.dex */
public class SkiaImageDecoder implements ImageDecoder {
    private static final String ASSET_PREFIX = "file:///android_asset/";
    private static final String FILE_PREFIX = "file://";
    private static final String RESOURCE_PREFIX = "android.resource://";
    private byte _hellAccFlag_;
    private final Bitmap.Config bitmapConfig;

    public SkiaImageDecoder() {
        this(null);
    }

    @Override // com.davemorrissey.labs.subscaleview.decoder.ImageDecoder
    public Bitmap decode(Context context, Uri uri) throws Throwable {
        Bitmap bitmapDecodeFile;
        int iO;
        String string = uri.toString();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = this.bitmapConfig;
        if (string.startsWith(RESOURCE_PREFIX)) {
            String authority = uri.getAuthority();
            Resources resources = context.getPackageName().equals(authority) ? context.getResources() : context.getPackageManager().getResourcesForApplication(authority);
            List<String> pathSegments = uri.getPathSegments();
            int size = pathSegments.size();
            if (size == 2 && pathSegments.get(0).equals("drawable")) {
                iO = resources.getIdentifier(pathSegments.get(1), "drawable", authority);
            } else if (size == 1 && TextUtils.isDigitsOnly(pathSegments.get(0))) {
                try {
                    iO = x8.O(pathSegments.get(0), 0);
                } catch (NumberFormatException unused) {
                }
            } else {
                iO = 0;
            }
            Resources resources2 = context.getResources();
            ArrayList arrayList = new ArrayList();
            arrayList.add(options);
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(Integer.valueOf(iO));
            arrayList.add(resources2);
            Object obj = new Object();
            Collections.reverse(arrayList);
            a.d(obj, arrayList.toArray(), "com/davemorrissey/labs/subscaleview/decoder/SkiaImageDecoder", "decode", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            bitmapDecodeFile = BitmapFactory.decodeResource((Resources) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), (BitmapFactory.Options) arrayList.get(2));
            a.e(obj, bitmapDecodeFile, "com/davemorrissey/labs/subscaleview/decoder/SkiaImageDecoder", "decode", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeResource", "(Landroid/content/res/Resources;ILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
        } else {
            InputStream inputStream = null;
            if (string.startsWith(ASSET_PREFIX)) {
                InputStream inputStreamOpen = context.getAssets().open(string.substring(22));
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(options);
                arrayList2.add(null);
                arrayList2.add(inputStreamOpen);
                Object obj2 = new Object();
                Collections.reverse(arrayList2);
                a.d(obj2, arrayList2.toArray(), "com/davemorrissey/labs/subscaleview/decoder/SkiaImageDecoder", "decode", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                bitmapDecodeFile = BitmapFactory.decodeStream((InputStream) arrayList2.get(0), (Rect) arrayList2.get(1), (BitmapFactory.Options) arrayList2.get(2));
                a.e(obj2, bitmapDecodeFile, "com/davemorrissey/labs/subscaleview/decoder/SkiaImageDecoder", "decode", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            } else if (string.startsWith(FILE_PREFIX)) {
                String strSubstring = string.substring(7);
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(options);
                arrayList3.add(strSubstring);
                Object obj3 = new Object();
                Collections.reverse(arrayList3);
                a.d(obj3, arrayList3.toArray(), "com/davemorrissey/labs/subscaleview/decoder/SkiaImageDecoder", "decode", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                bitmapDecodeFile = BitmapFactory.decodeFile((String) arrayList3.get(0), (BitmapFactory.Options) arrayList3.get(1));
                a.e(obj3, bitmapDecodeFile, "com/davemorrissey/labs/subscaleview/decoder/SkiaImageDecoder", "decode", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeFile", "(Ljava/lang/String;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
            } else {
                try {
                    InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
                    try {
                        ArrayList arrayList4 = new ArrayList();
                        arrayList4.add(options);
                        arrayList4.add(null);
                        arrayList4.add(inputStreamOpenInputStream);
                        Object obj4 = new Object();
                        Collections.reverse(arrayList4);
                        a.d(obj4, arrayList4.toArray(), "com/davemorrissey/labs/subscaleview/decoder/SkiaImageDecoder", "decode", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                        Bitmap bitmapDecodeStream = BitmapFactory.decodeStream((InputStream) arrayList4.get(0), (Rect) arrayList4.get(1), (BitmapFactory.Options) arrayList4.get(2));
                        a.e(obj4, bitmapDecodeStream, "com/davemorrissey/labs/subscaleview/decoder/SkiaImageDecoder", "decode", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "android/graphics/BitmapFactory_EXEC_", "decodeStream", "(Ljava/io/InputStream;Landroid/graphics/Rect;Landroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                        if (inputStreamOpenInputStream != null) {
                            try {
                                inputStreamOpenInputStream.close();
                            } catch (Exception unused2) {
                            }
                        }
                        bitmapDecodeFile = bitmapDecodeStream;
                    } catch (Throwable th6) {
                        th = th6;
                        inputStream = inputStreamOpenInputStream;
                        if (inputStream != null) {
                            try {
                                inputStream.close();
                            } catch (Exception unused3) {
                            }
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                }
            }
        }
        if (bitmapDecodeFile != null) {
            return bitmapDecodeFile;
        }
        throw new RuntimeException("Skia image region decoder returned null bitmap - image format may not be supported");
    }

    public SkiaImageDecoder(Bitmap.Config config) {
        Bitmap.Config preferredBitmapConfig = SubsamplingScaleImageView.getPreferredBitmapConfig();
        if (config != null) {
            this.bitmapConfig = config;
        } else if (preferredBitmapConfig != null) {
            this.bitmapConfig = preferredBitmapConfig;
        } else {
            this.bitmapConfig = Bitmap.Config.RGB_565;
        }
    }
}
