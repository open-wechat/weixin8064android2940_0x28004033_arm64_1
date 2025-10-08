package com.tencent.mm.plugin.finder.live.plugin;

import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class o1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f107668d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l3 f107669e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(m82.h hVar, Continuation continuation, l3 l3Var) {
        super(2, continuation);
        this.f107668d = hVar;
        this.f107669e = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o1(this.f107668d, continuation, this.f107669e);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        o1 o1Var = (o1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        o1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        String string;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        m82.a aVar2 = (m82.a) ((m82.b) this.f107668d).f303333b;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LiveAnchorAfterPlugin", "createNotice: getLivePrepare error: " + aVar2, null);
        ch0.j jVar = aVar2.f303331a;
        l3 l3Var = this.f107669e;
        if (jVar == null || (string = jVar.f23799g) == null) {
            string = l3Var.f106919f.getContext().getString(R.string.msg_net_error);
            kotlin.jvm.internal.o.f(string, "getString(...)");
        }
        tw4.u7.g(l3Var.f106919f.getContext(), string);
        return oh5.f0.f319900a;
    }
}
