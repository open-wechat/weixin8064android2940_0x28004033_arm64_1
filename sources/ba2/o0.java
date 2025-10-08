package ba2;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class o0 implements c75.x {

    /* renamed from: d */
    public final /* synthetic */ w0 f13830d;

    public o0(w0 w0Var) {
        this.f13830d = w0Var;
    }

    @Override // c75.x
    public void y1(c2 adapter, View view, int i16, h3 h3Var) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        w0 w0Var = this.f13830d;
        ga2.g gVar = (ga2.g) ph5.n0.Y(w0Var.f13884n, i16);
        if (gVar != null) {
            w0Var.f13885o = gVar.f236965d;
        }
        w0Var.f13882i.invoke(w0Var.f13885o);
        w0Var.a();
    }
}
