package com.tencent.mm.plugin.wallet_core.id_verify;

/* loaded from: classes10.dex */
public class v2 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayRealnameVerifyIdInputUI f169500d;

    public v2(WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI) {
        this.f169500d = wcPayRealnameVerifyIdInputUI;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "[detailAddressLD onChanged] s\uff1a%s", (String) obj);
        WcPayRealnameVerifyIdInputUI wcPayRealnameVerifyIdInputUI = this.f169500d;
        if (wcPayRealnameVerifyIdInputUI.A) {
            wcPayRealnameVerifyIdInputUI.f169266i.setText(((String) wcPayRealnameVerifyIdInputUI.B.f169448o.getValue()) + ((String) wcPayRealnameVerifyIdInputUI.B.f169449p.getValue()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WcPayRealnameVerifyIdInputUI", "[detailAddressLD onChanged] setText\uff0cvm.areaStrLD\uff1a%s\uff0c vm.detailAddressLD\uff1a%s", wcPayRealnameVerifyIdInputUI.B.f169448o.getValue(), wcPayRealnameVerifyIdInputUI.B.f169449p.getValue());
        }
    }
}
