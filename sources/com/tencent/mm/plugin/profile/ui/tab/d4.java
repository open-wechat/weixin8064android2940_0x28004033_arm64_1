package com.tencent.mm.plugin.profile.ui.tab;

import android.net.Uri;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;

/* loaded from: classes7.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ContactWidgetTabBizInfo f145188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(ContactWidgetTabBizInfo contactWidgetTabBizInfo) {
        super(1);
        this.f145188d = contactWidgetTabBizInfo;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        String str = "pages/setting/setting.html?biz=" + Uri.encode(bu0.v0.f17959c);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275967k = 1338;
        w0Var.f275954c = iIntValue;
        w0Var.f275968l = "1";
        w0Var.f275952b = "wx0b2ec076ec39c786";
        w0Var.f275960f = str;
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(this.f145188d.f145141d, w0Var);
        return oh5.f0.f319900a;
    }
}
