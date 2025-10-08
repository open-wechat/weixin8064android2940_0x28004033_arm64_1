package com.tencent.mm.plugin.profile.ui.tab;

import android.os.Bundle;

/* loaded from: classes9.dex */
public final class y3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ContactWidgetTabBizInfo f145481d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y3(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(0);
        this.f145481d = contactWidgetTabBizInfo;
    }

    @Override // di5.a
    public Object invoke() {
        Bundle bundleExtra = this.f145481d.f145141d.getIntent().getBundleExtra("Contact_Ext_Args");
        if (bundleExtra != null) {
            return bundleExtra.getString("Contact_Ext_Args_Search_Click_Id", "");
        }
        return null;
    }
}
