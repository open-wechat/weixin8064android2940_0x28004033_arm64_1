package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.NotifyGroupTodoEvent;
import com.tencent.mm.autogen.events.OpenNoteFromSessionEvent;
import com.tencent.mm.plugin.wallet_core.utils.WCPaySessionInfoRecorder$JsApiPayInfo;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import wq4.hx6;

/* loaded from: classes7.dex */
public abstract class i1 {
    public static void a(nx4.c cVar, com.tencent.mm.storage.i8 i8Var, rn0.q qVar, tz4.w0 w0Var) {
        try {
            String str = cVar.B() ? "2" : "1";
            String strV = cVar.v();
            String strC = zu4.o.c(i8Var);
            Integer numValueOf = cVar.B() ? Integer.valueOf(((hw.a) ((iw.i) bv4.n0.c(iw.i.class))).aa(cVar.v())) : null;
            String str2 = qVar.f347434h2;
            String str3 = qVar.f347426f2;
            final HashMap map = new HashMap();
            map.put("card_id", Long.valueOf(i8Var.P0()));
            map.put("card_type", "3");
            map.put("appid", str2);
            map.put("pagepath", str3);
            map.put(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, str);
            map.put("chatroomid", strV);
            map.put("share_username", strC);
            if (numValueOf != null) {
                map.put("chatroomuv", numValueOf);
            }
            final lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.i1$$a
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    View view = a2Var.convertView;
                    kq1.a aVar = (kq1.a) vVar;
                    aVar.pe(view, "chatting_item_appmsg_appbrand_container_view");
                    aVar.Xd(a2Var.convertView, map);
                    aVar.xd(a2Var.convertView, 40, 12, false);
                }
            });
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemAppMsg", e16, "report error", new Object[0]);
        }
    }

    public static void b(View view, int i16, int i17, int i18, int i19) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        if (view == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams()) == null) {
            return;
        }
        marginLayoutParams.setMargins(i16, i17, i18, i19);
        view.setLayoutParams(marginLayoutParams);
    }

    public static String c(String str) {
        if (str == null || !str.startsWith("wcf://")) {
            str = "file://" + str;
        }
        if (!com.tencent.mm.sdk.platformtools.y1.g(str)) {
            return str;
        }
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        return "file://" + com.tencent.mm.modelimage.c2.ya().d1(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:161:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean d(rn0.q r28, android.view.View r29, nx4.c r30, com.tencent.mm.ui.chatting.viewitems.a0 r31, com.tencent.mm.storage.i8 r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 487
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.i1.d(rn0.q, android.view.View, nx4.c, com.tencent.mm.ui.chatting.viewitems.a0, com.tencent.mm.storage.i8):boolean");
    }

    public static boolean e(nx4.c cVar, String str, String str2, String str3, boolean z16, Bundle bundle) {
        Intent intentPutExtra = new Intent().putExtra("key_video_url", str);
        intentPutExtra.putExtra("key_video_url", str);
        intentPutExtra.putExtra("key_cover_path", str3);
        intentPutExtra.putExtra("key_auto_save", z16);
        intentPutExtra.putExtra("key_local_file_path", str2);
        intentPutExtra.putExtra("key_ext_data", bundle);
        intentPutExtra.putExtra("key_scene", 1);
        oq4.l.j(cVar.g(), "appbrand", ".ui.AppBrandVideoPreviewUI", intentPutExtra, null);
        return true;
    }

    public static void f(rn0.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, ss ssVar) {
        int i16 = qVar.f347438i2;
        if (i16 == 0 || i16 == 2 || i16 == 3) {
            String strV = cVar.v();
            String strA = ssVar.a(cVar, i8Var);
            com.tencent.mm.plugin.wallet_core.utils.u0 u0Var = com.tencent.mm.plugin.wallet_core.utils.u0.f170955a;
            String str = qVar.f347430g2;
            com.tencent.mm.plugin.wallet_core.utils.o0 o0Var = com.tencent.mm.plugin.wallet_core.utils.p0.f170927e;
            u0Var.a(str, new WCPaySessionInfoRecorder$JsApiPayInfo(strV, strA, 0, "", ""));
        }
    }

    public static void g(com.tencent.mm.storage.i8 i8Var) {
        boolean zJ;
        com.tencent.mm.ui.tools.wb wbVar = com.tencent.mm.ui.tools.wb.f197498a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VoiceStateHolder", "open appBrand", null);
        wbVar.b(false);
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsg", "handleAppBrandClickIncludeTodo: msginfo is null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(i8Var.a2())) {
            return;
        }
        rm.c cVarG0 = ((nm.j) bv4.n0.c(nm.j.class)).fa().G0(i8Var.V0(), i8Var.a2());
        if (cVarG0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsg", "handleAppBrandClickIncludeTodo stoTodo(%s) == null", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(i8Var.a2())));
            return;
        }
        boolean zE = km.j0.e(cVarG0);
        if (zE) {
            zJ = km.j0.j(cVarG0);
            if (zJ) {
                NotifyGroupTodoEvent notifyGroupTodoEvent = new NotifyGroupTodoEvent();
                dl.ql qlVar = notifyGroupTodoEvent.f51891g;
                qlVar.f213924a = 3;
                qlVar.f213925b = i8Var.V0();
                qlVar.f213926c = i8Var.a2();
                notifyGroupTodoEvent.b(Looper.getMainLooper());
            }
        } else {
            zJ = false;
        }
        km.k0.a(i8Var.V0(), 0, 3, i8Var.a2(), km.j0.c(i8Var));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsg", "handleAppBrandClickIncludeTodo stoTodo(%s) update finish(%s %s)", Boolean.valueOf(com.tencent.mm.sdk.platformtools.x8.K0(i8Var.a2())), Boolean.valueOf(zJ), Boolean.valueOf(zE));
    }

    public static void h(rn0.q qVar, nx4.c cVar, Intent intent) {
        tn0.a aVar = (tn0.a) qVar.x(tn0.a.class);
        if (aVar == null || !aVar.f365969b) {
            return;
        }
        Bundle bundleExtra = intent.getBundleExtra("jsapiargs");
        if (bundleExtra == null) {
            bundleExtra = new Bundle();
        }
        bundleExtra.putBoolean("k_is_secret_msg", true);
        hx6 hx6Var = new hx6();
        hx6Var.f401137d = (int) (System.currentTimeMillis() / 1000);
        hx6Var.f401140g = cVar.B() ? 2 : 1;
        hx6Var.f401141h = cVar.v();
        hx6Var.f401138e = qVar.f347439j;
        hx6Var.f401139f = qVar.f347415d;
        try {
            bundleExtra.putByteArray("key_webview_secret_msg_info", hx6Var.toByteArray());
            intent.putExtra("jsapiargs", bundleExtra);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemAppMsg", e16, "fillWebPageSecretMsgInfo exception", new Object[0]);
        }
    }

    public static void i(Runnable runnable) {
        if (com.tencent.mm.sdk.platformtools.r3.c()) {
            com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a.d(runnable);
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(runnable);
        }
    }

    public static com.tencent.mm.sdk.platformtools.q3 j() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a;
        }
        return null;
    }

    public static void k(rn0.q qVar, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        OpenNoteFromSessionEvent openNoteFromSessionEvent = new OpenNoteFromSessionEvent();
        openNoteFromSessionEvent.f51947g.f214266c = cVar.g();
        openNoteFromSessionEvent.f51947g.f214264a = i8Var.getMsgId();
        openNoteFromSessionEvent.f51947g.f214269f = i8Var.V0();
        openNoteFromSessionEvent.f51947g.f214267d = cVar.B();
        dl.un unVar = openNoteFromSessionEvent.f51947g;
        unVar.f214265b = qVar.f347428g0;
        unVar.f214270g = 6;
        unVar.f214272i = nt0.s9.q(i8Var);
        openNoteFromSessionEvent.e();
    }

    public static void l(com.tencent.mm.storage.i8 i8Var, g0 g0Var, nx4.c cVar, int i16) {
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsg", "handleAppBrandClickIncludeTodo: msginfo is null", null);
            return;
        }
        if (!com.tencent.mm.sdk.platformtools.r4.H("group_to_do").getBoolean("introduce_dialog_first", true)) {
            m(i8Var, g0Var, cVar, i16, 0);
            return;
        }
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("group_to_do");
        r4VarH.getClass();
        r4VarH.putBoolean("introduce_dialog_first", false);
        Activity activityG = cVar.g();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(i8Var.a2());
        String strV = cVar.v();
        String strA2 = i8Var.a2();
        String strC = km.j0.c(i8Var);
        j1 j1Var = new j1(i8Var, g0Var, cVar, i16);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) activityG, 1, false);
        View viewInflate = View.inflate(activityG, R.layout.d1g, null);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.oe_);
        if (com.tencent.mm.sdk.platformtools.k2.j()) {
            imageView.setImageResource(R.drawable.cgl);
        } else {
            imageView.setImageResource(R.drawable.cgm);
        }
        h3 h3Var = new h3(null);
        viewInflate.findViewById(R.id.oed).setOnClickListener(new l1(h3Var, i1Var, j1Var));
        i1Var.f198461i = new m1(i1Var, viewInflate);
        i1Var.f198453d = new n1(h3Var, strV, 0, zK0, strA2, strC);
        i1Var.e(true);
        i1Var.u();
    }

    public static void m(com.tencent.mm.storage.i8 i8Var, g0 g0Var, nx4.c cVar, int i16, int i17) {
        String strA2;
        if (i8Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemAppMsg", "handleAppBrandClickIncludeTodo: msginfo is null", null);
            return;
        }
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(i8Var.a2());
        Activity activityG = cVar.g();
        String strV0 = i8Var.V0();
        if (!com.tencent.mm.sdk.platformtools.x8.K0(i8Var.a2())) {
            strA2 = i8Var.a2();
        } else if (i8Var.B2()) {
            strA2 = "related_msgid_" + i8Var.P0();
        } else {
            rn0.q qVarU = rn0.q.u(i8Var.j());
            if (qVarU == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.roomTodo.RoomTodoHelp", "content is null", null);
                strA2 = "";
            } else {
                rn0.a aVar = (rn0.a) qVarU.x(rn0.a.class);
                if (aVar == null || com.tencent.mm.sdk.platformtools.x8.K0(aVar.f347180t)) {
                    strA2 = "related_msgid_" + i8Var.P0();
                } else {
                    strA2 = aVar.f347180t;
                }
            }
        }
        km.j0.h(activityG, strV0, strA2, km.j0.c(i8Var), zK0, 2, i16, i17, new k1(zK0, g0Var, cVar, i8Var));
    }

    public static boolean n(com.tencent.mm.storage.i8 i8Var, rn0.q qVar, nx4.c cVar) {
        if (i8Var == null || qVar == null) {
            return false;
        }
        if (!vt0.g.a(qVar)) {
            if (!(qVar.f347435i == 44)) {
                return false;
            }
        }
        return nt0.kc.c() - i8Var.getCreateTime() < rm.e.f346921e.longValue() && nt0.b2.W(cVar.v());
    }

    public static boolean o(rn0.q qVar) {
        mh4.f2 f2Var = (mh4.f2) qVar.x(mh4.f2.class);
        return (f2Var == null || com.tencent.mm.sdk.platformtools.x8.K0(f2Var.f305129b)) ? false : true;
    }

    public static void p(TextView textView, rn0.q qVar) {
        int i16 = qVar.f347494w2;
        if (i16 == 1) {
            textView.setText(R.string.qt);
        } else if (i16 != 2) {
            textView.setText(R.string.lc);
        } else {
            textView.setText(R.string.qs);
        }
        textView.setVisibility(0);
    }

    public static void q(Intent intent, com.tencent.mm.storage.i8 i8Var, rn0.q qVar) {
        intent.putExtra("webpageTitle", qVar.f347423f);
        intent.putExtra("thumbUrl", qVar.f347499y);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        intent.putExtra("thumbPath", com.tencent.mm.modelimage.c2.ya().p3(i8Var, i8Var.I0(), true));
    }

    public static void r(View view, int i16) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_group_todo_disable, 0) == 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg", "setTodoContainerVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg", "setTodoContainerVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg", "setTodoContainerVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg", "setTodoContainerVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static boolean s(rn0.q qVar, a2 a2Var) {
        if (!o(qVar)) {
            return false;
        }
        a2Var.f190502i.setVisibility(0);
        a2Var.f190494e.setVisibility(0);
        a2Var.f190494e.setText(R.string.jzt);
        a2Var.f190496f.setVisibility(0);
        a2Var.f190496f.setImageResource(R.drawable.cgn);
        return true;
    }

    public static void t(boolean z16, a2 a2Var, nx4.c cVar) {
        if (a2Var == null) {
            return;
        }
        if (z16) {
            a2Var.f190513n0.setBackgroundResource(R.drawable.mr);
            a2Var.f190515o0.setTextColor(cVar.g().getResources().getColor(R.color.BW_100_Alpha_0_8));
            a2Var.f190515o0.setText(R.string.ft_);
        } else {
            a2Var.f190513n0.setBackgroundResource(R.drawable.ms);
            a2Var.f190515o0.setTextColor(cVar.g().getResources().getColor(R.color.m));
            a2Var.f190515o0.setText(R.string.ftb);
        }
    }
}
