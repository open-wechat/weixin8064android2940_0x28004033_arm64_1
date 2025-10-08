package com.tencent.mm.ui;

/* loaded from: classes7.dex */
public class yh implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ SingleChatInfoUI f199297a;

    public yh(SingleChatInfoUI singleChatInfoUI) {
        this.f199297a = singleChatInfoUI;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "OpenLiteApp fail", null);
        boolean z16 = SingleChatInfoUI.f185479y;
        this.f199297a.P6();
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleChatInfoUI", "OpenLiteApp success", null);
    }
}
