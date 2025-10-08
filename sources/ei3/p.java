package ei3;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;

/* loaded from: classes3.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public static final p f221652a = new p();

    /* renamed from: b, reason: collision with root package name */
    public static int f221653b;

    /* renamed from: c, reason: collision with root package name */
    public static int f221654c;

    /* renamed from: d, reason: collision with root package name */
    public static q f221655d;

    /* renamed from: e, reason: collision with root package name */
    public static int f221656e;

    /* renamed from: f, reason: collision with root package name */
    public static int f221657f;

    /* renamed from: g, reason: collision with root package name */
    public static int f221658g;

    /* renamed from: h, reason: collision with root package name */
    public static int f221659h;

    public static void a(p pVar, int i16, int i17, int i18, Object obj) {
        q qVar;
        if ((i18 & 1) != 0) {
            i16 = -1;
        }
        pVar.getClass();
        pg pgVarA = qg.a(null);
        f221657f = pgVarA.f196355b;
        f221658g = pgVarA.f196354a;
        f221659h = (int) ((r6 * 16) / 9.0f);
        if (i16 == -1) {
            f221654c = nk.c(a3.f181960a);
            m2.j("MicroMsg.ImproveRecordRatioConfigManager", "updateNavigationBarHeight >> " + f221654c, null);
        } else {
            f221654c = i16;
        }
        int i19 = f221657f;
        f221656e = (i19 - f221659h) - f221654c;
        f221653b = (((i19 - lk.a(a3.f181960a, 88)) - f221654c) - lk.a(a3.f181960a, 116)) - lk.a(a3.f181960a, 64);
        m2.j("MicroMsg.ImproveRecordRatioConfigManager", "calculateImproveRadioConfig >> captureSafetyHeight: " + i17 + " currentBottomHeight: " + i16 + ", longSide: " + f221657f + ", shortSide: " + f221658g + ", cameraViewHeight: " + f221659h + ", xStrategy: " + f221656e + ", navigationBarHeight: " + f221654c + ", resideAreaHeight: " + f221653b + ' ', null);
        int i26 = f221656e;
        if (i26 >= i17) {
            m2.j("MicroMsg.ImproveRecordRatioConfigManager", "ratio strategy is CameraView_TOP", null);
            qVar = q.f221660d;
        } else if (i26 >= f221654c + lk.a(a3.f181960a, 88)) {
            m2.j("MicroMsg.ImproveRecordRatioConfigManager", "ratio strategy is CameraView_Bottom", null);
            qVar = q.f221662f;
        } else {
            m2.j("MicroMsg.ImproveRecordRatioConfigManager", "ratio strategy is CameraView_Center", null);
            qVar = q.f221661e;
        }
        f221655d = qVar;
    }
}
