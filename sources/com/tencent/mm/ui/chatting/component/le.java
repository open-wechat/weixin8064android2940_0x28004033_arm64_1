package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class le implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f187740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pe f187741f;

    public le(pe peVar, com.tencent.mm.storage.i8 i8Var, View view) {
        this.f187741f = peVar;
        this.f187739d = i8Var;
        this.f187740e = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.i8 i8Var = this.f187739d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NewXmlSysMsgComponent", "[handleClickInvokeMessageSysText] is over time to delete invokeMsg:%s", Long.valueOf(i8Var.getMsgId()));
        com.tencent.mm.modelsimple.d1.L(this.f187741f.f186947d.q().getString(R.string.b5s), "", i8Var, "");
        ((com.tencent.mm.storage.k8) nt0.n8.b().v()).sb(i8Var.getMsgId(), i8Var);
        com.tencent.mm.sdk.platformtools.x3.h(new ke(this));
    }
}
