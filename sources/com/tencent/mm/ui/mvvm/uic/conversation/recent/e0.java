package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class e0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.l0 f196144d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f196145e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n0 f196146f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.m f196147g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(x25.l0 l0Var, kotlin.jvm.internal.h0 h0Var, n0 n0Var, x25.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f196144d = l0Var;
        this.f196145e = h0Var;
        this.f196146f = n0Var;
        this.f196147g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e0(this.f196144d, this.f196145e, this.f196146f, this.f196147g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e0 e0Var = (e0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x25.l0 l0Var = this.f196144d;
        boolean zE = l0Var.e();
        x25.m mVar = this.f196147g;
        kotlin.jvm.internal.h0 h0Var = this.f196145e;
        if (zE) {
            View view = (View) h0Var.f292782d;
            if (view != null) {
                mVar.f419622b.invoke(view);
            }
            h0Var.f292782d = null;
        } else {
            n0 n0Var = this.f196146f;
            View viewInflate = ad.b(n0Var.getActivity()).inflate(R.layout.f44250ip, (ViewGroup) mVar.f419623c, false);
            viewInflate.setOnClickListener(new d0(n0Var, l0Var));
            mVar.f419622b.invoke(viewInflate);
            h0Var.f292782d = viewInflate;
        }
        return oh5.f0.f319900a;
    }
}
