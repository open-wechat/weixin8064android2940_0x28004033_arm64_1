package com.tencent.mm.plugin.profile.ui.tab;

import com.tencent.mm.plugin.profile.ui.tab.data.BizProfileDataFetcher;

/* loaded from: classes13.dex */
public final class x3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145475d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(0);
        this.f145475d = contactWidgetTabBizInfo;
    }

    @Override // di5.a
    public Object invoke() {
        ContactWidgetTabBizInfo contactWidgetTabBizInfo = this.f145475d;
        int i16 = contactWidgetTabBizInfo.f145150o;
        com.tencent.mm.storage.d3 d3Var = contactWidgetTabBizInfo.f145148m;
        String strH1 = d3Var != null ? d3Var.h1() : null;
        if (strH1 == null) {
            strH1 = "";
        }
        BizProfileDataFetcher bizProfileDataFetcher = new BizProfileDataFetcher(i16, strH1, contactWidgetTabBizInfo.f145141d, contactWidgetTabBizInfo.g(), contactWidgetTabBizInfo.h());
        bizProfileDataFetcher.f145204v = contactWidgetTabBizInfo.i() ? 1 : 0;
        bizProfileDataFetcher.f145205w = contactWidgetTabBizInfo.f145145h;
        return bizProfileDataFetcher;
    }
}
