package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class e6 implements e65.e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68437a;

    public e6(PaylistAAUI paylistAAUI) {
        this.f68437a = paylistAAUI;
    }

    @Override // e65.e
    public void a(Object obj) {
        PaylistAAUI paylistAAUI = this.f68437a;
        paylistAAUI.hideLoading();
        if (!(obj instanceof String) || obj.toString().equalsIgnoreCase("ok")) {
            PaylistAAUI.Z6(paylistAAUI, paylistAAUI.getContext().getString(R.string.k4d));
        } else {
            PaylistAAUI.Z6(paylistAAUI, obj.toString());
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Aa.PaylistAAUI", "urgeAAPay fail", null);
    }
}
