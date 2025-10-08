package com.tencent.mm.plugin.record.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Dialog f146229d;

    /* renamed from: e */
    public final /* synthetic */ FavRecordDetailUI f146230e;

    public n(FavRecordDetailUI favRecordDetailUI, Dialog dialog) {
        this.f146230e = favRecordDetailUI;
        this.f146229d = dialog;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f146229d.dismiss();
        FavRecordDetailUI favRecordDetailUI = this.f146230e;
        com.tencent.mm.ui.widget.snackbar.j.b(favRecordDetailUI.getString(R.string.f_p), null, favRecordDetailUI, null, null);
    }
}
