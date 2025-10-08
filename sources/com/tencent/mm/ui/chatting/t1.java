package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes.dex */
public final class t1 implements u1 {
    @Override // com.tencent.mm.ui.chatting.u1
    public boolean a(String str, Context context, MMFragment mMFragment, String str2) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (!str.startsWith("weixin://openNativeUrl/myDeviceList")) {
            str.startsWith("weixin://openNativeUrl/bindMyDevice");
            return false;
        }
        Intent intent = new Intent();
        intent.putExtra("device_brand_name", str2);
        oq4.l.j(context, "exdevice", ".ui.ExdeviceManageDeviceUI", intent, null);
        return true;
    }
}
