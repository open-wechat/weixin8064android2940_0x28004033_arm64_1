package com.tencent.mm.plugin.aa.ui;

import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class f6 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ PaylistAAUI f68451a;

    public f6(PaylistAAUI paylistAAUI) {
        this.f68451a = paylistAAUI;
    }

    @Override // a65.a
    public Object call(Object obj) {
        PaylistAAUI paylistAAUI = this.f68451a;
        paylistAAUI.hideLoading();
        if (((Boolean) obj).booleanValue()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "urgeAAPay success", null);
            PaylistAAUI.Z6(paylistAAUI, paylistAAUI.getContext().getString(R.string.k4e));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.PaylistAAUI", "urgeAAPay fail", null);
            PaylistAAUI.Z6(paylistAAUI, paylistAAUI.getContext().getString(R.string.k4d));
        }
        return null;
    }
}
