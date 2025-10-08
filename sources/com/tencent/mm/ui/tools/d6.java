package com.tencent.mm.ui.tools;

import android.view.MenuItem;
import java.util.List;

/* loaded from: classes13.dex */
public class d6 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiStageCitySelectUI f197082d;

    public d6(MultiStageCitySelectUI multiStageCitySelectUI) {
        this.f197082d = multiStageCitySelectUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        List list = MultiStageCitySelectUI.G;
        MultiStageCitySelectUI multiStageCitySelectUI = this.f197082d;
        int i16 = multiStageCitySelectUI.f196879p;
        if (i16 == 0) {
            multiStageCitySelectUI.f196872f = null;
        } else if (i16 == 1) {
            multiStageCitySelectUI.f196873g = null;
        } else if (i16 == 2) {
            multiStageCitySelectUI.f196874h = null;
        }
        multiStageCitySelectUI.finish();
        return true;
    }
}
