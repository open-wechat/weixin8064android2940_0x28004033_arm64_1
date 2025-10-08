package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.ImageView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ImageView f110795e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f110795e = imageView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m3(this.f110795e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110794d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            hd2.t tVar = hd2.t.f260675a;
            hd2.h hVar = hd2.h.f260629f;
            this.f110794d = 1;
            if (tVar.c(hVar, this.f110795e, this) == aVar) {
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
