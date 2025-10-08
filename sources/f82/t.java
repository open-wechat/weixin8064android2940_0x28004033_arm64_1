package f82;

import android.animation.Animator;
import android.content.Context;
import android.content.Intent;
import ld2.g2;
import org.json.JSONException;
import wq4.rz3;

/* loaded from: classes3.dex */
public final class t extends d15.h {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f227304e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.p f227305f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f227306g;

    public t(j0 j0Var, di5.p pVar, long j16) {
        this.f227304e = j0Var;
        this.f227305f = pVar;
        this.f227306g = j16;
    }

    @Override // d15.h
    public void a(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.a(animation, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.e();
        }
        Intent intent = new Intent();
        d15.x.d(intent, performer, String.valueOf(this.f227306g));
        this.f227305f.invoke(Boolean.TRUE, intent);
    }

    @Override // d15.h
    public void b(d15.v performer) {
        kotlin.jvm.internal.o.g(performer, "performer");
        Intent intent = new Intent();
        d15.x.d(intent, performer, String.valueOf(this.f227306g));
        this.f227305f.invoke(Boolean.FALSE, intent);
    }

    @Override // d15.h
    public void c(Animator animation, d15.v performer) {
        kotlin.jvm.internal.o.g(animation, "animation");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.c(animation, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.f(240L);
        }
    }

    @Override // d15.h
    public void e(Context context, boolean z16, d15.v performer) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.e(context, z16, performer);
        j0.da(this.f227304e, performer, z16);
    }

    @Override // d15.h
    public void f() {
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.c();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // d15.h
    public void g(Context context, d15.v performer) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(performer, "performer");
        super.g(context, performer);
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.d();
        }
        j0 j0Var = this.f227304e;
        j0Var.getClass();
        Object objD = performer.d("liveUrl");
        String str = objD instanceof String ? (String) objD : null;
        if (!(str == null || str.length() == 0)) {
            Object objD2 = performer.d("playerInfoData");
            xh0.g0 g0Var = objD2 instanceof xh0.g0 ? (xh0.g0) objD2 : null;
            Object objD3 = performer.d("liveSdkChannelParams");
            rz3 rz3Var = objD3 instanceof rz3 ? (rz3) objD3 : null;
            int iR = yh0.c.R(false);
            yh0.c cVar = new yh0.c(context, (iR == 5 || iR == 6) ? 2 : 0, false);
            cVar.G(xh0.y.f423697g, 2);
            cVar.d(true);
            cVar.C(g2.c(g2.f297647a, "FinderLiveSurfaceViewService", true, null, rz3Var, 0, 0, 52, null));
            cVar.D(true);
            cVar.K(0);
            cVar.E(new a0(performer, str, cVar, rz3Var, j0Var, context, g0Var));
            String strA = g82.b.f236753a.a(str, rz3Var);
            if (g0Var != null) {
                cVar.H(g0Var);
            }
            xh0.w.A(cVar, strA, 1, rz3Var, j0Var.ya(context, g0Var != null ? g0Var.f423643d : 0L, g0Var != null ? g0Var.f423642c : 0L), false, 16, null);
            rz3Var = cVar;
        }
        performer.f("key_player", rz3Var);
    }
}
