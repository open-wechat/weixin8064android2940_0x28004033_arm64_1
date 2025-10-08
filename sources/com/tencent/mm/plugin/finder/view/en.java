package com.tencent.mm.plugin.finder.view;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class en extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f124153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f124154e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public en(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout, Continuation continuation) {
        super(2, continuation);
        this.f124154e = horizontalVideoPreviewLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new en(this.f124154e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((en) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f124153d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f124153d = 1;
            if (kotlinx.coroutines.j1.b(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        int i17 = HorizontalVideoPreviewLayout.M;
        HorizontalVideoPreviewLayout horizontalVideoPreviewLayout = this.f124154e;
        horizontalVideoPreviewLayout.q();
        horizontalVideoPreviewLayout.r();
        return oh5.f0.f319900a;
    }
}
