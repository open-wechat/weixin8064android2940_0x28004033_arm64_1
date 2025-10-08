package com.tencent.mm.ui.chatting;

import android.widget.TextView;
import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.viewitems.f4 f186722d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f186723e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f186724f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rn0.q f186725g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ nx4.c f186726h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WalletQueryHbStatusEvent f186727i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ boolean f186728m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(com.tencent.mm.ui.chatting.viewitems.f4 f4Var, kotlinx.coroutines.x0 x0Var, String str, rn0.q qVar, nx4.c cVar, WalletQueryHbStatusEvent walletQueryHbStatusEvent, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f186722d = f4Var;
        this.f186723e = x0Var;
        this.f186724f = str;
        this.f186725g = qVar;
        this.f186726h = cVar;
        this.f186727i = walletQueryHbStatusEvent;
        this.f186728m = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f186722d, this.f186723e, this.f186724f, this.f186725g, this.f186726h, this.f186727i, this.f186728m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a2 a2Var = (a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a2Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        com.tencent.mm.ui.chatting.viewitems.f4 f4Var = this.f186722d;
        TextView textView = f4Var.f190982c;
        if (textView != null) {
            textView.setText("");
        }
        TextView textView2 = f4Var.f190983d;
        if (textView2 != null) {
            textView2.setText("");
        }
        com.tencent.mm.ui.chatting.viewitems.f4 f4Var2 = this.f186722d;
        TextView textView3 = f4Var2.f190982c;
        if (textView3 != null) {
            textView3.post(new z1(this.f186723e, this.f186724f, this.f186725g, this.f186726h, f4Var2, this.f186727i, this.f186728m));
        }
        return oh5.f0.f319900a;
    }
}
