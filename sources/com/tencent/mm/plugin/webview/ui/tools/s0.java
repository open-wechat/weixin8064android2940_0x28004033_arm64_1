package com.tencent.mm.plugin.webview.ui.tools;

import android.widget.CompoundButton;

/* loaded from: classes6.dex */
public final class s0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OpenSdkFaceDetectInfoLayout f176682a;

    public s0(OpenSdkFaceDetectInfoLayout openSdkFaceDetectInfoLayout) {
        this.f176682a = openSdkFaceDetectInfoLayout;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z16) {
        kotlin.jvm.internal.o.g(compoundButton, "<anonymous parameter 0>");
        int i16 = OpenSdkFaceDetectInfoLayout.f173588n;
        this.f176682a.b();
    }
}
