package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public final class n8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareToStatusUI f197301d;

    public n8(ShareToStatusUI shareToStatusUI) {
        this.f197301d = shareToStatusUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        this.f197301d.finish();
    }
}
