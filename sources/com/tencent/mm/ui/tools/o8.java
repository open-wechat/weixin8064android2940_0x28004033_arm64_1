package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class o8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareToStatusUI f197319d;

    public o8(ShareToStatusUI shareToStatusUI) {
        this.f197319d = shareToStatusUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        this.f197319d.finish();
    }
}
