package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class p8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareToTimeLineUI f197340d;

    public p8(ShareToTimeLineUI shareToTimeLineUI) {
        this.f197340d = shareToTimeLineUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f197340d.finish();
    }
}
