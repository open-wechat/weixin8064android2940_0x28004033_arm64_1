package com.tencent.mm.plugin.finder.feed.model;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class u0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f102498d;

    /* renamed from: e, reason: collision with root package name */
    public Object f102499e;

    /* renamed from: f, reason: collision with root package name */
    public int f102500f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderEmojiListLoader f102501g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.internal.n0 f102502h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(FinderEmojiListLoader finderEmojiListLoader, com.tencent.mm.plugin.finder.feed.model.internal.n0 n0Var, Continuation continuation) {
        super(2, continuation);
        this.f102501g = finderEmojiListLoader;
        this.f102502h = n0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u0(this.f102501g, this.f102502h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x010e A[LOOP:0: B:58:0x0108->B:60:0x010e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x012e  */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v15, types: [java.util.List] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.model.u0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
