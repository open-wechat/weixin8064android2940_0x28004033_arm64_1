package com.tencent.mm.plugin.component.editor;

import android.app.ProgressDialog;

/* loaded from: classes13.dex */
public class p0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91200d;

    public p0(EditorUI editorUI) {
        this.f91200d = editorUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        EditorUI editorUI = this.f91200d;
        ProgressDialog progressDialog = editorUI.f91094z;
        if (progressDialog != null) {
            progressDialog.dismiss();
            editorUI.f91094z = null;
        }
    }
}
