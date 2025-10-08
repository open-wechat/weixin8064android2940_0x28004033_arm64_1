package com.tencent.mm.plugin.finder.ui.promotion;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class q extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f121954d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f121955e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(t tVar, List list, Continuation continuation) {
        super(2, continuation);
        this.f121954d = tVar;
        this.f121955e = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q(this.f121954d, this.f121955e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        q qVar = (q) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        qVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t tVar = this.f121954d;
        int size = tVar.f121969p.size();
        ArrayList arrayList = tVar.f121969p;
        List list = this.f121955e;
        arrayList.addAll(list);
        WxRecyclerAdapter wxRecyclerAdapter = tVar.f121968o;
        if (wxRecyclerAdapter == null) {
            kotlin.jvm.internal.o.o("adapter");
            throw null;
        }
        wxRecyclerAdapter.notifyItemRangeInserted(size, list.size());
        tVar.getRecyclerView().post(new p(tVar));
        tVar.f121976w = false;
        return f0.f319900a;
    }
}
