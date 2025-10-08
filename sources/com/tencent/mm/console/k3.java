package com.tencent.mm.console;

import android.content.Intent;

/* loaded from: classes9.dex */
public class k3 implements d5 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f61733a = false;

    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (this.f61733a) {
            co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "xlog had moved.", 0).show();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Shell", "action: wechat.shell.PULL_XLOG", null);
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "start to move xlog.", 0).show();
        com.tencent.mm.sdk.platformtools.o2 o2Var = com.tencent.mm.sdk.platformtools.m2.f182329b;
        if (o2Var != null) {
            o2Var.moveLogsFromCacheDirToLogDir();
        }
        co.a.makeText(com.tencent.mm.sdk.platformtools.a3.f181960a, "xlog move success", 0).show();
        this.f61733a = true;
    }
}
