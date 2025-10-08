package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;

/* loaded from: classes11.dex */
public class t2 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u2 f150309a;

    public t2(u2 u2Var) {
        this.f150309a = u2Var;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        ScanTranslationCaptureUI scanTranslationCaptureUI = this.f150309a.f150313d;
        com.tencent.mm.ui.widget.snackbar.j.b(scanTranslationCaptureUI.getString(R.string.iaz), null, scanTranslationCaptureUI, null, null);
    }

    @Override // n70.a0
    public void b(String str, String str2) {
    }
}
