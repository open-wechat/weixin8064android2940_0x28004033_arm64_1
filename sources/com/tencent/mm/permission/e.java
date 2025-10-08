package com.tencent.mm.permission;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class e implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionWarningDialog f68195d;

    public e(PermissionWarningDialog permissionWarningDialog) {
        this.f68195d = permissionWarningDialog;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f68195d.finish();
    }
}
