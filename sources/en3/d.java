package en3;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Bundle;
import com.tencent.mm.plugin.licence.model.CardInfo;
import com.tencent.mm.plugin.licence.model.LibCardRecog;
import com.tencent.mm.plugin.scanner.view.ScanCardRectView;
import com.tencent.mm.plugin.scanner.view.n;
import com.tencent.mm.plugin.scanner.view.q;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import lc5.h;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final long f222237d;

    /* renamed from: e */
    public byte[] f222238e;

    /* renamed from: f */
    public Point f222239f;

    /* renamed from: g */
    public int f222240g;

    /* renamed from: h */
    public final boolean[] f222241h = new boolean[4];

    /* renamed from: i */
    public final /* synthetic */ f f222242i;

    public d(f fVar, long j16) {
        this.f222242i = fVar;
        this.f222237d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iRecognizeCardProcess;
        synchronized (this.f222242i.f222245b) {
            f fVar = this.f222242i;
            fVar.f222251h = true;
            if (this.f222237d != fVar.f222248e) {
                fVar.f222251h = false;
                return;
            }
            if (!((HashMap) fVar.f222244a).isEmpty()) {
                byte[] bArr = (byte[]) ((HashMap) this.f222242i.f222244a).get("param_preview_data");
                this.f222238e = Arrays.copyOf(bArr, bArr.length);
                this.f222239f = new Point((Point) ((HashMap) this.f222242i.f222244a).get("param_camera_resolution"));
                this.f222240g = ((Integer) ((HashMap) this.f222242i.f222244a).get("param_camera_rotation")).intValue();
                ((HashMap) this.f222242i.f222244a).clear();
            }
            f fVar2 = this.f222242i;
            e eVar = fVar2.f222249f;
            long j16 = fVar2.f222248e;
            ScanCardRectView scanCardRectView = ((n) eVar).f150596e;
            if (j16 == scanCardRectView.f150521p) {
                scanCardRectView.k(10L);
            }
            CardInfo cardInfo = new CardInfo(this.f222242i.f222255l.width(), this.f222242i.f222255l.height());
            synchronized (this.f222242i.f222246c) {
                byte[] bArr2 = this.f222238e;
                if (bArr2 == null || bArr2.length <= 0) {
                    iRecognizeCardProcess = 0;
                } else {
                    System.currentTimeMillis();
                    if (this.f222240g % 180 != 0) {
                        Point point = this.f222239f;
                        int i16 = ((point.x * point.y) * 3) / 2;
                        boolean z16 = h.f297479a;
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i16);
                        ByteBuffer byteBufferC = h.c(this.f222238e);
                        Point point2 = this.f222239f;
                        h.a(byteBufferAllocateDirect, byteBufferC, point2.x, point2.y);
                        byte[] bArrF = h.f(byteBufferAllocateDirect);
                        Point point3 = this.f222239f;
                        int i17 = point3.x;
                        int i18 = point3.y;
                        Rect rect = this.f222242i.f222255l;
                        iRecognizeCardProcess = LibCardRecog.recognizeCardProcess(bArrF, i17, i18, rect.left, rect.top, rect.height(), this.f222242i.f222255l.width(), cardInfo, this.f222241h);
                    } else {
                        byte[] bArr3 = this.f222238e;
                        Point point4 = this.f222239f;
                        int i19 = point4.y;
                        int i26 = point4.x;
                        Rect rect2 = this.f222242i.f222255l;
                        iRecognizeCardProcess = LibCardRecog.recognizeCardProcess(bArr3, i19, i26, rect2.left, rect2.top, rect2.height(), this.f222242i.f222255l.width(), cardInfo, this.f222241h);
                    }
                    System.currentTimeMillis();
                    Arrays.toString(this.f222241h);
                    f fVar3 = this.f222242i;
                    fVar3.f222253j++;
                    if (fVar3.c() && this.f222242i.f222253j < 60) {
                        iRecognizeCardProcess = 2;
                    }
                }
            }
            if (this.f222240g % 180 != 0) {
                boolean[] zArr = this.f222241h;
                boolean z17 = zArr[0];
                zArr[0] = zArr[2];
                zArr[2] = z17;
                boolean z18 = zArr[1];
                zArr[1] = zArr[3];
                zArr[3] = z18;
            }
            synchronized (this.f222242i.f222245b) {
                long j17 = this.f222237d;
                f fVar4 = this.f222242i;
                if (j17 == fVar4.f222248e) {
                    Bundle bundle = new Bundle();
                    bundle.putBooleanArray("param_card_edge", this.f222241h);
                    e eVar2 = this.f222242i.f222249f;
                    if (eVar2 != null) {
                        ((n) eVar2).a(this.f222237d, bundle);
                    }
                    if (iRecognizeCardProcess != 1) {
                        f fVar5 = this.f222242i;
                        fVar5.f222251h = false;
                        f.a(fVar5);
                        return;
                    }
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inSampleSize = 1;
                    byte[] bArr4 = cardInfo.bitmapData;
                    int i27 = cardInfo.bitmapLen;
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(options);
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i27));
                    arrayList.add(0);
                    arrayList.add(bArr4);
                    Object obj = new Object();
                    Collections.reverse(arrayList);
                    ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/scanner/card/decoder/LicenseCardDecodeQueue$DecodeLicenseCardTask", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                    Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), (BitmapFactory.Options) arrayList.get(3));
                    ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/plugin/scanner/card/decoder/LicenseCardDecodeQueue$DecodeLicenseCardTask", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BIILandroid/graphics/BitmapFactory$Options;)Landroid/graphics/Bitmap;");
                    Bitmap.Config config = Bitmap.Config.ARGB_8888;
                    ArrayList arrayList2 = new ArrayList();
                    arrayList2.add(Boolean.TRUE);
                    arrayList2.add(config);
                    Collections.reverse(arrayList2);
                    ie0.a.d(bitmapDecodeByteArray, arrayList2.toArray(), "com/tencent/mm/plugin/scanner/card/decoder/LicenseCardDecodeQueue$DecodeLicenseCardTask", "run", "()V", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                    Bitmap bitmapCopy = bitmapDecodeByteArray.copy((Bitmap.Config) arrayList2.get(0), ((Boolean) arrayList2.get(1)).booleanValue());
                    ie0.a.e(bitmapDecodeByteArray, bitmapCopy, "com/tencent/mm/plugin/scanner/card/decoder/LicenseCardDecodeQueue$DecodeLicenseCardTask", "run", "()V", "android/graphics/Bitmap_EXEC_", "copy", "(Landroid/graphics/Bitmap$Config;Z)Landroid/graphics/Bitmap;");
                    if (this.f222242i.c() && 1 == this.f222242i.f222252i) {
                        byte[] bArrF2 = this.f222238e;
                        if (this.f222240g % 180 != 0) {
                            Point point5 = this.f222239f;
                            int i28 = ((point5.x * point5.y) * 3) / 2;
                            boolean z19 = h.f297479a;
                            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i28);
                            ByteBuffer byteBufferC2 = h.c(this.f222238e);
                            Point point6 = this.f222239f;
                            h.a(byteBufferAllocateDirect2, byteBufferC2, point6.x, point6.y);
                            bArrF2 = h.f(byteBufferAllocateDirect2);
                        }
                        byte[] bArr5 = bArrF2;
                        try {
                            Point point7 = this.f222239f;
                            YuvImage yuvImage = new YuvImage(bArr5, 17, point7.y, point7.x, null);
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            yuvImage.compressToJpeg(this.f222242i.f222255l, 40, byteArrayOutputStream);
                            byte[] byteArray = byteArrayOutputStream.toByteArray();
                            int length = byteArray.length;
                            ArrayList arrayList3 = new ArrayList();
                            arrayList3.add(Integer.valueOf(length));
                            arrayList3.add(0);
                            arrayList3.add(byteArray);
                            Object obj2 = new Object();
                            Collections.reverse(arrayList3);
                            ie0.a.d(obj2, arrayList3.toArray(), "com/tencent/mm/plugin/scanner/card/decoder/LicenseCardDecodeQueue$DecodeLicenseCardTask", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                            Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray((byte[]) arrayList3.get(0), ((Integer) arrayList3.get(1)).intValue(), ((Integer) arrayList3.get(2)).intValue());
                            ie0.a.e(obj2, bitmapDecodeByteArray2, "com/tencent/mm/plugin/scanner/card/decoder/LicenseCardDecodeQueue$DecodeLicenseCardTask", "run", "()V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                            bitmapCopy = bitmapDecodeByteArray2;
                        } catch (RuntimeException unused) {
                        }
                    }
                    if (bitmapCopy == null) {
                        f fVar6 = this.f222242i;
                        fVar6.f222251h = false;
                        f.a(fVar6);
                        return;
                    }
                    bitmapCopy.getWidth();
                    bitmapCopy.getHeight();
                    Bundle bundle2 = new Bundle();
                    bundle2.putByteArray("param_card_bitmap", x.b(bitmapCopy, 80));
                    e eVar3 = this.f222242i.f222249f;
                    long j18 = this.f222237d;
                    ScanCardRectView scanCardRectView2 = ((n) eVar3).f150596e;
                    long j19 = scanCardRectView2.f150521p;
                    if (j18 == j19) {
                        m2.j("MicroMsg.ScanCardRectView", "license decode success %s", Long.valueOf(j19));
                        scanCardRectView2.p();
                        q qVar = scanCardRectView2.f150524s;
                        if (qVar != null) {
                            qVar.a(j18, bundle2);
                        }
                    }
                    this.f222242i.f222251h = false;
                } else {
                    fVar4.f222251h = false;
                    f.a(fVar4);
                }
            }
        }
    }
}
