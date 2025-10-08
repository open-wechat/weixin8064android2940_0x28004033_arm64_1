package com.tencent.mm.plugin.finder.live.widget;

import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class my extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f112547d;

    /* renamed from: e */
    public int f112548e;

    /* renamed from: f */
    public final /* synthetic */ qy f112549f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f112550g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my(qy qyVar, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f112549f = qyVar;
        this.f112550g = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new my(this.f112549f, this.f112550g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((my) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        qy qyVar;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f112548e;
        qy qyVar2 = this.f112549f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f112547d = qyVar2;
            this.f112548e = 1;
            obj = qy.Q(qyVar2, this);
            if (obj == aVar) {
                return aVar;
            }
            qyVar = qyVar2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qyVar = (qy) this.f112547d;
            ResultKt.throwOnFailure(obj);
        }
        qyVar.S = (LinkedList) obj;
        di5.l lVar = this.f112550g;
        if (lVar != null) {
            lVar.invoke(qyVar2.S);
        }
        return oh5.f0.f319900a;
    }
}
