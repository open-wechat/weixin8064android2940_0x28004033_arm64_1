package v63;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class j implements Camera.PreviewCallback {

    /* renamed from: d */
    public final /* synthetic */ n f379393d;

    public j(n nVar) {
        this.f379393d = nVar;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public void onPreviewFrame(byte[] bArr, Camera camera) {
        byte[] bArr2;
        List list;
        byte[] bArr3;
        byte[] bArrM;
        byte[] bArr4;
        byte[] bArrM2 = bArr;
        n nVar = this.f379393d;
        boolean z16 = true;
        if (!nVar.B) {
            m2.j("MicroMsg.MMSightCamera", "onPreviewFrame: %s %s", bArrM2, nVar.f379410h);
            this.f379393d.B = true;
        }
        if (bArrM2 == null || bArrM2.length <= 0) {
            m2.e("MicroMsg.MMSightCamera", "onPreviewFrame, frame data is null!!", null);
            return;
        }
        qi1.a aVar = this.f379393d.f379425z;
        if (aVar.f337241c == 0) {
            aVar.f337240b++;
            aVar.f337239a = x8.D1(vn.r.d(), 0);
        }
        int i16 = aVar.f337241c + 1;
        aVar.f337241c = i16;
        if (i16 >= 90) {
            i16 = 0;
        }
        aVar.f337241c = i16;
        if (this.f379393d.L || (list = this.f379393d.A) == null || ((ArrayList) list).size() <= 0) {
            bArr2 = bArrM2;
        } else {
            n nVar2 = this.f379393d;
            Point point = nVar2.f379422w;
            if (point != null) {
                w63.x xVar = w63.x.f389385d;
                byte[] bArrM3 = xVar.m(Integer.valueOf(((nVar2.f379408f.f379380c * point.y) * 3) / 2));
                this.f379393d.F.a(1L);
                boolean z17 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                n nVar3 = this.f379393d;
                g0 g0Var = nVar3.f379408f;
                SightVideoJNI.cropCameraData(bArrM2, bArrM3, g0Var.f379380c, g0Var.f379379b, nVar3.f379422w.y);
                n nVar4 = this.f379393d;
                Point point2 = nVar4.f379422w;
                int i17 = point2.x;
                if (i17 < nVar4.f379408f.f379380c) {
                    byte[] bArrM4 = xVar.m(Integer.valueOf(((i17 * point2.y) * 3) / 2));
                    n nVar5 = this.f379393d;
                    int i18 = nVar5.f379408f.f379380c;
                    Point point3 = nVar5.f379422w;
                    SightVideoJNI.cropCameraDataLongEdge(bArrM3, bArrM4, i18, point3.x, point3.y);
                    xVar.o(bArrM3);
                    bArrM3 = bArrM4;
                }
                this.f379393d.G.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                if (!this.f379393d.Q) {
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    n nVar6 = this.f379393d;
                    Point point4 = nVar6.f379422w;
                    int i19 = point4.x;
                    int i26 = point4.y;
                    int i27 = nVar6.f379413n.f384826b;
                    if (i27 != 270 && i27 != 90) {
                        z16 = false;
                    }
                    SightVideoJNI.mirrorCameraData(bArrM3, i19, i26, z16);
                    this.f379393d.H.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                }
                boolean zA = n.a(this.f379393d, bArrM3);
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (zA) {
                    this.f379393d.I.a(jElapsedRealtime2);
                }
                byte[] bArr5 = bArrM3;
                bArr2 = bArrM2;
                bArrM2 = bArr5;
            } else {
                boolean z18 = x8.f182599a;
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                n nVar7 = this.f379393d;
                if (!nVar7.Q) {
                    g0 g0Var2 = nVar7.f379408f;
                    int i28 = g0Var2.f379380c;
                    int i29 = g0Var2.f379379b;
                    int i36 = nVar7.f379413n.f384826b;
                    if (i36 != 270 && i36 != 90) {
                        z16 = false;
                    }
                    SightVideoJNI.mirrorCameraData(bArrM2, i28, i29, z16);
                    this.f379393d.H.a(SystemClock.elapsedRealtime() - jElapsedRealtime3);
                }
                n nVar8 = this.f379393d;
                if (!nVar8.f379424y || (bArr4 = nVar8.f379423x) == null) {
                    bArr3 = bArrM2;
                } else {
                    Point point5 = nVar8.f379421v;
                    SightVideoJNI.paddingYuvData16(bArrM2, bArr4, point5.x, nVar8.f379420u.y, point5.y);
                    bArr3 = this.f379393d.f379423x;
                }
                boolean zA2 = n.a(this.f379393d, bArr3);
                long jElapsedRealtime4 = SystemClock.elapsedRealtime() - jElapsedRealtime3;
                if (zA2) {
                    this.f379393d.I.a(jElapsedRealtime4);
                }
                n nVar9 = this.f379393d;
                if ((!nVar9.f379424y || nVar9.f379423x == null) && zA2) {
                    bArrM2 = w63.x.f389385d.m(Integer.valueOf(bArrM2.length));
                }
                n nVar10 = this.f379393d;
                if (nVar10.f379424y && (bArrM = nVar10.f379423x) != null) {
                    if (zA2) {
                        bArrM = w63.x.f389385d.m(Integer.valueOf(bArrM.length));
                    }
                    nVar10.f379423x = bArrM;
                }
                bArr2 = bArrM2;
                bArrM2 = bArr3;
            }
        }
        this.f379393d.K = bArrM2;
        n nVar11 = this.f379393d;
        l lVar = nVar11.C;
        if (lVar == l.Preview) {
            nVar11.E.a(1L);
        } else if (lVar == l.Recording) {
            nVar11.D.a(1L);
        }
        this.f379393d.f379410h.a(bArr2);
    }
}
