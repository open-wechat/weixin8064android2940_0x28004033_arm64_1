package db3;

import androidx.appcompat.app.AppCompatActivity;
import c75.s0;
import com.tencent.mm.plugin.mv.ui.uic.e1;
import com.tencent.mm.plugin.mv.ui.uic.n0;

/* loaded from: classes9.dex */
public final class u implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b0 f209810d;

    /* renamed from: e */
    public final /* synthetic */ e f209811e;

    /* renamed from: f */
    public final /* synthetic */ n0 f209812f;

    /* renamed from: g */
    public final /* synthetic */ s0 f209813g;

    public u(b0 b0Var, e eVar, n0 n0Var, s0 s0Var) {
        this.f209810d = b0Var;
        this.f209811e = eVar;
        this.f209812f = n0Var;
        this.f209813g = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f209810d;
        AppCompatActivity activity = b0Var.f209769e;
        kotlin.jvm.internal.o.g(activity, "activity");
        e1 e1Var = (e1) d05.z.f207384a.a(activity).a(e1.class);
        e eVar = this.f209811e;
        xa3.u uVar = eVar.f209781d;
        n0 n0Var = this.f209812f;
        e1Var.D3(uVar, n0Var.f142502s, new t(eVar, b0Var, this.f209813g));
        n0Var.f142501r = false;
    }
}
