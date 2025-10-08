package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.transmit.SelectConversationUI;

/* loaded from: classes.dex */
public final class v1 implements u1 {
    @Override // com.tencent.mm.ui.chatting.u1
    public boolean a(String str, Context context, MMFragment mMFragment, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (str.startsWith("weixin://wesport/recommend") && mMFragment != null) {
            Intent intent = new Intent(context, (Class<?>) SelectConversationUI.class);
            intent.putExtra("Select_Talker_Name", str2);
            intent.putExtra("Select_block_List", str2);
            intent.putExtra("Select_Conv_Type", 3);
            intent.putExtra("Select_Send_Card", true);
            mMFragment.startActivityForResult(intent, 224);
            return true;
        }
        if (!str.startsWith("weixin://openNativeUrl/rankMyHomepage")) {
            if (!str.startsWith("weixin://openNativeUrl/rankSetting")) {
                return false;
            }
            oq4.l.h(context, "exdevice", ".ui.ExdeviceSettingUI");
            return true;
        }
        String strS = nt0.w1.s();
        if (com.tencent.mm.sdk.platformtools.x8.K0(strS)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizNativeUrlDispatcher", "Get username from UserInfo return null or nil.", null);
            return false;
        }
        Intent intent2 = new Intent();
        intent2.putExtra(gl.d4.COL_USERNAME, strS);
        oq4.l.j(context, "exdevice", ".ui.ExdeviceProfileUI", intent2, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizNativeUrlDispatcher", "Jump to ExdeviceProfileUI.", null);
        return true;
    }
}
