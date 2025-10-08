package com.tencent.mm.plugin.finder.ui.fav;

import android.view.View;
import androidx.recyclerview.widget.c2;
import c75.s0;
import java.util.ArrayList;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes2.dex */
public abstract class a implements gj2.a {

    /* renamed from: e */
    public u f121470e;

    /* renamed from: d */
    public final ArrayList f121469d = new ArrayList();

    /* renamed from: f */
    public final x0 f121471f = y0.a(((b3) r3.a(null, 1, null)).plus(p1.f293216c));

    public ArrayList c() {
        return this.f121469d;
    }

    public final u e() {
        u uVar = this.f121470e;
        if (uVar != null) {
            return uVar;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    public abstract boolean f();

    public void i(u callback) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f121470e = callback;
        e().g();
        e().j();
        n();
        r();
    }

    public abstract void k(c2 c2Var, View view, int i16, s0 s0Var);

    public abstract void n();

    public abstract void o();

    @Override // gj2.a
    public void onDetach() {
        y0.d(this.f121471f, this + " onDetach", null, 2, null);
    }

    public abstract void r();

    public void s() {
    }
}
