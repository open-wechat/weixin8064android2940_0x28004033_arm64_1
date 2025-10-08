package com.tencent.mm.plugin.fts.ui;

import android.app.Dialog;

/* loaded from: classes9.dex */
public class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FTSAddFriendUI f129845d;

    public s(FTSAddFriendUI fTSAddFriendUI) {
        this.f129845d = fTSAddFriendUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        FTSAddFriendUI fTSAddFriendUI = this.f129845d;
        Dialog dialog = fTSAddFriendUI.V;
        if (dialog != null) {
            dialog.dismiss();
            fTSAddFriendUI.V = null;
        }
    }
}
