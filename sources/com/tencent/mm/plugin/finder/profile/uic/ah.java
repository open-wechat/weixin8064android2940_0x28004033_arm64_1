package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.lf3;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class ah extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.f f116603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderProfileTabUIC f116604e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(com.tencent.mm.modelbase.f fVar, FinderProfileTabUIC finderProfileTabUIC, Continuation continuation) {
        super(2, continuation);
        this.f116603d = fVar;
        this.f116604e = finderProfileTabUIC;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ah(this.f116603d, this.f116604e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ah ahVar = (ah) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        ahVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ArrayList arrayList = new ArrayList();
        com.tencent.mm.modelbase.f fVar = this.f116603d;
        LinkedList<vr2> list = ((lf3) fVar.f66523d).getList(1);
        kotlin.jvm.internal.o.f(list, "getTopic_list(...)");
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
        for (vr2 vr2Var : list) {
            kotlin.jvm.internal.o.d(vr2Var);
            arrayList2.add(new sf2.c5(vr2Var));
        }
        arrayList.addAll(arrayList2);
        com.tencent.mm.plugin.finder.feed.model.s9 s9Var = new com.tencent.mm.plugin.finder.feed.model.s9(arrayList, ((lf3) fVar.f66523d).getByteString(2), 0, null, null, 16, null);
        com.tencent.mm.plugin.finder.feed.model.z9 z9Var = new com.tencent.mm.plugin.finder.feed.model.z9();
        FinderProfileTabUIC finderProfileTabUIC = this.f116604e;
        Intent intent = finderProfileTabUIC.getActivity().getIntent();
        kotlin.jvm.internal.o.f(intent, "getIntent(...)");
        z9Var.b(s9Var, intent);
        finderProfileTabUIC.getClass();
        ah0.v.V(new ig(finderProfileTabUIC));
        return oh5.f0.f319900a;
    }
}
