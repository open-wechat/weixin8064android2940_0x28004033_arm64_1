package com.tencent.mm.plugin.address.ui;

import android.view.View;

/* loaded from: classes6.dex */
public class m0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f70207d;

    /* renamed from: e */
    public final /* synthetic */ MMScrollView f70208e;

    public m0(MMScrollView mMScrollView, View view) {
        this.f70208e = mMScrollView;
        this.f70207d = view;
    }

    @Override // java.lang.Runnable
    public void run() {
        int top = this.f70207d.getTop();
        MMScrollView mMScrollView = this.f70208e;
        mMScrollView.scrollTo(0, top - is4.a.b(mMScrollView.getContext(), 10));
    }
}
