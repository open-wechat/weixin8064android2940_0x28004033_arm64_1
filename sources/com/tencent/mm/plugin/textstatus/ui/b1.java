package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class b1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeImageView f163797d;

    public b1(WeImageView weImageView) {
        this.f163797d = weImageView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExpandTouchDelegate.Companion.expand$default(ExpandTouchDelegate.INSTANCE, this.f163797d, 50, 50, 50, 50, false, 32, null);
    }
}
