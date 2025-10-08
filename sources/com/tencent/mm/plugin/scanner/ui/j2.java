package com.tencent.mm.plugin.scanner.ui;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public class j2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ScanTranslationCaptureUI f150234d;

    public j2(ScanTranslationCaptureUI scanTranslationCaptureUI) {
        this.f150234d = scanTranslationCaptureUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150234d;
        AppCompatActivity context = scanTranslationCaptureUI.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        scanTranslationCaptureUI.C = true;
        scanTranslationCaptureUI.finish();
    }
}
