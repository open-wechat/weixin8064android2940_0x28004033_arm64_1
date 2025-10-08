package com.tencent.mm.ui.chatting.viewitems;

import android.os.Looper;
import android.view.View;
import com.tencent.mm.autogen.events.WalletQueryHbStatusEvent;
import dl.w10;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public abstract class l4 {
    public static com.tencent.mm.storage.d8 a(com.tencent.mm.storage.i8 i8Var) {
        if (i8Var == null) {
            return null;
        }
        String strX1 = i8Var.X1();
        rn0.q qVarU = strX1 != null ? rn0.q.u(strX1) : null;
        if (qVarU == null) {
            return null;
        }
        boolean zEquals = "1001".equals(qVarU.f347461o1);
        WalletQueryHbStatusEvent walletQueryHbStatusEvent = new WalletQueryHbStatusEvent();
        if (com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347465p1) || zEquals) {
            return null;
        }
        walletQueryHbStatusEvent.f52310g.f214315a = qVarU.f347465p1;
        walletQueryHbStatusEvent.e();
        return new k4(walletQueryHbStatusEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x02ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void b(com.tencent.mm.ui.chatting.viewitems.f4 r35, rn0.c r36, boolean r37, int r38, java.lang.String r39, com.tencent.mm.storage.i8 r40, nx4.c r41) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.l4.b(com.tencent.mm.ui.chatting.viewitems.f4, rn0.c, boolean, int, java.lang.String, com.tencent.mm.storage.i8, nx4.c):void");
    }

    public static void c(f4 f4Var, rn0.c cVar, com.tencent.mm.storage.i8 i8Var, String str, rn0.q qVar, WalletQueryHbStatusEvent walletQueryHbStatusEvent) {
        String str2 = qVar.f347473r1;
        int i16 = i8Var.J0() == 1 ? 1 : 2;
        rn0.j jVar = cVar.H;
        String str3 = jVar != null ? jVar.f347320k : "";
        w10 w10Var = walletQueryHbStatusEvent.f52311h;
        int i17 = w10Var.f214438b;
        int i18 = ((i17 == 4 || (i17 == 3 && w10Var.f214439c == 2)) ? 0 : 1) ^ 1;
        int i19 = (i17 != 5 ? 1 : 0) ^ 1;
        ((pb0.s3) ((qb0.g0) bv4.n0.c(qb0.g0.class))).getClass();
        String str4 = str3;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LuckyMoneyMsgActionReport", "doReportBubbleRender\uff1aorder_id %s, send_recv: %s  hb_scene:%s cover_id:%s has_open :%s is_valid\uff1a%s", str2, Integer.valueOf(i16), str, str4, Integer.valueOf(i18), Integer.valueOf(i19));
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(28839, str2, Integer.valueOf(i16), str, str4, Integer.valueOf(i18), Integer.valueOf(i19), 1, Long.valueOf(System.currentTimeMillis()));
    }

    public static com.tencent.mm.sdk.platformtools.q3 d() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return com.tencent.mm.sdk.platformtools.f4.f182064b.f182065a;
        }
        return null;
    }

    public static boolean e() {
        float fQ = is4.a.q(com.tencent.mm.sdk.platformtools.a3.f181960a);
        return com.tencent.mm.ui.oj.M(fQ, is4.a.u(com.tencent.mm.sdk.platformtools.a3.f181960a)) || com.tencent.mm.ui.oj.M(fQ, is4.a.v(com.tencent.mm.sdk.platformtools.a3.f181960a));
    }

    public static void f(f4 f4Var, rn0.c cVar) {
        f4Var.f191003x.n();
        f4Var.f191003x.i(f4Var.D);
        f4Var.D = null;
        View view = f4Var.f191004y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C", "resetPagAll", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$AppMsgC2CHolder;Lcom/tencent/mm/message/AppContentC2cMsgPiece;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C", "resetPagAll", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$AppMsgC2CHolder;Lcom/tencent/mm/message/AppContentC2cMsgPiece;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f4Var.f191005z.setImageBitmap(null);
        f4Var.f191005z.setVisibility(8);
        f4Var.F = true;
        f4Var.C = cVar.f347227m;
        f4Var.A = cVar.f347237w;
        f4Var.B = cVar.f347239y;
        f4Var.f190980J.n();
        f4Var.f190980J.i(f4Var.K);
        f4Var.K = null;
        f4Var.H.setVisibility(8);
        f4Var.L = true;
        f4Var.C = cVar.f347227m;
        f4Var.G = cVar.E;
    }

    public static void g(f4 f4Var) {
        f4Var.f191003x.n();
        View view = f4Var.f191004y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C", "resetPagStatus", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$AppMsgC2CHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C", "resetPagStatus", "(Lcom/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgC2C$AppMsgC2CHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        f4Var.f191005z.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x009e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void h(com.tencent.mm.ui.chatting.viewitems.f4 r8, int r9, boolean r10) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.viewitems.l4.h(com.tencent.mm.ui.chatting.viewitems.f4, int, boolean):void");
    }
}
