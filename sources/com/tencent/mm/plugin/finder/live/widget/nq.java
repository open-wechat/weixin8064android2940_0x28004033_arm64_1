package com.tencent.mm.plugin.finder.live.widget;

import android.widget.TextView;

/* loaded from: classes3.dex */
public final class nq implements a45.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f112623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f112624e;

    public nq(TextView textView, int i16) {
        this.f112623d = textView;
        this.f112624e = i16;
    }

    @Override // a45.e
    public void K5(String str) {
    }

    @Override // a45.e
    public void f1(String str) {
        int iF = com.tencent.mm.ui.tools.q3.f(str) / 2;
        if (iF < 0) {
            iF = 0;
        }
        this.f112623d.setText(String.valueOf((this.f112624e / 2) - iF));
    }

    @Override // a45.e
    public void z0(String str) {
        this.f112623d.setText("0");
    }
}
