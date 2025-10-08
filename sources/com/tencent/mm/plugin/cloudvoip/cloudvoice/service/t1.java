package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Bundle;

/* loaded from: classes10.dex */
public class t1 implements Runnable {
    public t1(o2 o2Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        Bundle bundle = (Bundle) com.tencent.mm.ipcinvoker.d0.f(o2.Q1, null, l2.class);
        if (bundle != null) {
            vn.v1.a(bundle.getString("device_info", ""));
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.OpenVoice.OpenVoiceService", "hy: can not get device info from mm", null);
        }
    }
}
