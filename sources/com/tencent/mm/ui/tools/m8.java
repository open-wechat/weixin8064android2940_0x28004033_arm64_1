package com.tencent.mm.ui.tools;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public final class m8 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ShareToStatusUI f197263d;

    public m8(ShareToStatusUI shareToStatusUI) {
        this.f197263d = shareToStatusUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        ShareToStatusUI shareToStatusUI = this.f197263d;
        AppCompatActivity context = shareToStatusUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        shareToStatusUI.finish();
    }
}
