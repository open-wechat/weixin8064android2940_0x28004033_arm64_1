package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class p7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f110876d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ zw2 f110877e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w7 f110878f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(zw2 zw2Var, w7 w7Var, Continuation continuation) {
        super(2, continuation);
        this.f110877e = zw2Var;
        this.f110878f = w7Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p7(this.f110877e, this.f110878f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f110876d;
        w7 w7Var = this.f110878f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            if (th0.q.Q1 == null) {
                th0.q.Q1 = new th0.q(ci0.a.f23895a.a());
            }
            th0.q qVar = th0.q.Q1;
            kotlin.jvm.internal.o.d(qVar);
            boolean z16 = this.f110877e.getInteger(18) != 1;
            AppCompatActivity activity = w7Var.getActivity();
            this.f110876d = 1;
            obj = qVar.z0(z16, activity, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((fi0.h) obj) != null) {
            w7.N3(w7Var, true, false);
        } else {
            View view = w7Var.f111038u;
            if (view != null) {
                view.setEnabled(true);
            }
        }
        return oh5.f0.f319900a;
    }
}
