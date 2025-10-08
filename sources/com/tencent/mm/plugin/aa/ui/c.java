package com.tencent.mm.plugin.aa.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes3.dex */
public class c extends com.tencent.mm.wallet_core.ui.z1 {

    /* renamed from: d */
    public final /* synthetic */ AAEntranceUI f68395d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(AAEntranceUI aAEntranceUI) {
        super(false);
        this.f68395d = aAEntranceUI;
    }

    @Override // com.tencent.mm.wallet_core.ui.z1
    public void onRealClick(View view) {
        int i16 = AAEntranceUI.f68246g;
        AAEntranceUI aAEntranceUI = this.f68395d;
        aAEntranceUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAEntranceUI", "go to contact", null);
        Intent intent = new Intent();
        intent.putExtra("key_from_scene", 1);
        intent.putExtra("Select_Conv_Type", 3);
        intent.putExtra("select_is_ret", false);
        intent.putExtra("mutil_select_is_ret", false);
        intent.putExtra("Select_block_List", nt0.w1.s());
        rg0.j1.i();
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_RECENT_LAUNCH_AA_GROUP_STRING_SYNC, null);
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        intent.putExtra("recent_remittance_contact_list", str);
        oq4.l.n(aAEntranceUI.getContext(), "remittance", ".ui.SelectRemittanceContactUI", intent, 1);
    }
}
