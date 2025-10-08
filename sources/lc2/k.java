package lc2;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.z3;
import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import nz.r;
import oh5.f0;
import qb2.nc;

/* loaded from: classes.dex */
public final class k extends vh5.l implements p {

    /* renamed from: d */
    public int f297461d;

    /* renamed from: e */
    public final /* synthetic */ l f297462e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, Continuation continuation) {
        super(2, continuation);
        this.f297462e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f297462e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f297461d;
        l lVar = this.f297462e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m52.i iVar = m52.i.f302699a;
            Context context = lVar.f297456d.getContext();
            o.f(context, "getContext(...)");
            nc ncVar = nc.f334681a;
            tb2.e eVar = nc.E;
            this.f297461d = 1;
            if (iVar.c(context, eVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        z3 z3Var = z3.f97244a;
        String strB = lVar.b();
        ((mz.m) ((r) n0.c(r.class))).getClass();
        z3Var.b(strB, fx1.b.c(), "person_page_recent_viewed", "");
        return f0.f319900a;
    }
}
