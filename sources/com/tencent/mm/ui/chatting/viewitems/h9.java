package com.tencent.mm.ui.chatting.viewitems;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.ln2;

/* loaded from: classes.dex */
public final class h9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ i9 f191377d;

    /* renamed from: e */
    public final /* synthetic */ ChattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder f191378e;

    /* renamed from: f */
    public final /* synthetic */ ln2 f191379f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.storage.i8 f191380g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h9(i9 i9Var, ChattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder, ln2 ln2Var, com.tencent.mm.storage.i8 i8Var, Continuation continuation) {
        super(2, continuation);
        this.f191377d = i9Var;
        this.f191378e = chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder;
        this.f191379f = ln2Var;
        this.f191380g = i8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h9(this.f191377d, this.f191378e, this.f191379f, this.f191380g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        h9 h9Var = (h9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        i9 i9Var = this.f191377d;
        nx4.c cVar = i9Var.f191477b;
        kotlin.jvm.internal.o.d(cVar);
        ln2 ln2Var = this.f191379f;
        com.tencent.mm.storage.i8 i8Var = this.f191380g;
        i9Var.getClass();
        ChattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder = this.f191378e;
        kotlinx.coroutines.x0 viewHolderScope = chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder.getViewHolderScope();
        if (viewHolderScope != null) {
            kotlinx.coroutines.l.d(viewHolderScope, null, null, new b9(ln2Var, i9Var, i8Var, cVar, chattingItemAppMsgFinderShopWindow$AppMsgFinderShopWindowHolder, null), 3, null);
        }
        return oh5.f0.f319900a;
    }
}
