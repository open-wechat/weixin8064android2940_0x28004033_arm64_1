package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class r8 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ SightUploadUI f160447d;

    public r8(SightUploadUI sightUploadUI) {
        this.f160447d = sightUploadUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$4");
        SightUploadUI sightUploadUI = this.f160447d;
        tw4.e1.g(sightUploadUI.getContext(), null, new String[]{sightUploadUI.getString(R.string.j5_)}, null, new q8(this));
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SightUploadUI$4");
        return false;
    }
}
