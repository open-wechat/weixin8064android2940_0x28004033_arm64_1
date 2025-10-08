package com.tencent.mm.plugin.finder.live.view;

import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class i7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110021d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f110022e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f110022e = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i7(this.f110022e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110021d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hd2.t tVar = hd2.t.f260675a;
            hd2.h hVar = hd2.h.f260639s;
            this.f110021d = 1;
            if (tVar.c(hVar, this.f110022e, this) == aVar) {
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
