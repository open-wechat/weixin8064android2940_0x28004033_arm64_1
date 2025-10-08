package pi3;

import android.content.Context;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class p2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f327638d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(q2 q2Var) {
        super(0);
        this.f327638d = q2Var;
    }

    @Override // di5.a
    public Object invoke() {
        q2 q2Var = this.f327638d;
        Context context = q2Var.f327648f.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ViewParent viewParent = q2Var.f327648f;
        kotlin.jvm.internal.o.e(viewParent, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(((AppCompatActivity) context).getViewModel(), new qe0.a0((androidx.lifecycle.y) viewParent)).a(qe0.u0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (qe0.u0) c1VarA;
    }
}
