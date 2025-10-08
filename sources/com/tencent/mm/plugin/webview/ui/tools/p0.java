package com.tencent.mm.plugin.webview.ui.tools;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes6.dex */
public final class p0 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OpenSdkFaceDetectInfoLayout f176576d;

    public p0(OpenSdkFaceDetectInfoLayout openSdkFaceDetectInfoLayout) {
        this.f176576d = openSdkFaceDetectInfoLayout;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public final boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (i16 != 5 && i16 != 6) {
            return false;
        }
        OpenSdkFaceDetectInfoLayout.a(this.f176576d);
        return true;
    }
}
