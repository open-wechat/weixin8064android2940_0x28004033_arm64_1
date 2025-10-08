package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.plugin.profile.ui.widget.BizProfileServiceInfoDrawer;

/* loaded from: classes9.dex */
public final class a4 implements w65.d {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizProfileServiceInfoDrawer f145171d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContactWidgetTabBizInfo f145172e;

    public a4(BizProfileServiceInfoDrawer bizProfileServiceInfoDrawer, ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145171d = bizProfileServiceInfoDrawer;
        this.f145172e = contactWidgetTabBizInfo;
    }

    @Override // w65.d
    public void a(float f16) {
    }

    @Override // w65.d
    public void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "onDrawerDetach called", null);
        this.f145171d.t(this);
        this.f145172e.T = null;
    }

    @Override // w65.d
    public void c(boolean z16, boolean z17, int i16) {
        if (z16 || !z17) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "onDrawerOpen, close", null);
        this.f145171d.t(this);
        this.f145172e.T = null;
    }
}
