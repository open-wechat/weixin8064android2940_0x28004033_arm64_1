package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.view.ViewGroup;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class s10 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108199d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108200e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v10 f108201f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s10(ViewGroup viewGroup, v10 v10Var, Continuation continuation) {
        super(2, continuation);
        this.f108200e = viewGroup;
        this.f108201f = v10Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s10(this.f108200e, this.f108201f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s10) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108199d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m52.i iVar = m52.i.f302699a;
            Context context = this.f108200e.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            tb2.e eVarS0 = this.f108201f.S0();
            this.f108199d = 1;
            if (iVar.a(context, eVarS0, false, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
