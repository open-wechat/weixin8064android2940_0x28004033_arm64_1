package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes6.dex */
public class h4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e5 f187472d;

    public h4(e5 e5Var) {
        this.f187472d = e5Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/ChattingMoreComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        e5 e5Var = this.f187472d;
        hx4.w wVar = (hx4.w) e5Var.f186947d.f315255c.a(hx4.w.class);
        if (wVar == null || ((com.tencent.mm.ui.chatting.adapter.k) wVar).G0() == 0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingMoreBtnBarHelper", "ignore click del btn, selected items count is 0", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        List listK0 = e5Var.k0();
        if (com.tencent.mm.ui.chatting.j3.q(listK0)) {
            tw4.e1.x(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.bkp), "", e5Var.f186947d.g().getString(R.string.f45681h), new i4(this));
            ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (com.tencent.mm.ui.chatting.j3.r(listK0)) {
            tw4.e1.x(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.bkq), "", e5Var.f186947d.g().getString(R.string.f45681h), new j4(this));
            ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (com.tencent.mm.ui.chatting.j3.p(listK0)) {
            tw4.e1.x(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.bko), "", e5Var.f186947d.g().getString(R.string.f45681h), new k4(this));
            ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        px4.f fVar = px4.f.f331801a;
        nx4.c cVar = e5Var.f186947d;
        com.tencent.mm.storage.d3 d3Var = e5Var.f187308h;
        di5.a aVar = new di5.a() { // from class: com.tencent.mm.ui.chatting.component.h4$$a
            @Override // di5.a
            public final Object invoke() {
                this.f187473d.f187472d.j0();
                return null;
            }
        };
        boolean zS = com.tencent.mm.ui.chatting.j3.s(listK0);
        if (cVar == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeSendToOtherApp", "do send to mail fail, context is null", null);
        } else {
            if (!listK0.isEmpty()) {
                if (d3Var == null || ((int) d3Var.f61774x2) <= 0) {
                    str = "(Landroid/view/View;)V";
                    str2 = "onClick";
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeSendToOtherApp", "do send to mail fail, contact error", null);
                } else {
                    Activity activityG = cVar.g();
                    kotlin.jvm.internal.o.d(activityG);
                    String strB = fVar.b(activityG, d3Var);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingEditModeSendToOtherApp", "gen subject fail", null);
                    } else {
                        qx4.c cVar2 = new qx4.c(activityG, listK0, d3Var);
                        cVar2.f340889k = strB;
                        ArrayList arrayList2 = new ArrayList();
                        HashSet hashSet = new HashSet();
                        str = "(Landroid/view/View;)V";
                        hashSet.add(com.tencent.mm.sdk.platformtools.a3.f181961b);
                        Intent intentA = fVar.a(cVar2);
                        str2 = "onClick";
                        List<ResolveInfo> listQueryIntentActivities = activityG.getPackageManager().queryIntentActivities(intentA, 131072);
                        kotlin.jvm.internal.o.d(listQueryIntentActivities);
                        Iterator it = listQueryIntentActivities.iterator();
                        while (it.hasNext()) {
                            ResolveInfo resolveInfo = (ResolveInfo) it.next();
                            Iterator it5 = it;
                            if (!hashSet.contains(resolveInfo.activityInfo.packageName)) {
                                hashSet.add(resolveInfo.activityInfo.packageName);
                                arrayList2.add(new com.tencent.mm.pluginsdk.model.a(resolveInfo, intentA));
                            }
                            it = it5;
                        }
                        com.tencent.mm.pluginsdk.model.d2 d2Var = new com.tencent.mm.pluginsdk.model.d2("wechat/multi_send", null);
                        com.tencent.mm.pluginsdk.model.c2 c2Var = new com.tencent.mm.pluginsdk.model.c2();
                        c2Var.f178965a = arrayList2;
                        c2Var.f178966b = new px4.b(cVar2);
                        c2Var.f178968d = intentA;
                        if (zS) {
                            c2Var.f178967c = new px4.d(cVar, activityG);
                        }
                        Map map = c2Var.f178969e;
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj : listK0) {
                            if (((com.tencent.mm.storage.i8) obj) != null) {
                                arrayList3.add(obj);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(ph5.d0.q(arrayList3, 10));
                        Iterator it6 = arrayList3.iterator();
                        while (it6.hasNext()) {
                            com.tencent.mm.storage.i8 i8Var = (com.tencent.mm.storage.i8) it6.next();
                            Iterator it7 = it6;
                            StringBuilder sb6 = new StringBuilder("{\"msgid\":");
                            sb6.append(i8Var != null ? Long.valueOf(i8Var.P0()) : null);
                            sb6.append(";\"msg_type\":");
                            sb6.append(i8Var != null ? Integer.valueOf(zu4.o.d(i8Var)) : null);
                            sb6.append(";\"inner_msg_type\":");
                            sb6.append(i8Var != null ? Integer.valueOf(zu4.o.a(i8Var)) : null);
                            sb6.append(";\"send_time\":");
                            sb6.append(i8Var != null ? Long.valueOf(i8Var.getCreateTime()) : null);
                            sb6.append('}');
                            arrayList4.add(sb6.toString());
                            it6 = it7;
                        }
                        map.put("selected_msg_list", ph5.n0.e0(arrayList4, "#", null, null, 0, null, null, 62, null));
                        LinkedList linkedList = (LinkedList) listK0;
                        map.put("selected_how_many_msgs_to_forward", Integer.valueOf(linkedList.size()));
                        d2Var.f178987j = c2Var;
                        d2Var.f178986i = aVar;
                        d2Var.f178984g = 7;
                        d2Var.f178982e = d3Var.h1();
                        bs.x xVar = (bs.x) bv4.n0.c(bs.x.class);
                        int i16 = d2Var.f178984g;
                        px4.a aVar2 = new px4.a(activityG, d2Var, cVar2);
                        ((x60.g) xVar).getClass();
                        z60.i.f442042a.d(activityG, i16, aVar2);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10811, 9, Integer.valueOf(linkedList.size()));
                    }
                }
                ix4.f0.f274998a.b(listK0, oa.a.SHARE, e5Var.f186947d.v());
                ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$4", "android/view/View$OnClickListener", str2, str);
            }
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChattingEditModeSendToOtherApp", "do send to mail fail, select item empty", null);
        }
        str = "(Landroid/view/View;)V";
        str2 = "onClick";
        ix4.f0.f274998a.b(listK0, oa.a.SHARE, e5Var.f186947d.v());
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingMoreComponent$4", "android/view/View$OnClickListener", str2, str);
    }
}
