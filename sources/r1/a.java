package r1;

import androidx.lifecycle.g0;
import androidx.lifecycle.k0;
import androidx.lifecycle.y;
import di5.l;
import j1.a2;
import j1.u2;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes12.dex */
public final class a extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f341360d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f341361e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u2 f341362f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(g0 g0Var, y yVar, u2 u2Var) {
        super(1);
        this.f341360d = g0Var;
        this.f341361e = yVar;
        this.f341362f = u2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a2 DisposableEffect = (a2) obj;
        o.g(DisposableEffect, "$this$DisposableEffect");
        final u2 u2Var = this.f341362f;
        k0 k0Var = new k0() { // from class: r1.a$$a
            @Override // androidx.lifecycle.k0
            public final void onChanged(Object obj2) {
                u2 state = u2Var;
                o.g(state, "$state");
                state.setValue(obj2);
            }
        };
        g0 g0Var = this.f341360d;
        g0Var.observe(this.f341361e, k0Var);
        return new b(g0Var, k0Var);
    }
}
