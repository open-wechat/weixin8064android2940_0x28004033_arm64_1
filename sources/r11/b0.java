package r11;

import android.os.Message;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public final class b0 extends j0 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f341388e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(f0 f0Var, k0 k0Var) {
        super(k0Var);
        this.f341388e = f0Var;
    }

    @Override // r11.j0, gt4.c
    public void a() {
        super.a();
        gt4.j jVar = this.f341388e.f255857e;
        u uVar = u.NONE;
        jVar.removeMessages(11);
        this.f341388e.f255857e.removeMessages(4);
        t8 t8VarG0 = this.f341388e.f341405v.g0();
        if (t8VarG0 != null) {
            t8VarG0.F0();
        }
    }

    @Override // gt4.c
    public void b() {
    }

    @Override // gt4.c
    public boolean c(Message message) {
        if (u.a(message.what).ordinal() != 1) {
            return false;
        }
        f0 f0Var = this.f341388e;
        f0Var.y(f0Var.f341396m);
        return true;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return "|Foreground";
    }
}
