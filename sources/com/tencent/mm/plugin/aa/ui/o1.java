package com.tencent.mm.plugin.aa.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class o1 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AASelectContactUI f68544d;

    public o1(AASelectContactUI aASelectContactUI) {
        this.f68544d = aASelectContactUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        AASelectContactUI aASelectContactUI = this.f68544d;
        if (aASelectContactUI.f68290J.size() > aASelectContactUI.K) {
            tw4.e1.r(aASelectContactUI.getContext(), aASelectContactUI.getString(R.string.g_s, Long.valueOf(aASelectContactUI.K)), "");
            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
            g0Var.c(13721, 2, 8);
            g0Var.c(13722, 3);
            return true;
        }
        if (aASelectContactUI.f68290J.size() < 1) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 9);
            return true;
        }
        LinkedList linkedList = new LinkedList();
        if (aASelectContactUI.r7()) {
            linkedList.addAll(AASelectContactUI.n7(aASelectContactUI));
        } else {
            linkedList.addAll(aASelectContactUI.f68290J);
        }
        aASelectContactUI.setResult(-1, aASelectContactUI.getIntent().putExtra("Select_Contact", x8.c1(linkedList, ",")));
        aASelectContactUI.finish();
        aASelectContactUI.hideVKB();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 2, 8);
        return true;
    }
}
