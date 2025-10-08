package com.tencent.mm.plugin.finder.convert;

import com.tencent.mm.autogen.events.UgcEmojiChangedEvent;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ UgcEmojiChangedEvent f97914d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArrayList f97915e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sf2.o0 f97916f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f97917g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(UgcEmojiChangedEvent ugcEmojiChangedEvent, ArrayList arrayList, sf2.o0 o0Var, WxRecyclerView wxRecyclerView, Continuation continuation) {
        super(2, continuation);
        this.f97914d = ugcEmojiChangedEvent;
        this.f97915e = arrayList;
        this.f97916f = o0Var;
        this.f97917g = wxRecyclerView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2(this.f97914d, this.f97915e, this.f97916f, this.f97917g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h2 h2Var = (h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.feature.emoji.api.o5 o5Var = (com.tencent.mm.feature.emoji.api.o5) bv4.n0.c(com.tencent.mm.feature.emoji.api.o5.class);
        this.f97914d.f52247g.getClass();
        ((com.tencent.mm.feature.emoji.b0) o5Var).getClass();
        new bq.g(1, null, null);
        throw null;
    }
}
