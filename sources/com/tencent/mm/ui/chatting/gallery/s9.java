package com.tencent.mm.ui.chatting.gallery;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class s9 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f189331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189332e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w9 f189333f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f189334g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f189335h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d74.d f189336i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s9(com.tencent.mm.storage.i8 i8Var, w9 w9Var, kotlin.jvm.internal.h0 h0Var, kotlin.jvm.internal.c0 c0Var, d74.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f189332e = i8Var;
        this.f189333f = w9Var;
        this.f189334g = h0Var;
        this.f189335h = c0Var;
        this.f189336i = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s9(this.f189332e, this.f189333f, this.f189334g, this.f189335h, this.f189336i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ef A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:5:0x000e, B:44:0x00d1, B:46:0x00d9, B:52:0x00e5, B:58:0x00f1, B:60:0x00f5, B:63:0x00fc, B:57:0x00ef), top: B:68:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f5 A[Catch: Exception -> 0x0013, TryCatch #0 {Exception -> 0x0013, blocks: (B:5:0x000e, B:44:0x00d1, B:46:0x00d9, B:52:0x00e5, B:58:0x00f1, B:60:0x00f5, B:63:0x00fc, B:57:0x00ef), top: B:68:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fc A[Catch: Exception -> 0x0013, TRY_LEAVE, TryCatch #0 {Exception -> 0x0013, blocks: (B:5:0x000e, B:44:0x00d1, B:46:0x00d9, B:52:0x00e5, B:58:0x00f1, B:60:0x00f5, B:63:0x00fc, B:57:0x00ef), top: B:68:0x000a }] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.s9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
