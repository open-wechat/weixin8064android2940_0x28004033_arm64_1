package pi3;

import android.content.Context;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ q1 f327637d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(q1 q1Var) {
        super(0);
        this.f327637d = q1Var;
    }

    @Override // di5.a
    public Object invoke() {
        q1 q1Var = this.f327637d;
        Context context = q1Var.f327641f.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ViewParent viewParent = q1Var.f327641f;
        kotlin.jvm.internal.o.e(viewParent, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(((AppCompatActivity) context).getViewModel(), new qe0.a0((androidx.lifecycle.y) viewParent)).a(qe0.u0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (qe0.u0) c1VarA;
    }
}
