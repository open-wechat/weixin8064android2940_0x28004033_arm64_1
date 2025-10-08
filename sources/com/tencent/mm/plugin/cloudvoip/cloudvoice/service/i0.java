package com.tencent.mm.plugin.cloudvoip.cloudvoice.service;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class i0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ String f90480d;

    public i0(j0 j0Var, String str) {
        this.f90480d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenVoice.OpenVoiceNetworkMgr", "hy: %s invokeAsync result: %s", this.f90480d, ((Bundle) obj).toString());
    }
}
