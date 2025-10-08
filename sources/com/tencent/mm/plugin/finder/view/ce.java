package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.plugin.finder.viewmodel.component.js;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.wc2;

/* loaded from: classes2.dex */
public final class ce extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f123934d;

    /* renamed from: e */
    public int f123935e;

    /* renamed from: f */
    public final /* synthetic */ FinderNPSFrameLayout f123936f;

    /* renamed from: g */
    public final /* synthetic */ wc2 f123937g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ce(FinderNPSFrameLayout finderNPSFrameLayout, wc2 wc2Var, Continuation continuation) {
        super(2, continuation);
        this.f123936f = finderNPSFrameLayout;
        this.f123937g = wc2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ce(this.f123936f, this.f123937g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ce) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        FinderNPSFrameLayout finderNPSFrameLayout;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f123935e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            FinderNPSFrameLayout finderNPSFrameLayout2 = this.f123936f;
            if (finderNPSFrameLayout2.f123516f != null) {
                this.f123934d = finderNPSFrameLayout2;
                this.f123935e = 1;
                if (FinderNPSFrameLayout.a(finderNPSFrameLayout2, this.f123937g, true, this) == aVar) {
                    return aVar;
                }
                finderNPSFrameLayout = finderNPSFrameLayout2;
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        finderNPSFrameLayout = (FinderNPSFrameLayout) this.f123934d;
        ResultKt.throwOnFailure(obj);
        finderNPSFrameLayout.c(js.f126801d);
        return oh5.f0.f319900a;
    }
}
