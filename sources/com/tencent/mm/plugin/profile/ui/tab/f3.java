package com.tencent.mm.plugin.profile.ui.tab;

/* loaded from: classes9.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145219d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(0);
        this.f145219d = contactWidgetTabBizInfo;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f145219d.f145141d.getIntent().getLongExtra("finder_feed_id", 0L));
    }
}
