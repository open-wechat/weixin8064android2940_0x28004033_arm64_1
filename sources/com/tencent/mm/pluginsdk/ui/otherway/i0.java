package com.tencent.mm.pluginsdk.ui.otherway;

import android.widget.LinearLayout;
import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;

/* loaded from: classes6.dex */
public final class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f180535d;

    public i0(LinearLayout linearLayout) {
        this.f180535d = linearLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ExpandTouchDelegate.Companion.expand$default(ExpandTouchDelegate.INSTANCE, this.f180535d, 100, 50, 50, 100, false, 32, null);
    }
}
