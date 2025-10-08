package en3;

import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.YuvImage;
import android.os.Bundle;
import com.tencent.mm.plugin.scanner.view.ScanCardRectView;
import com.tencent.mm.plugin.scanner.view.i;
import com.tencent.mm.plugin.scanner.view.q;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.HashMap;
import lc5.h;

/* loaded from: classes13.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final long f222219d;

    /* renamed from: e, reason: collision with root package name */
    public byte[] f222220e;

    /* renamed from: f, reason: collision with root package name */
    public Point f222221f;

    /* renamed from: g, reason: collision with root package name */
    public int f222222g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c f222223h;

    public b(c cVar, long j16) {
        this.f222223h = cVar;
        this.f222219d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f222223h.f222227b) {
            c cVar = this.f222223h;
            boolean z16 = true;
            cVar.f222233h = true;
            if (this.f222219d != cVar.f222230e) {
                cVar.f222233h = false;
                return;
            }
            if (((HashMap) cVar.f222226a).isEmpty()) {
                c cVar2 = this.f222223h;
                a aVar = cVar2.f222231f;
                if (aVar != null) {
                    long j16 = cVar2.f222230e;
                    ScanCardRectView scanCardRectView = ((i) aVar).f150574a;
                    if (j16 == scanCardRectView.f150521p) {
                        scanCardRectView.k(0L);
                    }
                }
                this.f222223h.f222233h = false;
                return;
            }
            byte[] bArr = (byte[]) ((HashMap) this.f222223h.f222226a).get("param_preview_data");
            this.f222220e = Arrays.copyOf(bArr, bArr.length);
            this.f222221f = new Point((Point) ((HashMap) this.f222223h.f222226a).get("param_camera_resolution"));
            this.f222222g = ((Integer) ((HashMap) this.f222223h.f222226a).get("param_camera_rotation")).intValue();
            ((HashMap) this.f222223h.f222226a).clear();
            c cVar3 = this.f222223h;
            a aVar2 = cVar3.f222231f;
            if (aVar2 != null) {
                long j17 = cVar3.f222230e;
                ScanCardRectView scanCardRectView2 = ((i) aVar2).f150574a;
                if (j17 == scanCardRectView2.f150521p) {
                    scanCardRectView2.k(10L);
                }
            }
            synchronized (this.f222223h.f222228c) {
                int iWidth = ((this.f222223h.f222235j.width() * this.f222223h.f222235j.height()) * 3) / 2;
                boolean z17 = h.f297479a;
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(iWidth);
                byte[] bArr2 = this.f222220e;
                Point point = this.f222221f;
                int i16 = point.x;
                int i17 = point.y;
                Rect rect = this.f222223h.f222235j;
                int i18 = rect.left;
                int i19 = rect.top;
                int iWidth2 = rect.width();
                int iHeight = this.f222223h.f222235j.height();
                com.tencent.wechat.aff.iam_scan.c cVar4 = com.tencent.wechat.aff.iam_scan.c.f202782b;
                int iG = cVar4.g(h.c(bArr2), byteBufferAllocateDirect, i16, i17, i18, i19, iWidth2, iHeight);
                this.f222223h.f222236k++;
                m2.j("MicroMsg.BankCardDetectQueue", "yuv crop ret %d", Integer.valueOf(iG));
                if (iG == 0) {
                    if ((byteBufferAllocateDirect == null ? -1 : cVar4.d(byteBufferAllocateDirect)) != 1) {
                        z16 = false;
                    }
                    if (z16) {
                        byte[] bArr3 = this.f222220e;
                        Point point2 = this.f222221f;
                        YuvImage yuvImage = new YuvImage(bArr3, 17, point2.x, point2.y, null);
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        yuvImage.compressToJpeg(this.f222223h.f222235j, 80, byteArrayOutputStream);
                        float fHeight = 448.0f / (this.f222222g % 180 != 0 ? this.f222223h.f222235j.height() : this.f222223h.f222235j.width());
                        Bitmap bitmapV0 = x.v0(x.C(byteArrayOutputStream.toByteArray()), this.f222222g, fHeight, fHeight);
                        if (bitmapV0 != null) {
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("param_card_bitmap", bitmapV0);
                            a aVar3 = this.f222223h.f222231f;
                            if (aVar3 != null) {
                                long j18 = this.f222219d;
                                ScanCardRectView scanCardRectView3 = ((i) aVar3).f150574a;
                                long j19 = scanCardRectView3.f150521p;
                                if (j18 == j19) {
                                    m2.j("MicroMsg.ScanCardRectView", "bankcard decode success %s", Long.valueOf(j19));
                                    scanCardRectView3.p();
                                    q qVar = scanCardRectView3.f150524s;
                                    if (qVar != null) {
                                        qVar.a(j18, bundle);
                                    }
                                }
                            }
                            this.f222223h.f222233h = false;
                            return;
                        }
                    }
                }
                c cVar5 = this.f222223h;
                cVar5.f222233h = false;
                c.a(cVar5);
            }
        }
    }
}
