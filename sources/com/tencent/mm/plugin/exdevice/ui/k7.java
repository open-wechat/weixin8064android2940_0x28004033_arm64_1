package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.R;
import wq4.c06;

/* loaded from: classes7.dex */
public final class k7 implements com.tencent.mm.plugin.appbrand.service.y4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ SportHistoryUI f94003a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c06 f94004b;

    public k7(SportHistoryUI sportHistoryUI, c06 c06Var) {
        this.f94003a = sportHistoryUI;
        this.f94004b = c06Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.service.y4
    public final void a(h21.b5 b5Var) {
        if (b5Var != null) {
            com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(com.tencent.mm.sdk.platformtools.a3.f181960a);
            r1Var.g(this.f94003a.getString(R.string.k0e, b5Var.field_nickname));
            r1Var.a(true);
            r1Var.m(R.string.f45976i4);
            r1Var.b(new j7(b5Var, this.f94004b));
            r1Var.o();
        }
    }
}
