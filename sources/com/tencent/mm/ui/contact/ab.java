package com.tencent.mm.ui.contact;

/* loaded from: classes7.dex */
public class ab implements com.tencent.mm.pluginsdk.ui.g2 {

    /* renamed from: d */
    public final /* synthetic */ SnsAddressUI f193662d;

    public ab(SnsAddressUI snsAddressUI) {
        this.f193662d = snsAddressUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) {
        if (i16 != 1 || str == null) {
            return;
        }
        SnsAddressUI snsAddressUI = this.f193662d;
        snsAddressUI.D.remove(str);
        snsAddressUI.n7();
    }
}
