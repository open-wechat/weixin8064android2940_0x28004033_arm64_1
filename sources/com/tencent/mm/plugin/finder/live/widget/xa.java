package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class xa extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f113626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jb f113627e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xa(jb jbVar, Continuation continuation) {
        super(2, continuation);
        this.f113627e = jbVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xa(this.f113627e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xa) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f113626d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            jb jbVar = this.f113627e;
            int i17 = jbVar.R;
            this.f113626d = 1;
            obj = jb.R(jbVar, i17, this);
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
