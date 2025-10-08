package com.tencent.mm.plugin.card.ui;

import android.content.Intent;
import android.text.TextUtils;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import tw4.t4;

/* loaded from: classes13.dex */
public class l0 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ m0 f89684d;

    public l0(m0 m0Var) {
        this.f89684d = m0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws ClassNotFoundException {
        m0 m0Var = this.f89684d;
        String str = (String) m0Var.f89696d.Q.get(Integer.valueOf(menuItem.getItemId()));
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (str.equals("menu_func_share_friend")) {
            b0 b0Var = m0Var.f89696d;
            MMActivity mMActivity = b0Var.f89558e;
            um1.d.a(mMActivity, 1, b0Var);
            mMActivity.mmSetOnActivityResultCallback(b0Var);
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            b0 b0Var2 = m0Var.f89696d;
            g0Var.c(11324, "BrandContactView", Integer.valueOf(m0Var.f89696d.E.x0().f397566i), m0Var.f89696d.E.f(), m0Var.f89696d.E.g(), 0, Integer.valueOf(m0Var.f89696d.U.f89726b), b0Var2.U.f89728d, Integer.valueOf(b0Var2.E.m() ? 1 : 0), "");
            g0Var.c(11582, "OperShareFriend", 1, Integer.valueOf(m0Var.f89696d.E.x0().f397566i), m0Var.f89696d.E.f(), m0Var.f89696d.E.g(), m0Var.f89696d.I);
            return;
        }
        if (str.equals("menu_func_gift")) {
            b0.c(m0Var.f89696d);
            return;
        }
        if (str.equals("menu_func_delete")) {
            String string = m0Var.f89696d.E.o() ? m0Var.f89696d.f89558e.getString(R.string.as5) : "";
            b0 b0Var3 = m0Var.f89696d;
            um1.r.b(b0Var3.f89558e, b0Var3.U.f89727c, string, new j0(this));
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "OperDelete", 1, Integer.valueOf(m0Var.f89696d.E.x0().f397566i), m0Var.f89696d.E.f(), m0Var.f89696d.E.g(), "");
            return;
        }
        if (str.equals("menu_func_service")) {
            if (!TextUtils.isEmpty(m0Var.f89696d.E.x0().f397564g)) {
                b0 b0Var4 = m0Var.f89696d;
                um1.d.l(b0Var4.f89558e, b0Var4.E.x0().f397564g);
                gm1.t0.Pa().a(m0Var.f89696d.E.g(), m0Var.f89696d.E.f(), 1);
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "OperService", 1, Integer.valueOf(m0Var.f89696d.E.x0().f397566i), m0Var.f89696d.E.f(), m0Var.f89696d.E.g(), m0Var.f89696d.U.f89728d);
            return;
        }
        if (str.equals("menu_func_report")) {
            if (!TextUtils.isEmpty(m0Var.f89696d.E.q0().f416327t)) {
                b0 b0Var5 = m0Var.f89696d;
                um1.d.k(b0Var5.f89558e, b0Var5.E.q0().f416327t, m0Var.f89696d.g(R.string.aup));
            }
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "OperReport", 1, Integer.valueOf(m0Var.f89696d.E.x0().f397566i), m0Var.f89696d.E.f(), m0Var.f89696d.E.g(), "");
            return;
        }
        if (!str.equals("menu_func_share_timeline")) {
            if (str.equals("menu_func_delete_share_card")) {
                b0 b0Var6 = m0Var.f89696d;
                um1.r.b(b0Var6.f89558e, b0Var6.U.f89727c, "", new k0(this));
                return;
            }
            o0 o0Var = (o0) m0Var.f89696d.R.get(str);
            if (!x8.K0(o0Var.f89717b)) {
                um1.d.f(o0Var.f89717b, o0Var.f89718c, 0);
                return;
            }
            String str2 = o0Var.f89716a;
            if (x8.K0(str2)) {
                return;
            }
            um1.d.j(m0Var.f89696d.f89558e, str2, 0);
            return;
        }
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        gm1.q qVar = new gm1.q(m0Var.f89696d.E.x0().f397562e);
        ((r20.e) fVar).getClass();
        yy0.w0.d(qVar);
        b0 b0Var7 = m0Var.f89696d;
        MMActivity mMActivity2 = b0Var7.f89558e;
        cm1.j jVar = b0Var7.E;
        p0 p0Var = b0Var7.U;
        String str3 = p0Var.f89727c;
        String str4 = p0Var.f89730f;
        Intent intent = new Intent();
        intent.putExtra("Ksnsupload_link", jVar.x0().A);
        intent.putExtra("KContentObjDesc", jVar.x0().f397568m);
        intent.putExtra("Ksnsupload_title", jVar.x0().f397569n);
        if (TextUtils.isEmpty(str4)) {
            intent.putExtra("KUploadProduct_UserData", str3 + "#");
        } else {
            intent.putExtra("KUploadProduct_UserData", str3 + "#" + str4);
        }
        intent.putExtra("Ksnsupload_imgurl", jVar.x0().f397562e);
        if (!TextUtils.isEmpty(jVar.x0().f397562e)) {
            intent.putExtra("KsnsUpload_imgPath", new gm1.q(jVar.x0().f397562e).l());
        }
        intent.getStringExtra("KsnsUpload_imgPath");
        intent.putExtra("src_username", nt0.w1.s());
        intent.putExtra("src_displayname", nt0.w1.m());
        intent.putExtra("Ksnsupload_appid", jVar.x0().f397563f);
        intent.putExtra("Ksnsupload_appname", jVar.x0().f397564g);
        intent.putExtra("Ksnsupload_type", 7);
        String strA = nt0.k2.a("card_package");
        nt0.k2.d().c(strA, true).i("prePublishId", "card_package");
        intent.putExtra("reportSessionId", strA);
        oq4.l.k(mMActivity2, "sns", ".ui.SnsUploadUI", intent, false);
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(11582, "OperShareTimeLine", 1, Integer.valueOf(m0Var.f89696d.E.x0().f397566i), m0Var.f89696d.E.f(), m0Var.f89696d.E.g(), m0Var.f89696d.U.f89728d);
    }
}
