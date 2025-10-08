package com.tencent.mm.permission;

import android.media.AudioManager;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes9.dex */
public class f implements t1 {

    /* renamed from: a */
    public final /* synthetic */ PermissionWarningDialog f68196a;

    public f(PermissionWarningDialog permissionWarningDialog) {
        this.f68196a = permissionWarningDialog;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            m2.j("MicroMsg.PermissionWarningDialog", "set MicroPhone unmute.", null);
            ((AudioManager) a3.f181960a.getSystemService("audio")).setMicrophoneMute(false);
        }
        this.f68196a.finish();
    }
}
