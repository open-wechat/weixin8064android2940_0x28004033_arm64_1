package com.tencent.mm.plugin.aa.ui;

import android.content.res.Resources;
import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes7.dex */
public class j2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ LaunchAAByPersonAmountSelectUI f68497d;

    public j2(LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI) {
        this.f68497d = launchAAByPersonAmountSelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) throws Resources.NotFoundException {
        Map map;
        LaunchAAByPersonAmountSelectUI launchAAByPersonAmountSelectUI = this.f68497d;
        if (launchAAByPersonAmountSelectUI.f68312w <= 0 || (map = launchAAByPersonAmountSelectUI.f68307r) == null || ((HashMap) map).size() <= launchAAByPersonAmountSelectUI.f68312w) {
            LaunchAAByPersonAmountSelectUI.X6(launchAAByPersonAmountSelectUI);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13721, 3, 4);
            return true;
        }
        tw4.e1.r(launchAAByPersonAmountSelectUI.getContext(), launchAAByPersonAmountSelectUI.getString(R.string.g_s, Integer.valueOf(launchAAByPersonAmountSelectUI.f68312w)), "");
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13722, 8);
        return true;
    }
}
