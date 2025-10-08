package com.tencent.mm.plugin.finder.feed;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.vq1;

/* loaded from: classes3.dex */
public final class vf extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f105032d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wf f105033e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f105034f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f105035g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f105036h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vf(wf wfVar, String str, String str2, String str3, Continuation continuation) {
        super(2, continuation);
        this.f105033e = wfVar;
        this.f105034f = str;
        this.f105035g = str2;
        this.f105036h = str3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new vf(this.f105033e, this.f105034f, this.f105035g, this.f105036h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((vf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f105032d;
        String str = this.f105035g;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f105032d = 1;
            obj = this.f105033e.b(this.f105034f, str, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        vq1 vq1Var = (vq1) obj;
        if (vq1Var != null) {
            ld2.w1.e(vq1Var, str, this.f105036h);
        }
        return oh5.f0.f319900a;
    }
}
