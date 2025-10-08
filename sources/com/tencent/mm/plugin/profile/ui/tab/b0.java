package com.tencent.mm.plugin.profile.ui.tab;

import android.net.Uri;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;

/* loaded from: classes13.dex */
public class b0 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d0 f145173d;

    public b0(d0 d0Var) {
        this.f145173d = d0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String str = "pages/setting/new_edit/new_edit.html?biz=" + Uri.encode(m.f145284a.b()) + "&field=intro";
        j11.w0 w0Var = new j11.w0();
        w0Var.f275967k = 1338;
        w0Var.f275954c = ((Integer) obj).intValue();
        w0Var.f275968l = "2";
        w0Var.f275952b = "wx0b2ec076ec39c786";
        w0Var.f275960f = str;
        ((oc) ((b5) bv4.n0.c(b5.class))).Ia(this.f145173d.f145184a.f145371g, w0Var);
        return oh5.f0.f319900a;
    }
}
