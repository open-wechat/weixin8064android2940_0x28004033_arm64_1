package com.tencent.mm.plugin.mv.ui.uic;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class k2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MusicMvMainUIC f142428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f142429e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k2(MusicMvMainUIC musicMvMainUIC, int i16, Continuation continuation) {
        super(2, continuation);
        this.f142428d = musicMvMainUIC;
        this.f142429e = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k2(this.f142428d, this.f142429e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        k2 k2Var = (k2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        k2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = 0;
        for (Object obj2 : this.f142428d.f142162g) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            db3.e eVar = (db3.e) obj2;
            if (Math.abs(i16 - this.f142429e) > 1) {
                eVar.f209781d.getClass();
            }
            i16 = i17;
        }
        return oh5.f0.f319900a;
    }
}
