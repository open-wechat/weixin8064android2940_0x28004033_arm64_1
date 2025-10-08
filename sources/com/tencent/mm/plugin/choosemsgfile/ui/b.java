package com.tencent.mm.plugin.choosemsgfile.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class b implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileListUI f90232d;

    public b(ChooseMsgFileListUI chooseMsgFileListUI) {
        this.f90232d = chooseMsgFileListUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        intent.putExtra("ERRMSG", "cancel");
        ChooseMsgFileListUI chooseMsgFileListUI = this.f90232d;
        chooseMsgFileListUI.setResult(1, intent);
        chooseMsgFileListUI.finish();
        chooseMsgFileListUI.overridePendingTransition(R.anim.f34704df, R.anim.f34702dd);
        return true;
    }
}
