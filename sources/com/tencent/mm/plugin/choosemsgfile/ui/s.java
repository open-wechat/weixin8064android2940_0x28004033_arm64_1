package com.tencent.mm.plugin.choosemsgfile.ui;

import android.content.Intent;
import android.view.MenuItem;

/* loaded from: classes7.dex */
public class s implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChooseMsgFileUI f90252d;

    public s(ChooseMsgFileUI chooseMsgFileUI) {
        this.f90252d = chooseMsgFileUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        intent.putExtra("ERRMSG", "cancel");
        ChooseMsgFileUI chooseMsgFileUI = this.f90252d;
        chooseMsgFileUI.setResult(1, intent);
        chooseMsgFileUI.finish();
        return true;
    }
}
