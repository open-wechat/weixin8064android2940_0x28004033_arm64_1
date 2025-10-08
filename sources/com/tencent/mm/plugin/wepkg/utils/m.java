package com.tencent.mm.plugin.wepkg.utils;

import com.tencent.mm.plugin.wepkg.model.WepkgCrossProcessTask;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f178282d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.wepkg.model.a f178283e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WepkgCrossProcessTask f178284f;

    public m(long j16, com.tencent.mm.plugin.wepkg.model.a aVar, WepkgCrossProcessTask wepkgCrossProcessTask) {
        this.f178282d = j16;
        this.f178283e = aVar;
        this.f178284f = wepkgCrossProcessTask;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.Wepkg.WepkgUtil", "bind service time:%s", Long.valueOf(System.currentTimeMillis() - this.f178282d));
        WepkgCrossProcessTask wepkgCrossProcessTask = this.f178284f;
        com.tencent.mm.plugin.wepkg.model.a aVar = this.f178283e;
        if (aVar != null) {
            aVar.a(wepkgCrossProcessTask);
        }
        wepkgCrossProcessTask.r();
    }
}
