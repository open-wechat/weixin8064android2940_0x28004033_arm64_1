package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.res.Resources;
import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class w90 extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ x90 f128176d;

    /* renamed from: e */
    public final /* synthetic */ int f128177e;

    /* renamed from: f */
    public final /* synthetic */ long f128178f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w90(x90 x90Var, int i16, long j16, Continuation continuation) {
        super(2, continuation);
        this.f128176d = x90Var;
        this.f128177e = i16;
        this.f128178f = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w90(this.f128176d, this.f128177e, this.f128178f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        w90 w90Var = (w90) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w90Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        x90 x90Var = this.f128176d;
        String string = x90Var.getActivity().getResources().getString(this.f128177e);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        TextView textView = x90Var.f128272d;
        if (textView != null) {
            textView.setText(string);
        }
        TextView textView2 = x90Var.f128272d;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        TextView textView3 = x90Var.f128272d;
        if (textView3 != null) {
            textView3.post(new v90(this.f128178f, x90Var, string));
        }
        return oh5.f0.f319900a;
    }
}
