package wm0;

import android.graphics.Point;
import android.hardware.Camera;
import android.os.SystemClock;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.List;
import v63.g0;
import vn.d1;
import w63.x;

/* loaded from: classes13.dex */
public final class h implements Camera.PreviewCallback {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f393534d;

    public h(i iVar) {
        this.f393534d = iVar;
    }

    @Override // android.hardware.Camera.PreviewCallback
    public final void onPreviewFrame(byte[] bArr, Camera camera) {
        i iVar = this.f393534d;
        if (bArr != null) {
            boolean z16 = true;
            if (!(bArr.length == 0) && iVar.f393539z != null) {
                iVar.getClass();
                List list = iVar.f393538y;
                if (list != null && ((ArrayList) list).size() > 0) {
                    Point point = iVar.f393517s;
                    if (point != null) {
                        x xVar = x.f389385d;
                        int i16 = iVar.f393509k.f379380c;
                        kotlin.jvm.internal.o.d(point);
                        byte[] bArrM = xVar.m(Integer.valueOf(((i16 * point.y) * 3) / 2));
                        iVar.E.a(1L);
                        boolean z17 = x8.f182599a;
                        long jElapsedRealtime = SystemClock.elapsedRealtime();
                        g0 g0Var = iVar.f393509k;
                        int i17 = g0Var.f379380c;
                        int i18 = g0Var.f379379b;
                        Point point2 = iVar.f393517s;
                        kotlin.jvm.internal.o.d(point2);
                        SightVideoJNI.cropCameraData(bArr, bArrM, i17, i18, point2.y);
                        Point point3 = iVar.f393517s;
                        kotlin.jvm.internal.o.d(point3);
                        if (point3.x < iVar.f393509k.f379380c) {
                            Point point4 = iVar.f393517s;
                            kotlin.jvm.internal.o.d(point4);
                            int i19 = point4.x;
                            Point point5 = iVar.f393517s;
                            kotlin.jvm.internal.o.d(point5);
                            byte[] bArrM2 = xVar.m(Integer.valueOf(((i19 * point5.y) * 3) / 2));
                            int i26 = iVar.f393509k.f379380c;
                            Point point6 = iVar.f393517s;
                            kotlin.jvm.internal.o.d(point6);
                            int i27 = point6.x;
                            Point point7 = iVar.f393517s;
                            kotlin.jvm.internal.o.d(point7);
                            SightVideoJNI.cropCameraDataLongEdge(bArrM, bArrM2, i26, i27, point7.y);
                            xVar.o(bArrM);
                            bArrM = bArrM2;
                        }
                        iVar.F.a(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        if (!iVar.f393505g) {
                            jElapsedRealtime = SystemClock.elapsedRealtime();
                            Point point8 = iVar.f393517s;
                            kotlin.jvm.internal.o.d(point8);
                            int i28 = point8.x;
                            Point point9 = iVar.f393517s;
                            kotlin.jvm.internal.o.d(point9);
                            int i29 = point9.y;
                            vn.h hVar = iVar.A;
                            kotlin.jvm.internal.o.d(hVar);
                            if (hVar.f384826b != 270) {
                                vn.h hVar2 = iVar.A;
                                kotlin.jvm.internal.o.d(hVar2);
                                if (hVar2.f384826b != 90) {
                                    z16 = false;
                                }
                            }
                            SightVideoJNI.mirrorCameraData(bArrM, i28, i29, z16);
                        }
                        boolean zN = iVar.N(bArrM);
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (zN) {
                            iVar.G.a(jElapsedRealtime2);
                        }
                    } else {
                        if (!iVar.f393505g) {
                            g0 g0Var2 = iVar.f393509k;
                            int i36 = g0Var2.f379380c;
                            int i37 = g0Var2.f379379b;
                            vn.h hVar3 = iVar.A;
                            kotlin.jvm.internal.o.d(hVar3);
                            if (hVar3.f384826b != 270) {
                                vn.h hVar4 = iVar.A;
                                kotlin.jvm.internal.o.d(hVar4);
                                if (hVar4.f384826b != 90) {
                                    z16 = false;
                                }
                            }
                            SightVideoJNI.mirrorCameraData(bArr, i36, i37, z16);
                        }
                        iVar.N(bArr);
                    }
                }
                iVar.getClass();
                d1 d1Var = iVar.f393539z;
                kotlin.jvm.internal.o.d(d1Var);
                d1Var.a(bArr);
                return;
            }
        }
        m2.e(iVar.f393536w, "onPreviewFrame, frame data is null!!", null);
    }
}
