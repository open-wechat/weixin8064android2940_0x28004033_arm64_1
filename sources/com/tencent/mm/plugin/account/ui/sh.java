package com.tencent.mm.plugin.account.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import com.tencent.mm.R;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class sh implements vz0.i {

    /* renamed from: a */
    public final /* synthetic */ SimpleLoginUI f69823a;

    public sh(SimpleLoginUI simpleLoginUI) {
        this.f69823a = simpleLoginUI;
    }

    public void a(boolean z16) {
        LinkedList linkedList;
        LinkedList linkedList2;
        ds.p0 p0Var = (ds.p0) bv4.n0.c(ds.p0.class);
        rh rhVar = new rh(this);
        ((cs.o0) p0Var).getClass();
        com.tencent.mm.pluginsdk.model.app.n3 n3Var = new com.tencent.mm.pluginsdk.model.app.n3(this.f69823a, rhVar);
        SharedPreferences sharedPreferencesD = com.tencent.mm.sdk.platformtools.a3.d();
        if (sharedPreferencesD != null) {
            String string = sharedPreferencesD.getString("key_app_ids_registion_while_not_login", "");
            if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppUtil", "no saved appids while not login", null);
            } else {
                String[] strArrSplit = string.split("\\|");
                if (strArrSplit != null && strArrSplit.length > 0) {
                    linkedList = new LinkedList();
                    int i16 = 1;
                    for (String str : strArrSplit) {
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                            linkedList.add(str);
                            i16++;
                        }
                        if (i16 > 5) {
                            break;
                        }
                    }
                }
            }
            linkedList = null;
        } else {
            linkedList = null;
        }
        if (linkedList == null || linkedList.isEmpty()) {
            linkedList2 = null;
        } else {
            linkedList2 = new LinkedList();
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                com.tencent.mm.pluginsdk.model.app.m mVarI = com.tencent.mm.pluginsdk.model.app.w.i(str2, false, false);
                if (mVarI == null || mVarI.field_status == 0) {
                    linkedList2.add(str2);
                }
            }
        }
        ds.o0 o0Var = n3Var.f178748d;
        if (linkedList2 == null || linkedList2.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadAppInfoAfterLogin", "no saved appids, just callback", null);
            SharedPreferences sharedPreferencesD2 = com.tencent.mm.sdk.platformtools.a3.d();
            if (sharedPreferencesD2 != null) {
                sharedPreferencesD2.edit().putString("key_app_ids_registion_while_not_login", "").commit();
            }
            if (o0Var != null) {
                SimpleLoginUI simpleLoginUI = ((rh) o0Var).f69807a.f69823a;
                int i17 = SimpleLoginUI.f69351w;
                simpleLoginUI.N6(-1);
                return;
            }
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LoadAppInfoAfterLogin", "now do batch get appinfos, appid liSst size is :%d", Integer.valueOf(linkedList2.size()));
        com.tencent.mm.pluginsdk.model.app.f fVarFa = qd3.p.fa();
        fVarFa.getClass();
        com.tencent.mm.sdk.platformtools.x3.h(new com.tencent.mm.pluginsdk.model.app.g(fVarFa, 7, n3Var));
        qd3.p.ma().c(linkedList2);
        Context context = n3Var.f178749e;
        if (context != null && !((Activity) context).isFinishing()) {
            n3Var.f178750f = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.zq), true, true, new com.tencent.mm.pluginsdk.model.app.m3(n3Var));
            return;
        }
        if (o0Var != null) {
            SimpleLoginUI simpleLoginUI2 = ((rh) o0Var).f69807a.f69823a;
            int i18 = SimpleLoginUI.f69351w;
            simpleLoginUI2.N6(-1);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LoadAppInfoAfterLogin", "dz[loadAppInfo:catch the null window for progress bar", null);
    }
}
