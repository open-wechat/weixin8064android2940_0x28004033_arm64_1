package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f111225d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h7 f111226e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f111227f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a7(h7 h7Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f111226e = h7Var;
        this.f111227f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a7(this.f111226e, this.f111227f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f111225d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f111225d = 1;
            if (kotlinx.coroutines.j1.b(600L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        k72.m mVar = this.f111226e.I;
        mVar.getClass();
        String content = this.f111227f;
        kotlin.jvm.internal.o.g(content, "content");
        if (kotlin.jvm.internal.o.b(content, ((zd2.v0) mVar.business(zd2.v0.class)).N3().f334757h)) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorSearchMusicController", "have search content:" + content + '!', null);
        } else {
            mVar.f286824p = content;
            h7 h7Var = mVar.f286821m;
            if (h7Var != null) {
                h7Var.V(true);
            }
            ((zd2.v0) mVar.business(zd2.v0.class)).N3().f334759j = 0;
            ((zd2.v0) mVar.business(zd2.v0.class)).N3().f334758i = null;
            new rb2.x1(((zd2.x0) mVar.business(zd2.x0.class)).f444317q.getLong(0), ((zd2.x0) mVar.business(zd2.x0.class)).f444314n, np2.c.e(mVar.B3()), ((zd2.x0) mVar.business(zd2.x0.class)).f444313m, content, ((zd2.v0) mVar.business(zd2.v0.class)).N3().f334758i, new k72.l(mVar, content)).j().m(mVar.A3());
        }
        return oh5.f0.f319900a;
    }
}
