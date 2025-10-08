package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class t1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108339d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f108340e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ xd2.b f108341f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(l3 l3Var, xd2.b bVar, Continuation continuation) {
        super(2, continuation);
        this.f108340e = l3Var;
        this.f108341f = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t1(this.f108340e, this.f108341f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108339d;
        l3 l3Var = this.f108340e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (l3Var.T == null) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "jumpReplayFinderObject is null, attempting to fetch", null);
                this.f108339d = 1;
                if (l3.v1(l3Var, this.f108341f, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (l3Var.T != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "Attempting to jump to replay feed", null);
            bv4.m mVarC = bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            Context context = l3Var.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            s00.x0.vf((s00.x0) mVarC, context, l3Var.T, false, null, 12, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("Finder.LiveAnchorAfterPlugin", "Failed to obtain jumpReplayFinderObject", null);
        }
        return oh5.f0.f319900a;
    }
}
