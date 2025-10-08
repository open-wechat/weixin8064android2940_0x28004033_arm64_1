package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public final class n4 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public static final n4 f88788d = new n4();

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        try {
            dialogInterface.dismiss();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.BizTimeLineSettingUI", "showProgressDlg onCancel exp: %s ", e16.getLocalizedMessage());
        }
    }
}
