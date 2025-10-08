package i1;

import j1.d5;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import ph5.n0;
import v0.g0;
import v0.h0;
import v0.i0;
import v0.u2;

/* loaded from: classes12.dex */
public final class g implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f266115d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x0 f266116e;

    public g(w wVar, x0 x0Var) {
        this.f266115d = wVar;
        this.f266116e = x0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        u2 u2Var;
        u2 u2Var2;
        y0.m interaction = (y0.m) obj;
        boolean z16 = interaction instanceof y0.r;
        x0 scope = this.f266116e;
        w wVar = this.f266115d;
        if (z16) {
            wVar.e((y0.r) interaction, scope);
        } else if (interaction instanceof y0.s) {
            wVar.g(((y0.s) interaction).f428563a);
        } else if (interaction instanceof y0.q) {
            wVar.g(((y0.q) interaction).f428561a);
        } else {
            wVar.getClass();
            kotlin.jvm.internal.o.g(interaction, "interaction");
            kotlin.jvm.internal.o.g(scope, "scope");
            d0 d0Var = wVar.f266172d;
            d0Var.getClass();
            boolean z17 = interaction instanceof y0.i;
            List list = d0Var.f266107d;
            if (z17) {
                ((ArrayList) list).add(interaction);
            } else if (interaction instanceof y0.j) {
                ((ArrayList) list).remove(((y0.j) interaction).f428554a);
            } else if (interaction instanceof y0.d) {
                ((ArrayList) list).add(interaction);
            } else if (interaction instanceof y0.e) {
                ((ArrayList) list).remove(((y0.e) interaction).f428548a);
            } else if (interaction instanceof y0.b) {
                ((ArrayList) list).add(interaction);
            } else if (interaction instanceof y0.c) {
                ((ArrayList) list).remove(((y0.c) interaction).f428547a);
            } else if (interaction instanceof y0.a) {
                ((ArrayList) list).remove(((y0.a) interaction).f428546a);
            }
            y0.m mVar = (y0.m) n0.i0(list);
            if (!kotlin.jvm.internal.o.b(d0Var.f266108e, mVar)) {
                h0 h0Var = h0.f377467a;
                if (mVar != null) {
                    d5 d5Var = d0Var.f266105b;
                    float f16 = z17 ? ((j) d5Var.getValue()).f266126c : interaction instanceof y0.d ? ((j) d5Var.getValue()).f266125b : interaction instanceof y0.b ? ((j) d5Var.getValue()).f266124a : 0.0f;
                    u2 u2Var3 = x.f266173a;
                    if (!(mVar instanceof y0.i) && ((mVar instanceof y0.d) || (mVar instanceof y0.b))) {
                        g0 g0Var = i0.f377475a;
                        u2Var2 = new u2(45, 0, h0Var, 2, null);
                    } else {
                        u2Var2 = x.f266173a;
                    }
                    kotlinx.coroutines.l.d(scope, null, null, new b0(d0Var, f16, u2Var2, null), 3, null);
                } else {
                    y0.m mVar2 = d0Var.f266108e;
                    u2 u2Var4 = x.f266173a;
                    if ((mVar2 instanceof y0.i) || (mVar2 instanceof y0.d) || !(mVar2 instanceof y0.b)) {
                        u2Var = x.f266173a;
                    } else {
                        g0 g0Var2 = i0.f377475a;
                        u2Var = new u2(150, 0, h0Var, 2, null);
                    }
                    kotlinx.coroutines.l.d(scope, null, null, new c0(d0Var, u2Var, null), 3, null);
                }
                d0Var.f266108e = mVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
