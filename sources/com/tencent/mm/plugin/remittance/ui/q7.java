package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class q7 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g7 f148600a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f148601b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ RemittanceRemarkInputHalfPage f148602c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f148603d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148604e;

    public q7(g7 g7Var, kotlin.jvm.internal.h0 h0Var, RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage, MMEditText mMEditText, com.tencent.mm.ui.widget.dialog.o3 o3Var) {
        this.f148600a = g7Var;
        this.f148601b = h0Var;
        this.f148602c = remittanceRemarkInputHalfPage;
        this.f148603d = mMEditText;
        this.f148604e = o3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        this.f148600a.onResult(true, null, (String) this.f148601b.f292782d);
        this.f148602c.f148247d.hideVKB(this.f148603d);
        this.f148604e.z();
    }
}
