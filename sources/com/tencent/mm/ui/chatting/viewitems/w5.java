package com.tencent.mm.ui.chatting.viewitems;

import android.widget.TextView;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z5 f192936d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z5 f192937e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cn4.a f192938f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f192939g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(z5 z5Var, z5 z5Var2, cn4.a aVar, nx4.c cVar, Continuation continuation) {
        super(2, continuation);
        this.f192936d = z5Var;
        this.f192937e = z5Var2;
        this.f192938f = aVar;
        this.f192939g = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w5(this.f192936d, this.f192937e, this.f192938f, this.f192939g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        w5 w5Var = (w5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        w5Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        z5 z5Var = this.f192936d;
        TextView textView = z5Var.f193165b;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = z5Var.f193165b;
        if (textView2 != null) {
            textView2.post(new v5(this.f192937e, z5Var, this.f192938f, this.f192939g));
        }
        return oh5.f0.f319900a;
    }
}
