package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.protocal.protobuf.FinderContact;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.th1;

/* loaded from: classes3.dex */
public final class dz extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f111631d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorActiveDetailWidget f111632e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ th1 f111633f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz(m82.h hVar, Continuation continuation, FinderLiveVisitorActiveDetailWidget finderLiveVisitorActiveDetailWidget, th1 th1Var) {
        super(2, continuation);
        this.f111631d = hVar;
        this.f111632e = finderLiveVisitorActiveDetailWidget;
        this.f111633f = th1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new dz(this.f111631d, continuation, this.f111632e, this.f111633f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        dz dzVar = (dz) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        dzVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f111631d).f303333b;
        FinderLiveVisitorActiveDetailWidget finderLiveVisitorActiveDetailWidget = this.f111632e;
        String str = finderLiveVisitorActiveDetailWidget.f111184d;
        StringBuilder sb6 = new StringBuilder("showDetailWidget fail, nick: ");
        FinderContact finderContact = (FinderContact) this.f111633f.getCustom(0);
        sb6.append(finderContact != null ? finderContact.getNickname() : null);
        sb6.append("  ");
        sb6.append(aVar2);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        finderLiveVisitorActiveDetailWidget.setVisibility(8);
        return oh5.f0.f319900a;
    }
}
