package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class k9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShowImageUI f197225d;

    public k9(ShowImageUI showImageUI) {
        this.f197225d = showImageUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        ShowImageUI showImageUI = this.f197225d;
        pp4.u.g(showImageUI);
        showImageUI.finish();
    }
}
