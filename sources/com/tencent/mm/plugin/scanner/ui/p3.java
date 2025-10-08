package com.tencent.mm.plugin.scanner.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class p3 implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ ScanTranslationResultUI f150272a;

    public p3(ScanTranslationResultUI scanTranslationResultUI) {
        this.f150272a = scanTranslationResultUI;
    }

    @Override // n70.a0
    public void a(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        ScanTranslationResultUI scanTranslationResultUI = this.f150272a;
        AppCompatActivity context = scanTranslationResultUI.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        com.tencent.mm.ui.widget.snackbar.j.b(scanTranslationResultUI.getResources().getString(R.string.iaz), null, context, null, null);
    }

    @Override // n70.a0
    public void b(String srcPath, String destPath) {
        kotlin.jvm.internal.o.g(srcPath, "srcPath");
        kotlin.jvm.internal.o.g(destPath, "destPath");
        ScanTranslationResultUI scanTranslationResultUI = this.f150272a;
        AppCompatActivity context = scanTranslationResultUI.getContext();
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        com.tencent.mm.ui.widget.snackbar.j.b(scanTranslationResultUI.getResources().getString(R.string.i87), null, context, null, null);
    }
}
