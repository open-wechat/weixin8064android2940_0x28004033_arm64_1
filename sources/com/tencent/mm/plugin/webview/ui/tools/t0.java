package com.tencent.mm.plugin.webview.ui.tools;

import android.text.Editable;
import android.text.TextWatcher;

/* loaded from: classes6.dex */
public final class t0 implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ OpenSdkFaceDetectInfoLayout f176714d;

    public t0(OpenSdkFaceDetectInfoLayout openSdkFaceDetectInfoLayout) {
        this.f176714d = openSdkFaceDetectInfoLayout;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        int i16 = OpenSdkFaceDetectInfoLayout.f173588n;
        this.f176714d.b();
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
