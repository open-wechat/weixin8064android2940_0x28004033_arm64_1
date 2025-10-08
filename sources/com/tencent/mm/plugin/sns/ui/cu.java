package com.tencent.mm.plugin.sns.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class cu implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SnsUploadBrowseUI f158331d;

    public cu(SnsUploadBrowseUI snsUploadBrowseUI) {
        this.f158331d = snsUploadBrowseUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI$2");
        tw4.e1.n(this.f158331d, R.string.jaf, R.string.f46545yv, new au(this), new bu(this));
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.SnsUploadBrowseUI$2");
        return true;
    }
}
