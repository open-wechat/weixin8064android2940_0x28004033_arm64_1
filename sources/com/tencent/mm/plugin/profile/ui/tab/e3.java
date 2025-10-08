package com.tencent.mm.plugin.profile.ui.tab;

/* loaded from: classes9.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(0);
        this.f145213d = contactWidgetTabBizInfo;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f145213d.f145141d.getIntent().getBooleanExtra("biz_profile_enter_from_finder", false));
    }
}
