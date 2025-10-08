package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class bt implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vt f190681d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.p f190682e;

    public bt(vt vtVar, di5.p pVar) {
        this.f190681d = vtVar;
        this.f190682e = pVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/DyeingTemplateUtil$payRecepitDetailClickJumpToWeapp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view == null) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/DyeingTemplateUtil$payRecepitDetailClickJumpToWeapp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DyeingTemplateUtil", "setClickJumpToPayDetailListener to weapp", null);
        Object tag = view.getTag();
        gt gtVar = tag instanceof gt ? (gt) tag : null;
        if ((gtVar != null ? gtVar.f180291a : null) != null) {
            vt vtVar = this.f190681d;
            if ((vtVar != null ? vtVar.f192927f : null) != null) {
                AppBrandStatObject appBrandStatObject = new AppBrandStatObject();
                StringBuilder sb6 = new StringBuilder();
                com.tencent.mm.storage.i8 i8Var = gtVar.f180291a;
                sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
                sb6.append(':');
                sb6.append(gtVar.f191144b);
                sb6.append(':');
                sb6.append(vtVar.f192927f.v());
                sb6.append(':');
                sb6.append(vtVar.f192926e);
                appBrandStatObject.f82714g = sb6.toString();
                if (((com.tencent.mm.plugin.biz.a) ((ui1.l) bv4.n0.c(ui1.l.class))).fa(gtVar.f191144b)) {
                    String str = vtVar.f192926e;
                    appBrandStatObject.f82713f = (str == null || !wk5.i0.w(str, "SUBSCRIPTION", false)) ? 1014 : 1107;
                    ((com.tencent.mm.plugin.appbrand.launching.oc) ((com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class))).Fa(vtVar.f192927f.g(), vtVar.f192922a, null, vtVar.f192924c, vtVar.f192925d, vtVar.f192923b, appBrandStatObject);
                } else {
                    appBrandStatObject.f82713f = 1043;
                    this.f190682e.invoke(gtVar.f191144b, appBrandStatObject);
                }
                ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/DyeingTemplateUtil$payRecepitDetailClickJumpToWeapp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DyeingTemplateUtil", "tplPayDetailLayout param has null !", null);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/DyeingTemplateUtil$payRecepitDetailClickJumpToWeapp$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
