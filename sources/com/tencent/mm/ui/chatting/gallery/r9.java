package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerViewContainer;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class r9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f189308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ThumbPlayerViewContainer f189309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d74.d f189310f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(kotlin.jvm.internal.c0 c0Var, ThumbPlayerViewContainer thumbPlayerViewContainer, d74.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f189308d = c0Var;
        this.f189309e = thumbPlayerViewContainer;
        this.f189310f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r9(this.f189308d, this.f189309e, this.f189310f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        r9 r9Var = (r9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        r9Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f189308d.f292771d;
        ThumbPlayerViewContainer thumbPlayerViewContainer = this.f189309e;
        if (z16) {
            thumbPlayerViewContainer.h();
        } else {
            thumbPlayerViewContainer.i();
        }
        if (eo.h.a(23)) {
            this.f189310f.setAutoFixRotation(true);
        }
        return oh5.f0.f319900a;
    }
}
