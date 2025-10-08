package com.tencent.mm.plugin.finder.feed.ui;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class sc extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f104720d;

    /* renamed from: e */
    public final /* synthetic */ FinderLiveVisitorRoleUI f104721e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(FinderLiveVisitorRoleUI finderLiveVisitorRoleUI, Continuation continuation) {
        super(2, continuation);
        this.f104721e = finderLiveVisitorRoleUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new sc(this.f104721e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((sc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f104720d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderLiveVisitorRoleUI activity = this.f104721e;
            kotlin.jvm.internal.o.g(activity, "activity");
            com.tencent.mm.plugin.finder.live.viewmodel.z2 z2Var = (com.tencent.mm.plugin.finder.live.viewmodel.z2) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.live.viewmodel.z2.class);
            this.f104720d = 1;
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
