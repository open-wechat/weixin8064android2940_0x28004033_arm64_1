package com.tencent.mm.plugin.webview.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class w implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ OpenFileChooserUI f176812d;

    public w(OpenFileChooserUI openFileChooserUI) {
        this.f176812d = openFileChooserUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        OpenFileChooserUI openFileChooserUI = this.f176812d;
        openFileChooserUI.setResult(0);
        openFileChooserUI.finish();
    }
}
