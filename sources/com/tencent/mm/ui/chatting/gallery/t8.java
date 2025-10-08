package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class t8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ga f189363d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189364e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f189365f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f189366g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t8(ga gaVar, com.tencent.mm.storage.i8 i8Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f189363d = gaVar;
        this.f189364e = i8Var;
        this.f189365f = i16;
        this.f189366g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t8(this.f189363d, this.f189364e, this.f189365f, this.f189366g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Imagegallery.handler.video.tp", "[+] [tomys] Easy crash pos, bitmap will be down sample to reduce mem cost. position=" + this.f189363d.f188953c, null);
        try {
            bv4.m mVarC = bv4.n0.c(p53.t0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            com.tencent.mm.storage.i8 i8Var = this.f189364e;
            return com.tencent.mm.sdk.platformtools.x.q(p53.t0.E9((p53.t0) mVarC, i8Var, i8Var.I0(), false, 4, null), this.f189365f, this.f189366g, false, false);
        } catch (OutOfMemoryError unused) {
            return null;
        }
    }
}
