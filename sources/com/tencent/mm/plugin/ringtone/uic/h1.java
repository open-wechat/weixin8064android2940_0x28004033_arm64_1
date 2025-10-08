package com.tencent.mm.plugin.ringtone.uic;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f149084d;

    /* renamed from: e, reason: collision with root package name */
    public Object f149085e;

    /* renamed from: f, reason: collision with root package name */
    public Object f149086f;

    /* renamed from: g, reason: collision with root package name */
    public int f149087g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ k1 f149088h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(k1 k1Var, Continuation continuation) {
        super(2, continuation);
        this.f149088h = k1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f149088h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0102 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0103  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r26) {
        /*
            Method dump skipped, instructions count: 325
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ringtone.uic.h1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
