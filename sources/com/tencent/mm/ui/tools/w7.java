package com.tencent.mm.ui.tools;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes3.dex */
public class w7 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ShareImgUI f197489d;

    public w7(ShareImgUI shareImgUI) {
        this.f197489d = shareImgUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        ShareImgUI shareImgUI = this.f197489d;
        AppCompatActivity context = shareImgUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        shareImgUI.finish();
    }
}
