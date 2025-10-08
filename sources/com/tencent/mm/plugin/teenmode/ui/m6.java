package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class m6 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163171a;

    public m6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        this.f163171a = teenModePrivatePwdUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        l44.a0 a0Var = (l44.a0) bv4.n0.c(l44.a0.class);
        TeenModePrivatePwdUI teenModePrivatePwdUI = this.f163171a;
        a0Var.O5(teenModePrivatePwdUI.getContext(), 7, "" + System.currentTimeMillis(), teenModePrivatePwdUI.getString(R.string.jtt), null, null, null, new l6(teenModePrivatePwdUI));
    }
}
