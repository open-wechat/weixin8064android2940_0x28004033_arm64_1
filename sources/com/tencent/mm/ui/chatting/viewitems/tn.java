package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.mm.R;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class tn implements ja0.j0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f192736a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f192737b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f192738c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vn f192739d;

    public tn(vn vnVar, String str, int i16, String str2) {
        this.f192739d = vnVar;
        this.f192736a = str;
        this.f192737b = i16;
        this.f192738c = str2;
    }

    public void a(boolean z16, String str) {
        vn vnVar = this.f192739d;
        if (!z16) {
            tw4.e1.r(vnVar.f192905s.g(), vnVar.f192905s.g().getString(R.string.msg_net_error), "");
            return;
        }
        StringBuilder sb6 = new StringBuilder("werun_daily_push_list;");
        String str2 = this.f192736a;
        sb6.append(str2);
        sb6.append(";");
        sb6.append(this.f192737b);
        String string = sb6.toString();
        ArrayList arrayList = new ArrayList();
        e64.j0 j0Var = new e64.j0();
        j0Var.f219189d = "11";
        arrayList.add(j0Var);
        e64.j0 j0Var2 = new e64.j0();
        j0Var2.f219189d = "3";
        j0Var2.f219191f = "https://support.weixin.qq.com/security/readtemplate?t=w_security_center_website/upgrade&scene=1#wechat_redirect";
        arrayList.add(j0Var2);
        s44.c1 c1Var = new s44.c1();
        c1Var.b(str2);
        c1Var.a(this.f192738c);
        c1Var.h(str);
        c1Var.f("wx7fa037cc7dfabad5@jsticket");
        c1Var.g(vnVar.f192905s.g().getString(R.string.c5b));
        c1Var.f351811a.f218997x = string;
        c1Var.c(arrayList);
        ((StatusThirdShareFeatureService) ((ja0.g0) bv4.n0.c(ja0.g0.class))).ga(vnVar.f192905s.g(), c1Var.f351811a);
    }
}
