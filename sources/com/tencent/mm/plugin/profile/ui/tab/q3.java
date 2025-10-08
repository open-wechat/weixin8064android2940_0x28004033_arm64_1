package com.tencent.mm.plugin.profile.ui.tab;

/* loaded from: classes9.dex */
public final class q3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145317d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(0);
        this.f145317d = contactWidgetTabBizInfo;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16 = false;
        if (this.f145317d.f145141d.getIntent().getBooleanExtra("Contact_IsBizAuthor", false) && gk1.n.f247871a.a()) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
