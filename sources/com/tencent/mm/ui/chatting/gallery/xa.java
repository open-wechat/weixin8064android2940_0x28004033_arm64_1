package com.tencent.mm.ui.chatting.gallery;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class xa extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f189529d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f189530e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f189531f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f189532g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f189533h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ String f189534i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ i0 f189535m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h0 f189536n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(String str, long j16, long j17, String str2, i0 i0Var, h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f189531f = str;
        this.f189532g = j16;
        this.f189533h = j17;
        this.f189534i = str2;
        this.f189535m = i0Var;
        this.f189536n = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        xa xaVar = new xa(this.f189531f, this.f189532g, this.f189533h, this.f189534i, this.f189535m, this.f189536n, continuation);
        xaVar.f189530e = obj;
        return xaVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xa) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f189529d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) this.f189530e;
            tt.x xVar = (tt.x) bv4.n0.c(tt.x.class);
            long j16 = this.f189532g;
            long j17 = this.f189533h;
            com.tencent.mm.plugin.backup.roambackup.o1 o1Var = (com.tencent.mm.plugin.backup.roambackup.o1) xVar;
            o1Var.getClass();
            String talker = this.f189531f;
            kotlin.jvm.internal.o.g(talker, "talker");
            String mediaId = this.f189534i;
            kotlin.jvm.internal.o.g(mediaId, "mediaId");
            kotlinx.coroutines.flow.l2 l2Var = new kotlinx.coroutines.flow.l2(new com.tencent.mm.plugin.backup.roambackup.f1(o1Var, talker, j16, j17, mediaId, null));
            wa waVar = new wa(x0Var, this.f189535m, this.f189536n);
            this.f189529d = 1;
            if (l2Var.a(waVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
