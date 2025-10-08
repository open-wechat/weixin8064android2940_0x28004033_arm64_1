package pi3;

import android.content.Context;
import android.view.ViewParent;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class c3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e3 f327545d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c3(e3 e3Var) {
        super(0);
        this.f327545d = e3Var;
    }

    @Override // di5.a
    public Object invoke() {
        e3 e3Var = this.f327545d;
        Context context = e3Var.f327564f.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        ViewParent viewParent = e3Var.f327564f;
        kotlin.jvm.internal.o.e(viewParent, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(((AppCompatActivity) context).getViewModel(), new qe0.a0((androidx.lifecycle.y) viewParent)).a(qe0.u0.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        return (qe0.u0) c1VarA;
    }
}
