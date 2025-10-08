package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchFromNotifyReferrer;
import java.util.ArrayList;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class v0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f192841d;

    public v0(h1 h1Var) {
        this.f192841d = h1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppBrandNotifyMsg$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        h1 h1Var = this.f192841d;
        com.tencent.mm.plugin.appbrand.service.k4 k4Var = h1Var.f191181z;
        String str = k4Var != null ? ((com.tencent.mm.plugin.appbrand.app.x) k4Var).f70980d : null;
        gt gtVar = (gt) view.getTag();
        int iZ = h1.Z(h1Var, ((com.tencent.mm.ui.chatting.adapter.q) view.getTag(R.id.bhl)).getAdapterPosition());
        vn0.a aVarA = vn0.a.a(gtVar.f180291a.j());
        String str2 = aVarA.f384985e;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str3 = str2 == null ? "" : str2;
        String str4 = aVarA.f384983c;
        String str5 = str4 == null ? "" : str4;
        String str6 = aVarA.f384989i;
        String str7 = str6 == null ? "" : str6;
        String str8 = aVarA.f384984d;
        if (str8 == null) {
            str8 = "";
        }
        int i16 = aVarA.f384987g;
        int i17 = aVarA.f384986f;
        String str9 = aVarA.f384981a;
        String strReplaceAll = (str9 != null ? str9 : "").replaceAll("[_a-zA-Z0-9]", "*");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppBrandNotifyMsg", "on app brand(%s) container click", str8);
        j11.w0 w0Var = new j11.w0();
        w0Var.f275950a = str8;
        w0Var.f275954c = i17;
        w0Var.f275956d = i16;
        w0Var.f275960f = str7;
        w0Var.f275968l = "1162:" + str5 + ":" + strReplaceAll;
        w0Var.f275967k = com.tencent.mm.plugin.appbrand.jsapi.media.s5.CTRL_INDEX;
        AppBrandLaunchFromNotifyReferrer appBrandLaunchFromNotifyReferrer = new AppBrandLaunchFromNotifyReferrer();
        appBrandLaunchFromNotifyReferrer.f72886d = str3;
        appBrandLaunchFromNotifyReferrer.f72887e = h1Var.f191174s;
        appBrandLaunchFromNotifyReferrer.f72888f = 2;
        appBrandLaunchFromNotifyReferrer.f72889g = str5;
        appBrandLaunchFromNotifyReferrer.f72890h = strReplaceAll;
        appBrandLaunchFromNotifyReferrer.f72891i = iZ;
        appBrandLaunchFromNotifyReferrer.f72892m = str;
        w0Var.A = appBrandLaunchFromNotifyReferrer;
        ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Ia(h1Var.f191175t.g(), w0Var);
        com.tencent.mm.ui.chatting.component.i2 i2Var = (com.tencent.mm.ui.chatting.component.i2) ((hx4.o) h1Var.f191175t.f315255c.a(hx4.o.class));
        if (i2Var.j0()) {
            ((HashSet) i2Var.f187527m).add(Integer.valueOf(Math.max(0, iZ)));
        }
        this.f192841d.a0(4, str3, str5, str7, null, iZ);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppBrandNotifyMsg$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
