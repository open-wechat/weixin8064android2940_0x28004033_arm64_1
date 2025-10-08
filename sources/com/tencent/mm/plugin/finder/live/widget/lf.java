package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class lf extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f112422d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ eg f112423e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lf(m82.h hVar, Continuation continuation, eg egVar) {
        super(2, continuation);
        this.f112422d = hVar;
        this.f112423e = egVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new lf(this.f112422d, continuation, this.f112423e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        lf lfVar = (lf) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        lfVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f112422d).f303333b;
        StringBuilder sb6 = new StringBuilder("finderlivefanclubgetcustomgi errType:");
        ch0.j jVar = aVar2.f303331a;
        sb6.append(jVar != null ? new Integer(jVar.f23797e) : null);
        sb6.append(", errCode:");
        ch0.j jVar2 = aVar2.f303331a;
        sb6.append(jVar2 != null ? new Integer(jVar2.f23798f) : null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveFansListWidget", sb6.toString(), null);
        this.f112423e.f111697x.setText(R.string.f47430de1);
        return oh5.f0.f319900a;
    }
}
