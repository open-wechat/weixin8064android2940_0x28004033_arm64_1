package com.tencent.mm.plugin.finder.playlist;

import kotlin.coroutines.Continuation;

/* loaded from: classes14.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f115466d;

    /* renamed from: e, reason: collision with root package name */
    public int f115467e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ q2 f115468f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(q2 q2Var, Continuation continuation) {
        super(2, continuation);
        this.f115468f = q2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f115468f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00eb  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 303
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.playlist.m2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
