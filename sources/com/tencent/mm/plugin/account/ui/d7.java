package com.tencent.mm.plugin.account.ui;

import android.widget.ScrollView;

/* loaded from: classes3.dex */
public final class d7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f69473d;

    /* renamed from: e */
    public final /* synthetic */ MMBaseAccountActivity f69474e;

    public d7(int i16, MMBaseAccountActivity mMBaseAccountActivity) {
        this.f69473d = i16;
        this.f69474e = mMBaseAccountActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        MMBaseAccountActivity mMBaseAccountActivity = this.f69474e;
        ScrollView scrollView = mMBaseAccountActivity.f69133e;
        if (scrollView == null) {
            kotlin.jvm.internal.o.o("scrollView");
            throw null;
        }
        int scrollY = this.f69473d - scrollView.getScrollY();
        if (scrollY > 0) {
            ScrollView scrollView2 = mMBaseAccountActivity.f69133e;
            if (scrollView2 != null) {
                scrollView2.smoothScrollBy(0, scrollY);
            } else {
                kotlin.jvm.internal.o.o("scrollView");
                throw null;
            }
        }
    }
}
