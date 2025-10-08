package com.tencent.mm.plugin.finder.live.view;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.j15;

/* loaded from: classes3.dex */
public final class da extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f109869d;

    /* renamed from: e, reason: collision with root package name */
    public int f109870e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j15 f109871f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLiveProductRecordView f109872g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ TextView f109873h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public da(j15 j15Var, FinderLiveProductRecordView finderLiveProductRecordView, TextView textView, Continuation continuation) {
        super(2, continuation);
        this.f109871f = j15Var;
        this.f109872g = finderLiveProductRecordView;
        this.f109873h = textView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new da(this.f109871f, this.f109872g, this.f109873h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((da) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.f0 f0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f109870e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            f0Var2.f292775d = nt0.kc.e() - this.f109871f.getInteger(2);
            f0Var = f0Var2;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            f0Var = (kotlin.jvm.internal.f0) this.f109869d;
            ResultKt.throwOnFailure(obj);
        }
        while (f0Var.f292775d < this.f109872g.getDURATION_MAX()) {
            f0Var.f292775d = nt0.kc.e() - this.f109871f.getInteger(2);
            ah0.v.V(new ca(this.f109873h, f0Var));
            this.f109869d = f0Var;
            this.f109870e = 1;
            if (kotlinx.coroutines.j1.b(1000L, this) == aVar) {
                return aVar;
            }
        }
        return oh5.f0.f319900a;
    }
}
