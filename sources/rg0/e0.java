package rg0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes10.dex */
public class e0 implements xu4.b0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b0 f345486d;

    public e0(b0 b0Var) {
        this.f345486d = b0Var;
    }

    @Override // xu4.b0
    public void e() {
        this.f345486d.f345455b.e();
    }

    @Override // xu4.b0
    public void s() {
        b0 b0Var = this.f345486d;
        if (b0Var.f345460g != null) {
            m2.j("MMKernel.CoreStorage", "summer preCloseCallback userConfigStg: " + b0Var.f345460g, null);
            b0Var.f345460g.i(true);
            q3 q3Var = b0Var.f345460g.f183728k;
            if (q3Var != null) {
                q3Var.quit();
            }
        }
        b0Var.f345455b.s();
    }

    @Override // xu4.b0
    public void w() {
        this.f345486d.f345455b.w();
    }
}
