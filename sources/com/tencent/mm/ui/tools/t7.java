package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class t7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareImageRedirectUI f197422d;

    public t7(ShareImageRedirectUI shareImageRedirectUI) {
        this.f197422d = shareImageRedirectUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f197422d.finish();
    }
}
