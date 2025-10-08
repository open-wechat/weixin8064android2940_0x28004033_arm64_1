package com.tencent.mm.plugin.wallet_core.utils;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public abstract class z0 {
    public static void a(JSONObject jSONObject) {
        String strOptString;
        String strOptString2;
        String strOptString3;
        if (jSONObject == null) {
            m2.e("MicroMsg.WalletNetSceneUtil", "parseLuckyMoneySnsPayData() json is null", null);
            return;
        }
        m2.j("MicroMsg.WalletNetSceneUtil", "parseLuckyMoneySnsPayData()", null);
        int iOptInt = jSONObject.optInt("is_open_sns_pay", 0);
        int iOptInt2 = jSONObject.optInt("can_open_sns_pay", 0);
        int iOptInt3 = jSONObject.optInt("is_white_user", 0);
        String strOptString4 = "";
        if (iOptInt2 == 1) {
            strOptString = jSONObject.optString("open_sns_pay_title");
            strOptString2 = jSONObject.optString("open_sns_pay_wording");
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_NEWYEAR_2016_HONGBAO_OPEN_SNS_PAY_TITLE_STRING_SYNC, strOptString);
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_NEWYEAR_2016_HONGBAO_OPEN_SNS_PAY_WORDING_STRING_SYNC, strOptString2);
        } else {
            strOptString = "";
            strOptString2 = strOptString;
        }
        m2.j("MicroMsg.WalletNetSceneUtil", "is_open_sns_pay:" + iOptInt + ", can_open_sns_pay:" + iOptInt2 + ", is_white_user:" + iOptInt3, null);
        StringBuilder sb6 = new StringBuilder("open_sns_pay_title:");
        sb6.append(strOptString);
        sb6.append(", open_sns_pay_wording:");
        sb6.append(strOptString2);
        m2.j("MicroMsg.WalletNetSceneUtil", sb6.toString(), null);
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_NEWYEAR_2016_HONGBAO_IS_OPEN_SNS_PAY_INT_SYNC, Integer.valueOf(iOptInt));
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_NEWYEAR_2016_HONGBAO_CAN_OPEN_SNS_PAY_INT_SYNC, Integer.valueOf(iOptInt2));
        rg0.j1.i();
        rg0.j1.u().d().x(y2.USERINFO_NEWYEAR_2016_HONGBAO_IS_WHITE_USER_INT_SYNC, Integer.valueOf(iOptInt3));
        if (iOptInt3 == 1) {
            strOptString4 = jSONObject.optString("set_sns_pay_title");
            strOptString3 = jSONObject.optString("set_sns_pay_wording");
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_NEWYEAR_2016_HONGBAO_SET_SNS_PAY_TITLE_STRING_SYNC, strOptString4);
            rg0.j1.i();
            rg0.j1.u().d().x(y2.USERINFO_NEWYEAR_2016_HONGBAO_SET_SNS_PAY_WORDING_STRING_SYNC, strOptString3);
        } else {
            strOptString3 = "";
        }
        m2.j("MicroMsg.WalletNetSceneUtil", "set_sns_pay_title:" + strOptString4 + ", set_sns_pay_wording:" + strOptString3, null);
        rg0.j1.i();
        rg0.j1.u().d().i(true);
    }
}
