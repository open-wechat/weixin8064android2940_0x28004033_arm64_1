package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.ui.lk;

/* loaded from: classes10.dex */
public class z implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ View f136299d;

    /* renamed from: e */
    public final /* synthetic */ Context f136300e;

    /* renamed from: f */
    public final /* synthetic */ PickPoi f136301f;

    public z(PickPoi pickPoi, View view, Context context) {
        this.f136301f = pickPoi;
        this.f136299d = view;
        this.f136300e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        View view = this.f136299d;
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.bottomMargin = ((int) ((this.f136301f.f136034f.getHeight() / 2.0d) + 0.5d)) + lk.a(this.f136300e, 20);
        view.setLayoutParams(layoutParams);
    }
}
