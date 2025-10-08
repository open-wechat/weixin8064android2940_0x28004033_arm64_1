package com.tencent.mm.ui;

import android.app.Activity;
import android.content.DialogInterface;
import android.view.KeyEvent;

/* loaded from: classes9.dex */
public class za implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f199314d;

    public za(Activity activity) {
        this.f199314d = activity;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f199314d.onKeyDown(4, new KeyEvent(0, 4));
    }
}
