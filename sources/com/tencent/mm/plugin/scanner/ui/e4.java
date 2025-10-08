package com.tencent.mm.plugin.scanner.ui;

import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class e4 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TranslationResultUI f150204a;

    public e4(TranslationResultUI translationResultUI) {
        this.f150204a = translationResultUI;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        TranslationResultUI translationResultUI = this.f150204a;
        co.a.makeText(translationResultUI, translationResultUI.getString(R.string.f48145g00, str2), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        TranslationResultUI translationResultUI = this.f150204a;
        co.a.makeText(translationResultUI, translationResultUI.getString(R.string.i87), 1).show();
    }
}
