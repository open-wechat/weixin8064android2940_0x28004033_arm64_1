package com.tencent.mm.wallet_core.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f200851d;

    /* renamed from: e */
    public final /* synthetic */ MMScrollView f200852e;

    public n(MMScrollView mMScrollView, View view) {
        this.f200852e = mMScrollView;
        this.f200851d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        int top = this.f200851d.getTop();
        MMScrollView mMScrollView = this.f200852e;
        mMScrollView.scrollTo(0, top - is4.a.b(mMScrollView.getContext(), 10));
    }
}
