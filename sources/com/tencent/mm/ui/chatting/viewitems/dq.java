package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.MessageSecurityInterceptStruct;
import com.tencent.mm.plugin.finder.storage.ad0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes7.dex */
public abstract class dq {
    public static void a(com.tencent.mm.storage.i8 i8Var, int i16, int i17) {
        int iJ;
        if (i8Var != null && (iJ = nt0.s9.j(i8Var)) > 0) {
            MessageSecurityInterceptStruct messageSecurityInterceptStruct = new MessageSecurityInterceptStruct();
            int i18 = (com.tencent.mm.storage.d3.E4(i8Var.V0()) || com.tencent.mm.storage.d3.h4(i8Var.V0())) ? 2 : 1;
            int i19 = i8Var.J0() != 1 ? 0 : 1;
            messageSecurityInterceptStruct.f56298f = i8Var.P0();
            messageSecurityInterceptStruct.f56296d = i18;
            messageSecurityInterceptStruct.f56297e = i19;
            messageSecurityInterceptStruct.f56301i = iJ;
            messageSecurityInterceptStruct.f56299g = i16;
            messageSecurityInterceptStruct.f56300h = i17;
            messageSecurityInterceptStruct.k();
        }
    }

    public static String b(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var.getType() == 1107296305) {
            try {
                rn0.q qVarU = rn0.q.u(i8Var.X1());
                if (qVarU != null) {
                    return ((tn0.d) qVarU.x(tn0.d.class)).f365973b;
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingItemText", e16, null, new Object[0]);
            }
        }
        return i8Var.j();
    }

    public static Bundle c(com.tencent.mm.storage.i8 i8Var, nx4.c cVar, String str) {
        tn0.c cVar2;
        Bundle bundle = new Bundle();
        bundle.putLong("msgSvrId", i8Var.P0());
        String strB = pz4.x0.b(i8Var);
        if (!com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
            bundle.putBoolean("useChatTool", true);
            bundle.putString("weAppSourceUserName", strB);
        }
        rn0.q qVarU = rn0.q.u(i8Var.X1());
        if (qVarU != null && (cVar2 = (tn0.c) qVarU.x(tn0.c.class)) != null && cVar2.f365972b == 3) {
            bundle.putBoolean("shareMiddlePage", true);
        }
        return bundle;
    }

    public static void d(com.tencent.mm.storage.i8 i8Var, com.tencent.mm.storage.d3 d3Var, cq cqVar, nx4.c cVar) {
        if ((i8Var.u2() || i8Var.B2() || d3Var != null) && d3Var.F1 == i8Var.getMsgId()) {
            if (nt0.kc.c() - i8Var.getCreateTime() < rm.e.f346921e.longValue() && nt0.b2.W(cVar.v())) {
                f(cqVar.f190765s, 0);
                boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(i8Var.a2());
                cqVar.f190765s.setTag(i8Var);
                cqVar.f190765s.setOnClickListener(new hp(cqVar, cVar));
                h(zK0, cqVar, cVar);
                return;
            }
        }
        f(cqVar.f190765s, 8);
    }

    public static void e(nx4.c cVar, cq cqVar, com.tencent.mm.storage.i8 i8Var, q0 q0Var, r55.r rVar) {
        Activity activityG = cVar.g();
        r55.t tVar = cqVar.f190760n;
        if (tVar != null) {
            tVar.b();
        }
        cqVar.f190751e.getContentView().setTag(R.id.nwp, Boolean.TRUE);
        o55.r rVar2 = new o55.r(activityG, cqVar.f190751e.getContentView());
        cqVar.f190759m = rVar2;
        rVar2.L = new bp(cVar, cqVar);
        boolean zIsTeenMode = ((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).isTeenMode();
        o55.r rVar3 = cqVar.f190759m;
        rVar3.C = true;
        rVar3.Q = false;
        rVar3.f316751y = new cp(cqVar, cVar, i8Var, activityG, zIsTeenMode);
        rVar3.f316750x = new dp(cqVar, cVar, i8Var, activityG);
        r55.m mVar = new r55.m(cqVar.f190751e.getContentView(), cqVar.f190759m, rVar, null, new com.tencent.mm.pluginsdk.ui.span.w(cqVar.f190751e.getContentView(), new com.tencent.mm.pluginsdk.ui.span.w0(activityG)));
        mVar.f342633g = R.color.a3y;
        mVar.f342634h = 18;
        mVar.f342632f = R.color.j6;
        r55.t tVar2 = new r55.t(mVar);
        cqVar.f190760n = tVar2;
        tVar2.f342662d = new ep(cqVar);
        q0Var.f192131m = new fp(cqVar);
        tVar2.R = new yp(tVar2);
    }

    public static void f(View view, int i16) {
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_group_todo_disable, 0) == 1) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase", "setTodoContainerVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase", "setTodoContainerVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(Integer.valueOf(i16));
        Collections.reverse(arrayList2);
        ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase", "setTodoContainerVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemTextBase", "setTodoContainerVisibility", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public static void g(Context context) {
        if (!eo.e0.g() || Build.VERSION.SDK_INT <= 32) {
            co.a.makeText(context, R.string.st, 0).show();
        }
    }

    public static void h(boolean z16, cq cqVar, nx4.c cVar) {
        if (cqVar == null) {
            return;
        }
        if (z16) {
            cqVar.f190765s.setBackgroundResource(R.drawable.mr);
            cqVar.f190766t.setTextColor(cVar.g().getResources().getColor(R.color.BW_100_Alpha_0_8));
            cqVar.f190766t.setText(R.string.ft_);
        } else {
            cqVar.f190765s.setBackgroundResource(R.drawable.ms);
            cqVar.f190766t.setTextColor(cVar.g().getResources().getColor(R.color.m));
            cqVar.f190766t.setText(R.string.ftb);
        }
    }

    public static String i(Context context, String str, com.tencent.mm.storage.i8 i8Var) {
        String str2;
        String str3;
        if (i8Var.G.contains("notify@all")) {
            str2 = "";
        } else {
            str2 = context.getString(R.string.i5p) + "\n";
        }
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(i8Var.Q0(), "msg", null);
        if (mapC == null || com.tencent.mm.sdk.platformtools.x8.O((String) mapC.get(".msg.appmsg.xmlpuretext"), 1) != 0) {
            str3 = "";
        } else {
            str3 = "\n\n<a href='weixin://chatroomnotify/detail/" + i8Var.getMsgId() + "'>" + context.getString(R.string.vt) + "</a>";
        }
        return "" + ((Object) str2) + str + str3;
    }
}
