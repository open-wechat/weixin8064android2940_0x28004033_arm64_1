package com.tencent.mm.plugin.mall.ui;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;
import pb0.a3;
import tw4.g4;
import tw4.h4;

/* loaded from: classes10.dex */
public class u1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MallIndexUIv2 f139725d;

    public u1(MallIndexUIv2 mallIndexUIv2) {
        this.f139725d = mallIndexUIv2;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        ArrayList arrayList;
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(14872, 0, 0, "", "", 0);
        g0Var.c(16500, 3);
        boolean zF = ((a3) bv4.n0.c(a3.class)).Ma().p().f();
        MallIndexUIv2 mallIndexUIv2 = this.f139725d;
        if (!zF || (arrayList = mallIndexUIv2.N) == null || arrayList.size() <= 0) {
            boolean z16 = mallIndexUIv2.f139519z.f213463f;
            mallIndexUIv2.getClass();
            Intent intent = new Intent();
            intent.putExtra("key_default_show_currency", z16);
            oq4.l.n(mallIndexUIv2, "wallet", ".pwd.ui.WalletPasswordSettingUI", intent, 6);
        } else {
            mallIndexUIv2.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicorMsg.MallIndexUIv2", "openNewPayManageMenu", null);
            AppCompatActivity context = mallIndexUIv2.getContext();
            LayoutInflater.from(context);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, false);
            ArrayList arrayList2 = new ArrayList();
            new ArrayList();
            v1 v1Var = new v1(mallIndexUIv2);
            w1 w1Var = new w1(mallIndexUIv2);
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                h4 h4Var = (h4) ((MenuItem) it.next());
                h4Var.f367668x = null;
                h4Var.f367669y = null;
            }
            arrayList2.clear();
            g4 g4Var = new g4(context);
            v1Var.onCreateMMMenu(g4Var);
            if (g4Var.z()) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
            } else {
                i1Var.f198461i = v1Var;
                i1Var.f198469q = w1Var;
                i1Var.f198453d = null;
                i1Var.E = null;
                i1Var.u();
            }
        }
        return true;
    }
}
