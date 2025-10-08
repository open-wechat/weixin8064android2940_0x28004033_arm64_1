package r11;

import android.os.Message;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c0 extends j0 {

    /* renamed from: e */
    public final /* synthetic */ f0 f341390e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(f0 f0Var, k0 k0Var) {
        super(k0Var);
        this.f341390e = f0Var;
    }

    @Override // r11.j0, gt4.c
    public void a() {
        super.a();
        m2.j(this.f341390e.f341404u, "invokeEnterMethods: %s appId:%s, lifespanAfterSuspend:%d, stopped:%b", getName(), this.f341390e.f341405v.f70470m, Integer.valueOf(this.f341390e.f341405v.i0().f258276q), Boolean.valueOf(this.f341390e.f341408y.get()));
        if (this.f341390e.f341408y.get()) {
            return;
        }
        gt4.j jVar = this.f341390e.f255857e;
        u uVar = u.NONE;
        jVar.sendEmptyMessageDelayed(11, this.f341390e.f341405v.i0().f258276q * 1000);
        t8 t8VarG0 = this.f341390e.f341405v.g0();
        if (t8VarG0 != null) {
            t8VarG0.D0();
        }
    }

    @Override // gt4.c
    public void b() {
        gt4.j jVar = this.f341390e.f255857e;
        u uVar = u.NONE;
        jVar.removeMessages(11);
    }

    @Override // gt4.c
    public boolean c(Message message) {
        int iOrdinal = u.a(message.what).ordinal();
        if (iOrdinal == 2) {
            f0 f0Var = this.f341390e;
            f0Var.y(f0Var.f341395i);
            return true;
        }
        if (iOrdinal != 4) {
            if (iOrdinal == 7) {
                m2.j(this.f341390e.f341404u, "processMessage: %s, ON_SUSPEND_TIMEOUT, appId:%s", getName(), this.f341390e.f341405v.f70470m);
                this.f341390e.x();
                return true;
            }
            if (iOrdinal != 19) {
                if (iOrdinal != 23) {
                    return false;
                }
                f0 f0Var2 = this.f341390e;
                if (f0Var2.f341406w) {
                    e0.a(f0Var2.C, 4);
                    d();
                }
                return true;
            }
        }
        f0 f0Var3 = this.f341390e;
        f0Var3.y(f0Var3.f341396m);
        t8 t8VarG0 = this.f341390e.f341405v.g0();
        if (t8VarG0 != null) {
            t8VarG0.F0();
        }
        return true;
    }

    public void d() {
        f0 f0Var = this.f341390e;
        if (f0Var.C.f341393a != 0) {
            f0Var.y(f0Var.f341398o);
        }
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "|Suspend";
    }
}
