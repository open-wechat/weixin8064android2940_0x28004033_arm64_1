package com.tencent.mm.plugin.finder.ui;

import android.app.Dialog;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class w4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FinderCropAvatarUI f122208d;

    public w4(FinderCropAvatarUI finderCropAvatarUI) {
        this.f122208d = finderCropAvatarUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        oh5.f0 f0Var;
        Dialog dialog = this.f122208d.C;
        if (dialog != null) {
            dialog.show();
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            FinderCropAvatarUI finderCropAvatarUI = this.f122208d;
            finderCropAvatarUI.C = tw4.e1.P(finderCropAvatarUI, finderCropAvatarUI.getString(R.string.yv), finderCropAvatarUI.getString(R.string.zq), true, false, v4.f122176d);
        }
    }
}
