package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class w6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f105094d;

    /* renamed from: e, reason: collision with root package name */
    public int f105095e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b7 f105096f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f105097g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w6(b7 b7Var, long j16, Continuation continuation) {
        super(2, continuation);
        this.f105096f = b7Var;
        this.f105097g = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w6(this.f105096f, this.f105097g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        Integer num;
        RecyclerView recyclerView;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f105095e;
        b7 b7Var = this.f105096f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            tn2.n nVar = b7Var.f100482o;
            RecyclerView.LayoutManager layoutManager = (nVar == null || (recyclerView = nVar.k().getRecyclerView()) == null) ? null : recyclerView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            Integer num2 = linearLayoutManager != null ? new Integer(linearLayoutManager.y()) : null;
            if (num2 == null || num2.intValue() == -1) {
                return Boolean.TRUE;
            }
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            v6 v6Var = new v6(b7Var, this.f105097g, null);
            this.f105094d = num2;
            this.f105095e = 1;
            obj = kotlinx.coroutines.l.g(o0Var, v6Var, this);
            if (obj == aVar) {
                return aVar;
            }
            num = num2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            num = (Integer) this.f105094d;
            ResultKt.throwOnFailure(obj);
        }
        int iIntValue = ((Number) obj).intValue();
        if (iIntValue >= 0 && iIntValue < b7Var.f100476g.f102602d.size()) {
            return Boolean.valueOf(num.intValue() < iIntValue);
        }
        return Boolean.TRUE;
    }
}
