package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class ya extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jb f113686e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(jb jbVar, Continuation continuation) {
        super(2, continuation);
        this.f113686e = jbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ya(this.f113686e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ya) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113685d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            com.tencent.mm.plugin.finder.live.viewmodel.z2 z2Var = (com.tencent.mm.plugin.finder.live.viewmodel.z2) ((oh5.n) this.f113686e.U).getValue();
            this.f113685d = 1;
            obj = z2Var.C3(this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
