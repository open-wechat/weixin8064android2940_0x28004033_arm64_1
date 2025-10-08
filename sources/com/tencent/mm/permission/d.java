package com.tencent.mm.permission;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class d implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PermissionWarningDialog f68194d;

    public d(PermissionWarningDialog permissionWarningDialog) {
        this.f68194d = permissionWarningDialog;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f68194d.finish();
    }
}
