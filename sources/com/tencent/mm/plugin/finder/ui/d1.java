package com.tencent.mm.plugin.finder.ui;

import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.kz0;

/* loaded from: classes.dex */
public final class d1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBlackListUI f121366d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kz0 f121367e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(FinderBlackListUI finderBlackListUI, kz0 kz0Var, Continuation continuation) {
        super(2, continuation);
        this.f121366d = finderBlackListUI;
        this.f121367e = kz0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d1(this.f121366d, this.f121367e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        d1 d1Var = (d1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        d1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        kz0 kz0Var = this.f121367e;
        boolean z16 = kz0Var.getInteger(2) != 0;
        FinderBlackListUI finderBlackListUI = this.f121366d;
        finderBlackListUI.f120821u = z16;
        finderBlackListUI.f120823w = kz0Var.getByteString(3);
        LinkedList list = kz0Var.getList(1);
        finderBlackListUI.getClass();
        StringBuilder sb6 = new StringBuilder("black contact ");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderBlackListUI", sb6.toString(), null);
        if (list != null) {
            ArrayList arrayList = finderBlackListUI.f120820t;
            arrayList.addAll(list);
            finderBlackListUI.V6();
            e eVar = finderBlackListUI.f120819s;
            eVar.c(arrayList);
            eVar.notifyDataSetChanged();
        } else {
            finderBlackListUI.V6();
        }
        return oh5.f0.f319900a;
    }
}
