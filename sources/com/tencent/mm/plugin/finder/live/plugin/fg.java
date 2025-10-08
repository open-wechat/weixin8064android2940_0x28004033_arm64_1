package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public final class fg implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f106629d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f106630e;

    public fg(View view, kotlin.jvm.internal.h0 h0Var) {
        this.f106629d = view;
        this.f106630e = h0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f106629d.setBackground((Drawable) this.f106630e.f292782d);
    }
}
