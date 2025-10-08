package com.tencent.mm.permission;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class c implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionWarningDialog f68193d;

    public c(PermissionWarningDialog permissionWarningDialog) {
        this.f68193d = permissionWarningDialog;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f68193d.finish();
    }
}
