package com.tencent.mm.ui;

import com.hihonor.easygo.sdk.EasyGo;

/* loaded from: classes11.dex */
public class l7 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        if (m7.f195949a == null) {
            m7.f195949a = new EasyGo(com.tencent.mm.sdk.platformtools.a3.f181960a);
        }
        m7.f195950b = m7.f195949a.init(new String[]{"magicwindow"});
        oj.v0();
        if (oj.s0() && !m7.f195951c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HonorUtil", "update setLoginStatus!", null);
            m7.d(1);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HonorUtil", "initEasyGoManager normal device!! retList: %s", m7.f195950b);
    }
}
