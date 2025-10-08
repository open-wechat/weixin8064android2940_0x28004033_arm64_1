package com.tencent.mm.plugin.textstatus.ui;

import android.text.Editable;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class x5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f164436d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164437e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x5(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2, Continuation continuation) {
        super(2, continuation);
        this.f164437e = textStatusDoWhatActivityV2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x5(this.f164437e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x5) create((Editable) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f164436d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f164436d = 1;
            l5 l5Var = TextStatusDoWhatActivityV2.f163595w1;
            TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2 = this.f164437e;
            textStatusDoWhatActivityV2.getClass();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            if (kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new r5(textStatusDoWhatActivityV2, null), this) == aVar) {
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
