package com.tencent.mm.ui;

import com.huawei.easygo.sdk.EasyGo;
import org.json.JSONException;

/* loaded from: classes11.dex */
public class pk implements Runnable {
    @Override // java.lang.Runnable
    public void run() throws JSONException {
        if (qk.f196400a == null) {
            qk.f196400a = new EasyGo(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        qk.f196401b = qk.f196400a.init(new String[]{"magicwindow"});
        oj.v0();
        if (oj.s0() && !qk.f196402c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.huaweiUtil", "update setLoginStatus!", null);
            qk.f(1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.huaweiUtil", "initEasyGoManager normal device!! retList: %s", qk.f196401b);
    }
}
