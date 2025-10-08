package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class i6 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ NewTaskUI f197167d;

    public i6(NewTaskUI newTaskUI) {
        this.f197167d = newTaskUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f197167d.f196891f = null;
    }
}
