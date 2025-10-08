package com.tencent.mm.plugin.game.luggage.page;

import com.tencent.mm.plugin.webview.luggage.ipc.ActiveMainProcessTask;
import com.tencent.mm.pointers.PBool;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class c0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f131461d;

    /* renamed from: e */
    public final /* synthetic */ ActiveMainProcessTask f131462e;

    /* renamed from: f */
    public final /* synthetic */ PBool f131463f;

    /* renamed from: g */
    public final /* synthetic */ Runnable f131464g;

    /* renamed from: h */
    public final /* synthetic */ String f131465h;

    public c0(x0 x0Var, long j16, ActiveMainProcessTask activeMainProcessTask, PBool pBool, Runnable runnable, String str) {
        this.f131461d = j16;
        this.f131462e = activeMainProcessTask;
        this.f131463f = pBool;
        this.f131464g = runnable;
        this.f131465h = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f131461d;
        m2.j("MicroMsg.GameWebPage", "activeIpcTask, callback", null);
        this.f131462e.r();
        synchronized (this.f131463f) {
            PBool pBool = this.f131463f;
            if (pBool.value) {
                return;
            }
            pBool.value = true;
            this.f131464g.run();
            String str = this.f131465h;
            Object obj = com.tencent.mm.plugin.wepkg.utils.n.f178285a;
            com.tencent.mm.plugin.wepkg.utils.a.c("ipcServiceStartTime", str, ec0.i.a(str), null, 0L, jCurrentTimeMillis, null);
        }
    }
}
