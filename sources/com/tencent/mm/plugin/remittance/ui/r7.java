package com.tencent.mm.plugin.remittance.ui;

import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class r7 implements com.tencent.mm.ui.widget.dialog.l3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g7 f148620a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMEditText f148621b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f148622c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RemittanceRemarkInputHalfPage f148623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.o3 f148624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ArrayList f148625f;

    public r7(g7 g7Var, MMEditText mMEditText, kotlin.jvm.internal.h0 h0Var, RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage, com.tencent.mm.ui.widget.dialog.o3 o3Var, ArrayList arrayList) {
        this.f148620a = g7Var;
        this.f148621b = mMEditText;
        this.f148622c = h0Var;
        this.f148623d = remittanceRemarkInputHalfPage;
        this.f148624e = o3Var;
        this.f148625f = arrayList;
    }

    @Override // com.tencent.mm.ui.widget.dialog.l3
    public final void a() {
        MMEditText mMEditText = this.f148621b;
        int i16 = 0;
        this.f148620a.onResult(false, mMEditText.getText().toString(), (String) this.f148622c.f292782d);
        RemittanceRemarkInputHalfPage remittanceRemarkInputHalfPage = this.f148623d;
        remittanceRemarkInputHalfPage.f148247d.hideVKB(mMEditText);
        this.f148624e.z();
        remittanceRemarkInputHalfPage.getClass();
        ArrayList arrayList = this.f148625f;
        if (!arrayList.isEmpty()) {
            String strC1 = com.tencent.mm.sdk.platformtools.x8.c1(arrayList, ",");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRemarkInputHalfPage", "action flow: %s", strC1);
            kotlin.jvm.internal.o.d(strC1);
            if (wk5.i0.w(strC1, "1,2,1", false) || wk5.i0.w(strC1, "2,1", false)) {
                i16 = 5;
            } else if (wk5.i0.w(strC1, "1,2", false)) {
                i16 = 3;
            } else if (wk5.i0.w(strC1, "1", false)) {
                i16 = 2;
            } else if (wk5.i0.w(strC1, "2", false)) {
                i16 = 4;
            }
        }
        if (i16 == 0 || remittanceRemarkInputHalfPage.f148250g != f7.f148410d) {
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(22750, Integer.valueOf(i16), remittanceRemarkInputHalfPage.f148249f);
    }
}
