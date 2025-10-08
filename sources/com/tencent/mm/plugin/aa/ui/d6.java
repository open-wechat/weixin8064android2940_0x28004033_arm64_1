package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import android.content.Intent;

/* loaded from: classes10.dex */
public class d6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68422a;

    public d6(PaylistAAUI paylistAAUI) {
        this.f68422a = paylistAAUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "close pay list success: %s", (Boolean) obj);
        PaylistAAUI paylistAAUI = this.f68422a;
        paylistAAUI.hideLoading();
        Dialog dialog = paylistAAUI.f68358o;
        if (dialog != null && dialog.isShowing()) {
            paylistAAUI.f68358o.dismiss();
        }
        paylistAAUI.f68353J = null;
        paylistAAUI.c7();
        paylistAAUI.removeAllOptionMenu();
        Intent intent = new Intent();
        intent.putExtra("close_aa", true);
        intent.putExtra("item_position", paylistAAUI.getIntent().getIntExtra("item_position", 0));
        intent.putExtra("item_offset", paylistAAUI.getIntent().getIntExtra("item_offset", 0));
        paylistAAUI.setResult(-1, intent);
        return null;
    }
}
