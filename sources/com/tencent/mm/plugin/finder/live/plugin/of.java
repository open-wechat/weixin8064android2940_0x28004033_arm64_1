package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class of extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f107721d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vf f107722e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107723f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.fd f107724g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public of(vf vfVar, ViewGroup viewGroup, qb2.fd fdVar, Continuation continuation) {
        super(2, continuation);
        this.f107722e = vfVar;
        this.f107723f = viewGroup;
        this.f107724g = fdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new of(this.f107722e, this.f107723f, this.f107724g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((of) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f107721d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f107721d = 1;
            if (kotlinx.coroutines.j1.b(10000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        vf vfVar = this.f107722e;
        vfVar.A = null;
        this.f107723f.removeAllViews();
        qb2.fd fdVar = this.f107724g;
        if (fdVar.x() == 2) {
            ((zd2.t4) vfVar.P0(zd2.t4.class)).f444085f.add(fdVar);
        }
        return oh5.f0.f319900a;
    }
}
