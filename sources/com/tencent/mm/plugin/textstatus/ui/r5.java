package com.tencent.mm.plugin.textstatus.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class r5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164293d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2, Continuation continuation) {
        super(2, continuation);
        this.f164293d = textStatusDoWhatActivityV2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r5(this.f164293d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164293d;
        s44.d1 d1Var = textStatusDoWhatActivityV2.f163605o;
        if (d1Var == null) {
            return null;
        }
        if (!(d1Var.K < 1)) {
            d1Var = null;
        }
        if (d1Var == null) {
            return null;
        }
        d1Var.K++;
        textStatusDoWhatActivityV2.S6().g();
        return d1Var;
    }
}
