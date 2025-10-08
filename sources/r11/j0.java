package r11;

import android.os.Message;

/* loaded from: classes8.dex */
public abstract class j0 extends gt4.c {

    /* renamed from: d, reason: collision with root package name */
    public final k0 f341420d;

    public j0(k0 k0Var) {
        this.f341420d = k0Var;
    }

    @Override // gt4.c
    public void a() {
        b bVarZ;
        b bVarZ2;
        f0 f0Var = (f0) this.f341420d;
        f0Var.A.set(null);
        f0Var.B.set(this);
        Message messageC = f0Var.c();
        if (messageC != null && messageC.what == -2) {
            f0Var.F = this;
            return;
        }
        gt4.c cVar = f0Var.F;
        f0Var.F = this;
        if (cVar == null || (bVarZ = f0Var.z(cVar)) == (bVarZ2 = f0Var.z(this))) {
            return;
        }
        f0Var.w(bVarZ, bVarZ2);
    }
}
