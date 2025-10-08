package com.tencent.mm.ui.chatting;

import android.content.Context;
import com.tencent.mm.ui.MMFragment;

/* loaded from: classes.dex */
public abstract class w1 {
    public static boolean a(String str, Context context, MMFragment mMFragment, String str2) {
        u1 v1Var;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return false;
        }
        if (str.startsWith("weixin://openNativeUrl/weixinHB")) {
            v1Var = new s1();
        } else {
            if (str.startsWith("weixin://openNativeUrl/myDeviceList") || str.startsWith("weixin://openNativeUrl/bindMyDevice")) {
                v1Var = new t1();
            } else {
                v1Var = str.startsWith("weixin://wesport/recommend") || str.startsWith("weixin://openNativeUrl/rankMyHomepage") || str.startsWith("weixin://openNativeUrl/rankSetting") ? new v1() : null;
            }
        }
        return v1Var != null && v1Var.a(str, context, mMFragment, str2);
    }
}
