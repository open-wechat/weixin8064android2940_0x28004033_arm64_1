package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.zt3;

/* loaded from: classes4.dex */
public class c1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f306656d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object[] f306657e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f306658f;

    public c1(i1 i1Var, int i16, Object[] objArr) {
        this.f306658f = i1Var;
        this.f306656d = i16;
        this.f306657e = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr$1");
        zt3 zt3Var = new zt3();
        int i16 = this.f306656d;
        zt3Var.f416365d = i16;
        zt3Var.f416367f = (int) (System.currentTimeMillis() / 1000);
        zt3Var.f416368g = 1;
        i1 i1Var = this.f306658f;
        String strL = i1Var.l(this.f306657e);
        zt3Var.f416366e = new com.tencent.mm.protobuf.g(strL.getBytes());
        i1.b(i1Var).f402731d.add(zt3Var);
        m2.j("MicroMsg.SnsLogMgr", "snsadlog " + i16 + " " + strL, null);
        SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        long j16 = i1Var.f306698e;
        SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        if (j16 == 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
            i1Var.f306698e = jCurrentTimeMillis;
            SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr");
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ad.model.SnsLogMgr$1");
    }
}
