package iq1;

import androidx.lifecycle.l0;
import androidx.lifecycle.m;
import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.x;
import androidx.lifecycle.y;
import di5.p;
import iq1.d;
import iq1.l;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class a extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f271989d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f271990e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(y yVar, l lVar, Continuation continuation) {
        super(2, continuation);
        this.f271989d = yVar;
        this.f271990e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f271989d, this.f271990e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        o lifecycle;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        final y yVar = this.f271989d;
        if (yVar != null && (lifecycle = yVar.getLifecycle()) != null) {
            if (!(lifecycle.b() != n.DESTROYED)) {
                lifecycle = null;
            }
            if (lifecycle != null) {
                final l lVar = this.f271990e;
                lifecycle.a(new x() { // from class: com.tencent.mm.plugin.datapreloader.FutureTask$1$2
                    @l0(m.ON_DESTROY)
                    public final void onDestroy() {
                        l lVar2 = lVar;
                        y0.d(lVar2.d(), lVar2.f() + ", onDestroy", null, 2, null);
                        if (lVar2.f272017b != null) {
                            lVar2.b().b();
                        } else {
                            kotlinx.coroutines.l.d(lVar2.d(), null, null, new d(lVar2, null), 3, null);
                        }
                        yVar.getLifecycle().c(this);
                    }
                });
            }
        }
        return f0.f319900a;
    }
}
