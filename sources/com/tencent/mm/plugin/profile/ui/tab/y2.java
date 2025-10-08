package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes13.dex */
public final class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ r4 f145479d;

    /* renamed from: e */
    public final /* synthetic */ ContactWidgetTabBizInfo f145480e;

    public y2(r4 r4Var, ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145479d = r4Var;
        this.f145480e = contactWidgetTabBizInfo;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "checkCrash clear crash flag", null);
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145480e;
        this.f145479d.C(contactWidgetTabBizInfo.f145159v, false);
        contactWidgetTabBizInfo.f145158u = false;
    }
}
