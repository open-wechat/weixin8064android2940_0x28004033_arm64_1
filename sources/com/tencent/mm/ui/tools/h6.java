package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class h6 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ NewTaskUI f197151d;

    public h6(NewTaskUI newTaskUI) {
        this.f197151d = newTaskUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        if (NewTaskUI.f196890m != null) {
            NewTaskUI.f196890m = null;
            this.f197151d.finish();
        }
    }
}
