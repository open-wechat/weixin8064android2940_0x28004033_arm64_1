package com.tencent.mm.plugin.ringtone.uic;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import tw4.u7;

/* loaded from: classes.dex */
public final class y extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r3 f149213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b0 f149214e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(r3 r3Var, b0 b0Var, Continuation continuation) {
        super(2, continuation);
        this.f149213d = r3Var;
        this.f149214e = b0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new y(this.f149213d, this.f149214e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        y yVar = (y) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        yVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        r3 r3Var = this.f149213d;
        if (r3Var != null) {
            r3Var.hide();
        }
        b0 b0Var = this.f149214e;
        u7.g(b0Var.getActivity(), b0Var.getActivity().getResources().getString(R.string.bol));
        return oh5.f0.f319900a;
    }
}
