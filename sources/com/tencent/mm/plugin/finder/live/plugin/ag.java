package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.PopupWindow;

/* loaded from: classes3.dex */
public final class ag implements PopupWindow.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f105974d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f105975e;

    public ag(View view, kotlin.jvm.internal.h0 h0Var) {
        this.f105974d = view;
        this.f105975e = h0Var;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.f105974d.setBackground((Drawable) this.f105975e.f292782d);
    }
}
