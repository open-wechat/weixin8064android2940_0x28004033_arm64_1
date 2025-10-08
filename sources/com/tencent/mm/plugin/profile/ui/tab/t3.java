package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.plugin.appbrand.utils.s4;
import nt0.y7;

/* loaded from: classes9.dex */
public final class t3 implements y7 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContactWidgetTabBizInfo f145334a;

    public t3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        this.f145334a = contactWidgetTabBizInfo;
    }

    @Override // nt0.y7
    public final void a(String str, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizInfo", "update biz contact username:%s, succ: %b", str, Boolean.valueOf(z16));
        if (z16) {
            s4.b(new s3(this.f145334a, ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true)));
        }
    }
}
