package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import com.tencent.mm.pluginsdk.ui.MultiSelectContactView;

/* loaded from: classes7.dex */
public class mb implements com.tencent.mm.pluginsdk.ui.g2 {

    /* renamed from: d */
    public final /* synthetic */ SnsSelectConversationAddressUI f194084d;

    public mb(SnsSelectConversationAddressUI snsSelectConversationAddressUI) {
        this.f194084d = snsSelectConversationAddressUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.g2
    public void I3(int i16, String str) throws Resources.NotFoundException {
        if (i16 != 1 || str == null) {
            return;
        }
        SnsSelectConversationAddressUI snsSelectConversationAddressUI = this.f194084d;
        snsSelectConversationAddressUI.D.remove(str);
        com.tencent.mm.plugin.sns.statistics.c0.f155083a.k(str);
        MultiSelectContactView multiSelectContactView = snsSelectConversationAddressUI.f193526i;
        if (multiSelectContactView != null) {
            multiSelectContactView.e(snsSelectConversationAddressUI.D);
        }
        snsSelectConversationAddressUI.o7();
    }
}
