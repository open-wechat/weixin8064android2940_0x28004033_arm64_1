package fk;

import android.text.TextUtils;
import com.eclipsesource.mmv8.MultiContextV8;

/* loaded from: classes8.dex */
public class t3 extends a {
    public MultiContextV8 A;

    @Override // fk.a
    public void a() {
        rd5.u0 u0Var = rd5.t0.f344539d;
        a$$b a__b = new a$$b();
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.t(a__b, 30000L, null);
        try {
            this.A.release();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.V8JSRuntime", "commonCleanUp exp = %s", e16);
        }
    }

    @Override // fk.a
    public r d() {
        s3 s3Var = new s3(this);
        boolean z16 = this.f229937v.f51299j;
        ThreadLocal threadLocal = z3.f230190p;
        if (threadLocal.get() != null) {
            throw new RuntimeException("Only one Looper may be created per thread");
        }
        z3 z3Var = new z3(s3Var, z16);
        threadLocal.set(z3Var);
        return z3Var;
    }

    @Override // fk.a
    public MultiContextV8 e() {
        String str = this.f229923h;
        byte[] bArr = this.f229924i;
        String str2 = this.f229925j;
        MultiContextV8 multiContextV8CreateMultiContextV8 = MultiContextV8.createMultiContextV8(null, str, bArr, str2, !TextUtils.isEmpty(str2) && this.f229926k, 2);
        this.A = multiContextV8CreateMultiContextV8;
        this.f229924i = null;
        return multiContextV8CreateMultiContextV8;
    }
}
