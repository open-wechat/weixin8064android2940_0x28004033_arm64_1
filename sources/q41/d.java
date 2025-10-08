package q41;

import com.tencent.mm.plugin.appbrand.jsapi.camera.AppBrandCameraView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.qbar.QbarNative$QBarPoint;
import p41.e0;
import p41.t;
import p41.u;

/* loaded from: classes13.dex */
public class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f333049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f333050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f333051f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ byte[] f333052g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ QbarNative$QBarPoint f333053h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f333054i;

    public d(b bVar, int i16, String str, int i17, int i18, byte[] bArr, QbarNative$QBarPoint qbarNative$QBarPoint) {
        this.f333054i = bVar;
        this.f333049d = i16;
        this.f333050e = str;
        this.f333051f = i18;
        this.f333052g = bArr;
        this.f333053h = qbarNative$QBarPoint;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f333054i.f333035b;
        if (eVar != null) {
            String str = this.f333050e;
            int i16 = this.f333051f;
            byte[] bArr = this.f333052g;
            QbarNative$QBarPoint qbarNative$QBarPoint = this.f333053h;
            u uVar = (u) ((h) eVar).f333055a;
            if (uVar.f324190b.compareAndSet(false, true)) {
                x3.i(new t(uVar), uVar.f324191c);
                if (qbarNative$QBarPoint != null && uVar.f324199k % 4 == 0) {
                    m2.j("MicroMsg.AppBrandCameraView", "x: %f, y: %f, w: %f, h: %f; x0:%f, x1:%f, x2:%f, x3:%f, y0:%f, y1:%f, y2:%f, y3:%f", Float.valueOf(qbarNative$QBarPoint.f201847x0), Float.valueOf(qbarNative$QBarPoint.f201851y0), Float.valueOf(qbarNative$QBarPoint.f201848x1 - qbarNative$QBarPoint.f201847x0), Float.valueOf(qbarNative$QBarPoint.f201854y3 - qbarNative$QBarPoint.f201851y0), Float.valueOf(qbarNative$QBarPoint.f201847x0), Float.valueOf(qbarNative$QBarPoint.f201848x1), Float.valueOf(qbarNative$QBarPoint.f201849x2), Float.valueOf(qbarNative$QBarPoint.f201850x3), Float.valueOf(qbarNative$QBarPoint.f201851y0), Float.valueOf(qbarNative$QBarPoint.f201852y1), Float.valueOf(qbarNative$QBarPoint.f201853y2), Float.valueOf(qbarNative$QBarPoint.f201854y3));
                    uVar.f324199k++;
                }
                int i17 = this.f333049d;
                AppBrandCameraView appBrandCameraView = uVar.f324200l;
                if (i17 == 1) {
                    e0.u(appBrandCameraView.f75651e, appBrandCameraView.getCameraId(), "qrcode", i16, str, bArr, qbarNative$QBarPoint);
                } else if (i17 != 2) {
                    m2.s("MicroMsg.AppBrandCameraView", "resultType:%d is not support, ignore", null);
                } else {
                    e0.u(appBrandCameraView.f75651e, appBrandCameraView.getCameraId(), "barcode", i16, str, bArr, qbarNative$QBarPoint);
                }
            }
        }
    }
}
