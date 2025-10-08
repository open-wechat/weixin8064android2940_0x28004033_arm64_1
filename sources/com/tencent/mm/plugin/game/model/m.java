package com.tencent.mm.plugin.game.model;

import com.tencent.mm.autogen.events.WepkgNotifyEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.x20;

/* loaded from: classes6.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f131927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f131928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f131929f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f131930g;

    public m(String str, int i16, int i17, boolean z16) {
        this.f131927d = str;
        this.f131928e = i16;
        this.f131929f = i17;
        this.f131930g = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f131928e;
        Integer numValueOf = Integer.valueOf(i16);
        int i17 = this.f131929f;
        Integer numValueOf2 = Integer.valueOf(i17);
        String str = this.f131927d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GameControlCmdParser", "MicroMsg.Wepkg message pkgid:%s, downloadTriggerType:%d, downloadType:%d", str, numValueOf, numValueOf2);
        if (x8.K0(str)) {
            return;
        }
        WepkgNotifyEvent wepkgNotifyEvent = new WepkgNotifyEvent();
        x20 x20Var = wepkgNotifyEvent.f52338g;
        x20Var.f214538a = 1;
        x20Var.f214539b = str;
        x20Var.f214542e = i16;
        x20Var.f214543f = i17;
        wepkgNotifyEvent.e();
        if (this.f131930g) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(858L, 15L, 1L, false);
        }
    }
}
