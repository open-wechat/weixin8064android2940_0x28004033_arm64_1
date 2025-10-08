package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.z9;

/* loaded from: classes6.dex */
public enum l0 {
    INSTANCE;

    public final void a(int i16) {
        String str = com.tencent.mm.app.z.f51272c;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNetworkMgr", "hy: %s operate network change: %d", str, Integer.valueOf(i16));
        Bundle bundle = new Bundle();
        bundle.putString("from_process", str);
        bundle.putInt("opcode", i16);
        com.tencent.mm.ipcinvoker.d0.d(z9.f182649a, bundle, k0.class, new h0(this, str));
    }
}
