package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class h0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ String f90477d;

    public h0(l0 l0Var, String str) {
        this.f90477d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNetworkMgr", "hy: %s invokeAsync result: %s", this.f90477d, ((Bundle) obj).toString());
    }
}
