package com.tencent.mm.plugin.mv.ui.view;

import com.tencent.mm.plugin.mv.ui.uic.v4;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f142968d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v4 f142969e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MusicMVCardChooseView f142970f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(v4 v4Var, MusicMVCardChooseView musicMVCardChooseView, Continuation continuation) {
        super(2, continuation);
        this.f142969e = v4Var;
        this.f142970f = musicMVCardChooseView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f142969e, this.f142970f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f142968d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlinx.coroutines.flow.j jVar = this.f142969e.f142676h.B;
            a1 a1Var = new a1(this.f142970f);
            this.f142968d = 1;
            if (((kotlinx.coroutines.flow.r) jVar).a(a1Var, this) == aVar) {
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
