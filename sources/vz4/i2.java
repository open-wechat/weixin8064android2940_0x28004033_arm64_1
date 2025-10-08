package vz4;

import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageInfo;
import android.view.MenuItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.l5;

/* loaded from: classes7.dex */
public abstract class i2 {
    /* JADX WARN: Removed duplicated region for block: B:169:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a6  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x037b  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x03b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static ju0.n a(com.tencent.mm.storage.i8 r16, com.tencent.mm.ui.chatting.viewitems.a0 r17, nx4.c r18, vz4.h2 r19) {
        /*
            Method dump skipped, instructions count: 1116
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: vz4.i2.a(com.tencent.mm.storage.i8, com.tencent.mm.ui.chatting.viewitems.a0, nx4.c, vz4.h2):ju0.n");
    }

    public static void b(i8 i8Var, com.tencent.mm.ui.chatting.viewitems.a0 a0Var, nx4.c cVar) {
        rn0.q qVarV = rn0.q.v(2, i8Var.j());
        if (qVarV == null || x8.K0(qVarV.f347415d)) {
            return;
        }
        ds.i0 i0Var = (ds.i0) bv4.n0.c(ds.i0.class);
        String str = qVarV.f347415d;
        ((cs.c) i0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str, false, false);
        if (mVarI == null || !mVarI.k()) {
            return;
        }
        a0Var.getClass();
        if (vt2.a1.a() != null) {
            int i16 = cVar.B() ? 2 : 1;
            String strP = com.tencent.mm.ui.chatting.viewitems.a0.p(cVar, i8Var);
            Context contextG = cVar.g();
            String str2 = qVarV.f347415d;
            String str3 = mVarI.field_packageName;
            int i17 = qVarV.f347435i;
            String str4 = qVarV.W;
            ((com.tencent.mm.game.report.c) td0.a.a()).getClass();
            if (x8.K0(str2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GameReportImpl", "reportDelGameMsg fail, appId is null", null);
                return;
            }
            if (contextG == null) {
                contextG = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            PackageInfo packageInfoA = zc1.b.a(contextG, str3);
            com.tencent.mm.game.report.k.a(td0.b.a(10583, str2, Integer.valueOf(packageInfoA == null ? 0 : packageInfoA.versionCode), xd0.a.b(), strP, Integer.valueOf(i17), str4, Integer.valueOf(i16), 0, Integer.valueOf(xd0.a.a(contextG))));
        }
    }

    public static boolean c(nx4.c cVar, MenuItem menuItem, i8 i8Var) {
        if (menuItem.getItemId() != 131) {
            return false;
        }
        com.tencent.mm.modelimage.e0 e0VarN2 = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemImgMvvm", "long click go to photo eidt", null);
        Intent intent = menuItem.getIntent();
        if (intent == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemImgMvvm", "[LONGCLICK_MENU_PHOTO_EDIT] intent is null!", null);
        } else {
            int intExtra = intent.getIntExtra("img_gallery_width", 0);
            int intExtra2 = intent.getIntExtra("img_gallery_height", 0);
            int[] iArr = {intent.getIntExtra("img_gallery_left", 0), intent.getIntExtra("img_gallery_top", 0)};
            String strV0 = cVar.A() || ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) cVar.f315255c.a(hx4.g.class))).f187076s ? i8Var.V0() : null;
            if (i8Var.getMsgId() > 0) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                e0VarN2 = com.tencent.mm.modelimage.c2.ya().D2(i8Var.V0(), i8Var.getMsgId());
            }
            if ((e0VarN2 == null || e0VarN2.f66876a <= 0) && i8Var.P0() > 0) {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                e0VarN2 = com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), i8Var.P0());
            }
            String strBa = e0VarN2 == null ? "" : ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(i8Var, v55.t.f378974a.d(e0VarN2.l()), e0VarN2.f66880e, "", "");
            if (e0VarN2 == null || e0VarN2.f66892q == -1 || i8Var.S0() == 5) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChattingItemImgMvvm", "raw img not get successfully ,msgId:%s", Long.valueOf(i8Var.getMsgId()));
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemImgMvvm", "[LONGCLICK_MENU_PHOTO_EDIT] msgId:%s imgFullPath:%s", Long.valueOf(i8Var.getMsgId()), strBa);
                l5.v(cVar, i8Var, strBa, i8Var.getMsgId(), i8Var.P0(), i8Var.V0(), 0, false, 0L, strV0, iArr, intExtra, intExtra2, true);
            }
        }
        return true;
    }
}
