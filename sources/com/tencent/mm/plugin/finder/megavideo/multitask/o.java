package com.tencent.mm.plugin.finder.megavideo.multitask;

import android.app.Activity;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.CustomViewPager;

/* loaded from: classes6.dex */
public final class o extends s83.i {

    /* renamed from: q */
    public final View f113951q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(Activity activity, CustomViewPager customViewPager, View mContentView) {
        super(activity, customViewPager);
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(mContentView, "mContentView");
        this.f113951q = mContentView;
    }

    @Override // s83.i, s83.c
    public boolean g() {
        return false;
    }

    @Override // s83.i, s83.c
    public View getContentView() {
        return this.f353835d instanceof MMActivity ? super.getContentView() : this.f113951q;
    }

    @Override // s83.i, s83.c
    public View getMaskView() {
        return this.f353835d instanceof MMActivity ? super.getMaskView() : getContentView();
    }
}
