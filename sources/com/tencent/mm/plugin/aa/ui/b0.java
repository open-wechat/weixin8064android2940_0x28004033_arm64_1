package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class b0 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ c0 f68383d;

    public b0(c0 c0Var) {
        this.f68383d = c0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        c0 c0Var = this.f68383d;
        if (itemId == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListUI", "go to launch list: %d", Integer.valueOf(c0Var.f68396d.f68272t));
            AAQueryListUI aAQueryListUI = c0Var.f68396d;
            if (aAQueryListUI.f68272t == 1) {
                return;
            }
            aAQueryListUI.f68272t = 1;
            aAQueryListUI.setMMTitle(R.string.ar);
            w wVar = aAQueryListUI.f68265m;
            wVar.f68639f = aAQueryListUI.f68272t;
            ((ArrayList) wVar.f68637d).clear();
            aAQueryListUI.f68265m.notifyDataSetChanged();
            aAQueryListUI.W6(true, aAQueryListUI.f68272t);
            return;
        }
        if (itemId != 2) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AAQueryListUI", "go to pay query list: %d", Integer.valueOf(c0Var.f68396d.f68272t));
        AAQueryListUI aAQueryListUI2 = c0Var.f68396d;
        if (aAQueryListUI2.f68272t == 2) {
            return;
        }
        aAQueryListUI2.setMMTitle(R.string.au);
        w wVar2 = aAQueryListUI2.f68265m;
        wVar2.f68639f = aAQueryListUI2.f68272t;
        ((ArrayList) wVar2.f68637d).clear();
        aAQueryListUI2.f68265m.notifyDataSetChanged();
        aAQueryListUI2.f68272t = 2;
        aAQueryListUI2.W6(true, 2);
    }
}
