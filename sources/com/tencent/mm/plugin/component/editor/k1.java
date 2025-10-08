package com.tencent.mm.plugin.component.editor;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class k1 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditorUI f91162d;

    public k1(EditorUI editorUI) {
        this.f91162d = editorUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        EditorUI editorUI = this.f91162d;
        ProgressDialog progressDialog = editorUI.f91094z;
        if (progressDialog != null) {
            progressDialog.dismiss();
            editorUI.f91094z = null;
        }
    }
}
