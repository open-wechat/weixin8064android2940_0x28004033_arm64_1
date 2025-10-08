package com.tencent.mm.plugin.profile.ui.tab;

/* loaded from: classes9.dex */
public final class z2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(0);
        this.f145485d = contactWidgetTabBizInfo;
    }

    @Override // di5.a
    public Object invoke() {
        int intExtra = this.f145485d.f145141d.getIntent().getIntExtra("biz_profile_tab_type", 0);
        return Integer.valueOf(intExtra <= 1 ? intExtra : 0);
    }
}
