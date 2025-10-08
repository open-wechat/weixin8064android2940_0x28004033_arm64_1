package com.tencent.mm.ui;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class we implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f197832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiTalkRoomPopupNav f197833e;

    public we(MultiTalkRoomPopupNav multiTalkRoomPopupNav, String str) {
        this.f197833e = multiTalkRoomPopupNav;
        this.f197832d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/MultiTalkRoomPopupNav$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomPopupNav", "click enter button..", null);
        String str = this.f197832d;
        MultiTalkRoomPopupNav multiTalkRoomPopupNav = this.f197833e;
        if (str != null) {
            if (((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).Ba()) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomPopupNav", "now is in other voip..", null);
                tw4.e1.r(multiTalkRoomPopupNav.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h1z), null);
                ie0.a.h(this, "com/tencent/mm/ui/MultiTalkRoomPopupNav$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            List listMa = ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).ma(multiTalkRoomPopupNav.f185422m);
            if (((LinkedList) listMa).size() == 1) {
                multiTalkRoomPopupNav.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomPopupNav", "when only on menber do clear banner!", null);
                ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).da(str);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomPopupNav", "when only on member do exit talk!", null);
                ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class)).getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomPopupNav", "when only on member do exit talk failure! groupId:" + str, null);
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13945, 1, 0, 0, 1, multiTalkRoomPopupNav.f185422m, Integer.valueOf(multiTalkRoomPopupNav.f185430u.field_roomId), Long.valueOf(multiTalkRoomPopupNav.f185430u.field_roomKey));
            } else {
                LinkedList linkedList = (LinkedList) listMa;
                int size = linkedList.size();
                int iE = r83.j.e();
                bf bfVar = bf.Inviting;
                if (size >= iE) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomPopupNav", "now is up to the limit,memberList size:" + linkedList.size(), null);
                    tw4.e1.r(multiTalkRoomPopupNav.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h26, Integer.valueOf(r83.j.e())), null);
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr = new Object[7];
                    objArr[0] = 1;
                    objArr[1] = Integer.valueOf(multiTalkRoomPopupNav.f185425p == bfVar ? 1 : 0);
                    objArr[2] = 1;
                    objArr[3] = 1;
                    objArr[4] = multiTalkRoomPopupNav.f185422m;
                    objArr[5] = Integer.valueOf(multiTalkRoomPopupNav.f185430u.field_roomId);
                    objArr[6] = Long.valueOf(multiTalkRoomPopupNav.f185430u.field_roomKey);
                    g0Var.c(13945, objArr);
                    ie0.a.h(this, "com/tencent/mm/ui/MultiTalkRoomPopupNav$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).getClass();
                if (com.tencent.mm.plugin.multitalk.model.e3.sa().x() && (com.tencent.mm.plugin.multitalk.model.e3.sa().f141368s == k83.e4.Starting || com.tencent.mm.plugin.multitalk.model.e3.sa().f141368s == k83.e4.Creating)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomPopupNav", "now is inviting other people voip..", null);
                    tw4.e1.r(multiTalkRoomPopupNav.getContext(), com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.h1y), null);
                    com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr2 = new Object[7];
                    objArr2[0] = 1;
                    objArr2[1] = Integer.valueOf(multiTalkRoomPopupNav.f185425p == bfVar ? 1 : 0);
                    objArr2[2] = 0;
                    objArr2[3] = 1;
                    objArr2[4] = multiTalkRoomPopupNav.f185422m;
                    objArr2[5] = Integer.valueOf(multiTalkRoomPopupNav.f185430u.field_roomId);
                    objArr2[6] = Long.valueOf(multiTalkRoomPopupNav.f185430u.field_roomKey);
                    g0Var2.c(13945, objArr2);
                    ie0.a.h(this, "com/tencent/mm/ui/MultiTalkRoomPopupNav$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                    return;
                }
                com.tencent.mm.plugin.multitalk.ilinkservice.i4.INSTANCE.Z = new we$$a();
                multiTalkRoomPopupNav.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkRoomPopupNav", "now try enter multitalk:" + str, null);
                if (((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).fa(str)) {
                    ((com.tencent.mm.plugin.multitalk.model.d2) ((com.tencent.mm.plugin.multitalk.model.y) bv4.n0.c(com.tencent.mm.plugin.multitalk.model.y.class))).ga(str);
                    com.tencent.mm.plugin.report.service.g0 g0Var3 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr3 = new Object[7];
                    objArr3[0] = 1;
                    objArr3[1] = Integer.valueOf(multiTalkRoomPopupNav.f185425p == bfVar ? 1 : 0);
                    objArr3[2] = 0;
                    objArr3[3] = 0;
                    objArr3[4] = multiTalkRoomPopupNav.f185422m;
                    objArr3[5] = Integer.valueOf(multiTalkRoomPopupNav.f185430u.field_roomId);
                    objArr3[6] = Long.valueOf(multiTalkRoomPopupNav.f185430u.field_roomKey);
                    g0Var3.c(13945, objArr3);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkRoomPopupNav", "try enter fail!" + str, null);
                    Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
                    co.a.makeText(context, context.getString(R.string.h1k), 0).show();
                    com.tencent.mm.plugin.report.service.g0 g0Var4 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    Object[] objArr4 = new Object[7];
                    objArr4[0] = 1;
                    objArr4[1] = Integer.valueOf(multiTalkRoomPopupNav.f185425p == bfVar ? 1 : 0);
                    objArr4[2] = 0;
                    objArr4[3] = 1;
                    objArr4[4] = multiTalkRoomPopupNav.f185422m;
                    objArr4[5] = Integer.valueOf(multiTalkRoomPopupNav.f185430u.field_roomId);
                    objArr4[6] = Long.valueOf(multiTalkRoomPopupNav.f185430u.field_roomKey);
                    g0Var4.c(13945, objArr4);
                }
                ze zeVar = multiTalkRoomPopupNav.f185435z;
                if (zeVar != null) {
                    ((t35.q) zeVar).f360706a.f360709g.i0();
                }
            }
        }
        af.a(multiTalkRoomPopupNav.f185426q);
        multiTalkRoomPopupNav.f185416d.setVisibility(0);
        multiTalkRoomPopupNav.setNavBackgroundResource(R.drawable.b7a);
        multiTalkRoomPopupNav.f185417e.setVisibility(0);
        multiTalkRoomPopupNav.f185427r.setVisibility(8);
        ie0.a.h(this, "com/tencent/mm/ui/MultiTalkRoomPopupNav$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
