package com.tencent.mm.plugin.multitalk.ilinkservice;

import android.os.Bundle;

/* loaded from: classes6.dex */
public class h0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ String f140795d;

    public h0(l0 l0Var, String str) {
        this.f140795d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Multitalk.ILinkNetworkMgr", "hy: %s invokeAsync result: %s", this.f140795d, ((Bundle) obj).toString());
    }
}
