package com.tencent.mm.plugin.aa.ui;

import java.util.ArrayList;

/* loaded from: classes7.dex */
public class a4 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f68376a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ LaunchAAUI f68377b;

    public a4(LaunchAAUI launchAAUI, String str) {
        this.f68377b = launchAAUI;
        this.f68376a = str;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public void a(boolean z16, String str, int i16) {
        LaunchAAUI launchAAUI = this.f68377b;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "click launchDialog cancel\uff0cmode\uff1a%s\uff0csubmode\uff1a%s", Integer.valueOf(launchAAUI.f68322i), Integer.valueOf(launchAAUI.f68324m));
            launchAAUI.W6(13);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Aa.LaunchAAUI", "click launchDialog confirm\uff0cmode\uff1a%s\uff0csubmode\uff1a%s", Integer.valueOf(launchAAUI.f68322i), Integer.valueOf(launchAAUI.f68324m));
        launchAAUI.getClass();
        launchAAUI.j7(launchAAUI, this.f68376a, false, new ArrayList());
        launchAAUI.W6(12);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 8, 4);
    }
}
