package com.tencent.mm.plugin.luckymoney.ui;

import android.view.Window;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes6.dex */
public abstract class io {

    /* renamed from: a, reason: collision with root package name */
    public MMActivity f138417a;

    public io(MMActivity mMActivity) {
        this.f138417a = mMActivity;
        Window window = mMActivity.getWindow();
        window.addFlags(Integer.MIN_VALUE);
        window.getStatusBarColor();
    }
}
