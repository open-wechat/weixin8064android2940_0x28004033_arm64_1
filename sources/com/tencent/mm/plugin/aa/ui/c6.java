package com.tencent.mm.plugin.aa.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class c6 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68403a;

    public c6(PaylistAAUI paylistAAUI) {
        this.f68403a = paylistAAUI;
    }

    @Override // e65.e
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "close pay list failed: %s", obj);
        PaylistAAUI paylistAAUI = this.f68403a;
        paylistAAUI.hideLoading();
        Dialog dialog = paylistAAUI.f68358o;
        if (dialog != null && dialog.isShowing()) {
            paylistAAUI.f68358o.dismiss();
        }
        if (obj instanceof String) {
            co.a.makeText(paylistAAUI, obj.toString(), 1).show();
        } else {
            co.a.makeText(paylistAAUI, R.string.b9b, 1).show();
        }
    }
}
