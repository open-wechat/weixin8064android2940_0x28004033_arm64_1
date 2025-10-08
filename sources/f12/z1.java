package f12;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.LiveFpsMonitorStruct;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;

/* loaded from: classes14.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f225658d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y1 f225659e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(List list, y1 y1Var) {
        super(0);
        this.f225658d = list;
        this.f225659e = y1Var;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        if (!this.f225658d.isEmpty()) {
            this.f225659e.b(this.f225658d);
        }
        y1 y1Var = this.f225659e;
        if ((y1Var.f225651w > 0 && y1Var.f225650v > 0 && y1Var.f225652x > 0) && (i16 = y1Var.f225639k) == y1Var.f225640l) {
            int i17 = y1Var.f225650v;
            y1Var.f225651w = (int) ((i17 * 60.0f) / i16);
            if (i17 > 60) {
                i17 = 60;
            }
            y1Var.f225652x = i17;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "calibrateFps: averageFps=" + y1Var.f225651w + ", limitFps=" + y1Var.f225652x, null);
        }
        y1 y1Var2 = this.f225659e;
        boolean z16 = y1Var2.f225651w > 0 && y1Var2.f225650v > 0 && y1Var2.f225652x > 0;
        long j16 = y1Var2.f225642n;
        long j17 = y1Var2.f225641m;
        long j18 = j16 > j17 ? j16 - j17 : 0L;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "report32406: isValid=" + z16 + ", stayDuration=" + j18 + ", frameTask=" + this.f225659e, null);
        if (!z16 || j18 < 1000) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "report32406: data is invalid", null);
        } else {
            LiveFpsMonitorStruct liveFpsMonitorStruct = new LiveFpsMonitorStruct();
            liveFpsMonitorStruct.f55757d = 1L;
            liveFpsMonitorStruct.f55758e = liveFpsMonitorStruct.b(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, this.f225659e.f225629a, true);
            liveFpsMonitorStruct.f55759f = liveFpsMonitorStruct.b("commentScene", this.f225659e.f225630b, true);
            y1 y1Var3 = this.f225659e;
            liveFpsMonitorStruct.f55760g = y1Var3.f225651w;
            liveFpsMonitorStruct.f55761h = y1Var3.f225652x;
            liveFpsMonitorStruct.f55762i = y1Var3.f225650v;
            liveFpsMonitorStruct.f55763j = liveFpsMonitorStruct.b("feedId", ah0.v.t(y1Var3.f225633e), true);
            liveFpsMonitorStruct.f55764k = liveFpsMonitorStruct.b("liveId", ah0.v.t(this.f225659e.f225634f), true);
            y1 y1Var4 = this.f225659e;
            liveFpsMonitorStruct.f55765l = y1Var4.f225654z;
            liveFpsMonitorStruct.f55766m = y1Var4.f225653y;
            long j19 = y1Var4.f225642n;
            long j26 = y1Var4.f225641m;
            liveFpsMonitorStruct.f55767n = j19 > j26 ? j19 - j26 : 0L;
            liveFpsMonitorStruct.f55768o = y1Var4.f225648t;
            liveFpsMonitorStruct.f55769p = y1Var4.f225649u;
            liveFpsMonitorStruct.f55770q = y1Var4.f225639k;
            liveFpsMonitorStruct.f55771r = y1Var4.f225640l;
            int[] iArr = y1Var4.f225646r;
            liveFpsMonitorStruct.f55773t = iArr[4];
            liveFpsMonitorStruct.f55774u = iArr[3];
            liveFpsMonitorStruct.f55775v = iArr[2];
            liveFpsMonitorStruct.f55776w = iArr[1];
            liveFpsMonitorStruct.f55777x = iArr[0];
            int[] iArr2 = y1Var4.f225647s;
            int i18 = iArr2[1];
            int i19 = iArr2[2];
            int i26 = iArr2[3];
            int i27 = iArr2[4];
            int i28 = i18 + i19 + i26 + i27;
            liveFpsMonitorStruct.f55772s = (long) ((i28 <= 0 ? 0.0f : (i27 * 80.0f) / i28) + (i28 <= 0 ? 0.0f : (i26 * 60.0f) / i28) + (i28 <= 0 ? 0.0f : (i19 * 40.0f) / i28) + (i28 > 0 ? (i18 * 20.0f) / i28 : 0.0f));
            if (wg.t.f391875k == null) {
                synchronized ("Matrix.battery.LifeCycle") {
                    if (wg.t.f391875k == null) {
                        throw new IllegalStateException("Call #init() first!".toString());
                    }
                }
            }
            wg.t tVar = wg.t.f391875k;
            kotlin.jvm.internal.o.d(tVar);
            wg.c cVarC = tVar.c();
            liveFpsMonitorStruct.f55778y = cVarC.b();
            liveFpsMonitorStruct.f55779z = cVarC.c() ? 1L : 0L;
            cVarC.f();
            liveFpsMonitorStruct.A = 0L;
            liveFpsMonitorStruct.k();
            String strN = liveFpsMonitorStruct.n();
            kotlin.jvm.internal.o.f(strN, "toShowString(...)");
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFpsService", "report32406: ".concat(wk5.i0.r(strN, APLogFileUtil.SEPARATOR_LINE, " ", false)), null);
        }
        return oh5.f0.f319900a;
    }
}
