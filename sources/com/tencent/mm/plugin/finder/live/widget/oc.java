package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class oc implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f112700d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f112701e;

    public oc(TextView textView, int i16) {
        this.f112700d = textView;
        this.f112701e = i16;
    }

    @Override // a45.e
    public void K5(String str) {
    }

    @Override // a45.e
    public void f1(String str) {
        int iB = com.tencent.mm.ui.tools.q3.b(this.f112701e, str) / 2;
        if (iB < 0) {
            iB = 0;
        }
        this.f112700d.setText(String.valueOf(iB));
    }

    @Override // a45.e
    public void z0(String str) {
        this.f112700d.setText("0");
    }
}
