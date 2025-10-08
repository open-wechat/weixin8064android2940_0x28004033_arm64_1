package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class w80 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108826d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h90 f108827e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w80(h90 h90Var, Continuation continuation) {
        super(2, continuation);
        this.f108827e = h90Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w80(this.f108827e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w80) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108826d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f108826d = 1;
            if (kotlinx.coroutines.j1.b(3000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        h90 h90Var = this.f108827e;
        com.tencent.mm.sdk.platformtools.m2.j(h90Var.f106848q, "detachBlock timeout", null);
        h90Var.t1();
        return oh5.f0.f319900a;
    }
}
