package fk;

import android.text.TextUtils;
import com.eclipsesource.mmv8.MultiContextNodeJS;
import com.eclipsesource.mmv8.MultiContextV8;

/* loaded from: classes8.dex */
public final class e0 extends a {
    public MultiContextNodeJS A;
    public volatile q0 B;
    public f0 C;

    @Override // fk.a
    public void a() {
        rd5.u0 u0Var = rd5.t0.f344539d;
        a$$b a__b = new a$$b();
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(a__b, 30000L, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NodeJSRuntime", "cleanUpRuntimeWhenThreadEnd", null);
        try {
            this.A.release();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NodeJSRuntime", "cleanUpRuntimeWhenThreadEnd done", null);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NodeJSRuntime", "cleanUpWhenThreadEnd exp = %s", e16);
        }
    }

    @Override // fk.a
    public r d() {
        c0 c0Var = new c0(this);
        boolean z16 = this.f229937v.f51299j;
        ThreadLocal threadLocal = f0.f229974q;
        if (threadLocal.get() != null) {
            throw new RuntimeException("Only one Looper may be created per thread");
        }
        f0 f0Var = new f0(c0Var, z16);
        threadLocal.set(f0Var);
        this.C = f0Var;
        return f0Var;
    }

    @Override // fk.a
    public MultiContextV8 e() {
        o oVar = this.f229937v.f51306q;
        if (oVar != null) {
            oVar.a();
        }
        p3 p3Var = p3.f230067e;
        int i16 = p3Var.I4() ? 0 : 2;
        if (p3Var.t6()) {
            synchronized (e0.class) {
                int i17 = this.f229927l;
                String str = this.f229923h;
                byte[] bArr = this.f229924i;
                String str2 = this.f229925j;
                this.A = MultiContextNodeJS.createMultiContextNodeJS(1, i17, str, bArr, str2, !TextUtils.isEmpty(str2) && this.f229926k, this.f229929n, i16);
            }
        } else {
            int i18 = this.f229927l;
            String str3 = this.f229923h;
            byte[] bArr2 = this.f229924i;
            String str4 = this.f229925j;
            this.A = MultiContextNodeJS.createMultiContextNodeJS(1, i18, str3, bArr2, str4, !TextUtils.isEmpty(str4) && this.f229926k, this.f229929n, i16);
        }
        MultiContextNodeJS.CreateStats createStats = this.A.createStats;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NodeJSRuntime", "prepareV8WhenThreadStart, isolateCreateDurationMills: %d, mainContextCreateDurationMills: %d, nodeEnvCreateDurationMills: %d", Long.valueOf(createStats.isolateCreateDurationMills), Long.valueOf(createStats.mainContextCreateDurationMills), Long.valueOf(createStats.nodeEnvCreateDurationMills));
        long j16 = createStats.isolateCreateDurationMills;
        long j17 = createStats.mainContextCreateDurationMills;
        o oVar2 = this.f229937v.f51306q;
        if (oVar2 != null) {
            oVar2.b(j16, j17);
        }
        this.A.getRuntime().getV8().setNativeJavaCallback(new a0(this));
        this.A.getRuntime().getV8().setJavaTaskScheduler(new b0(this));
        this.f229924i = null;
        return this.A.getRuntime();
    }
}
