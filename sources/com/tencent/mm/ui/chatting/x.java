package com.tencent.mm.ui.chatting;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class x implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppAttachNewDownloadUI f193280d;

    public x(AppAttachNewDownloadUI appAttachNewDownloadUI) {
        this.f193280d = appAttachNewDownloadUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = AppAttachNewDownloadUI.S1;
        AppAttachNewDownloadUI appAttachNewDownloadUI = this.f193280d;
        if (!appAttachNewDownloadUI.k7()) {
            ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        bs.a0 a0Var = (bs.a0) bv4.n0.c(bs.a0.class);
        String str = appAttachNewDownloadUI.F;
        ((as.s) a0Var).getClass();
        if (com.tencent.mm.pluginsdk.model.g3.l(str)) {
            bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
            bs.v vVar2 = (bs.v) bv4.n0.c(bs.v.class);
            String str2 = appAttachNewDownloadUI.F;
            ((as.a) vVar2).getClass();
            String strG = com.tencent.mm.pluginsdk.ui.tools.f.g(str2);
            ((as.a) vVar).getClass();
            if (com.tencent.mm.pluginsdk.ui.tools.f.f(strG, 0).isEmpty()) {
                bs.v vVar3 = (bs.v) bv4.n0.c(bs.v.class);
                String str3 = appAttachNewDownloadUI.C;
                ((as.a) vVar3).getClass();
                if (!((ArrayList) com.tencent.mm.pluginsdk.ui.tools.f.f181155a).contains(str3)) {
                    appAttachNewDownloadUI.m7(true);
                    ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
            }
        }
        ((kw.m) ((lw.h0) bv4.n0.c(lw.h0.class))).aa(Integer.toString(hashCode()), appAttachNewDownloadUI.F, com.tencent.mm.sdk.platformtools.z2.a(appAttachNewDownloadUI.D), 7L, appAttachNewDownloadUI.X6(), appAttachNewDownloadUI.b5());
        appAttachNewDownloadUI.R = true;
        bs.x xVar = (bs.x) bv4.n0.c(bs.x.class);
        di5.a aVar = new di5.a() { // from class: com.tencent.mm.ui.chatting.x$$a
            @Override // di5.a
            public final Object invoke() {
                com.tencent.mm.pluginsdk.model.l2 l2Var;
                AppAttachNewDownloadUI appAttachNewDownloadUI2 = this.f193281d.f193280d;
                if (!appAttachNewDownloadUI2.E1 || (l2Var = appAttachNewDownloadUI2.f186493w1) == null) {
                    ((as.a) ((bs.v) bv4.n0.c(bs.v.class))).ma(appAttachNewDownloadUI2, appAttachNewDownloadUI2.C, appAttachNewDownloadUI2.F, 1);
                } else {
                    com.tencent.mm.pluginsdk.ui.otherway.s0 s0Var = (com.tencent.mm.pluginsdk.ui.otherway.s0) l2Var;
                    s0Var.f180566b.f178988k = null;
                    s0Var.k(appAttachNewDownloadUI2);
                }
                appAttachNewDownloadUI2.q7(false);
                return null;
            }
        };
        ((x60.g) xVar).getClass();
        z60.i.f442042a.d(appAttachNewDownloadUI, 3, aVar);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/AppAttachNewDownloadUI$28", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
