package com.tencent.mm.pluginsdk.ui.tools;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.w9;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

/* loaded from: classes6.dex */
public abstract class p6 {

    /* renamed from: a */
    public static final String f181385a = "https://" + w9.a(R.string.fyf) + "/cgi-bin/getunreadmailcount?f=xml&appname=qqmail_weixin&charset=utf-8&clientip=0";

    public static void a(o6 o6Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.QQMailUnreadHelper", "dz[getUnreadCount]", null);
        String str = (String) rg0.j1.u().d().l(-1535680990, "");
        long jLongValue = new rj.v(com.tencent.mm.sdk.platformtools.x8.q1((Integer) rg0.j1.u().d().l(9, null))).longValue();
        int iO = -1;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || jLongValue == 0) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_QQMAIL_UNREAD_COUNT_INT, -1);
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.QQMailUnreadHelper", "dz[getUnreadEmailCountAndSet: authkey or uin is null]", null);
            com.tencent.mm.sdk.platformtools.x3.h(new k6(o6Var));
            return;
        }
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(f181385a).openConnection();
        httpURLConnection.setConnectTimeout(15000);
        httpURLConnection.setReadTimeout(20000);
        httpURLConnection.setRequestProperty("Cookie", String.format("skey=%s;uin=o%d;", str, Long.valueOf(jLongValue)));
        if (httpURLConnection.getResponseCode() >= 300) {
            try {
                httpURLConnection.getInputStream().close();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.QQMailUnreadHelper", e16.getMessage(), null);
            }
            httpURLConnection.disconnect();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.QQMailUnreadHelper", "dz[getUnreadCount http 300]", null);
            com.tencent.mm.sdk.platformtools.x3.h(new l6(o6Var));
            return;
        }
        Map mapC = da.c(com.tencent.mm.sdk.platformtools.x8.d(httpURLConnection.getInputStream()), "Response", null);
        if (mapC != null && com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".Response.error.code"), -1) == 0) {
            iO = com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".Response.result.UnreadCount"), -1);
        }
        if (iO < 0) {
            com.tencent.mm.sdk.platformtools.x3.h(new m6(o6Var));
        } else {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_QQMAIL_UNREAD_COUNT_INT, Integer.valueOf(iO));
            com.tencent.mm.sdk.platformtools.x3.h(new n6(o6Var, iO));
        }
    }
}
