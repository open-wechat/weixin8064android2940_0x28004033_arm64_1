package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class s7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareImageRedirectUI f197406d;

    public s7(ShareImageRedirectUI shareImageRedirectUI) {
        this.f197406d = shareImageRedirectUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        ShareImageRedirectUI shareImageRedirectUI = this.f197406d;
        pp4.u.g(shareImageRedirectUI);
        shareImageRedirectUI.finish();
    }
}
