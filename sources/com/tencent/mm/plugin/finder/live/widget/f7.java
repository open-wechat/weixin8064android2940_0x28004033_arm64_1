package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;

/* loaded from: classes3.dex */
public final class f7 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h7 f111780d;

    public f7(h7 h7Var) {
        this.f111780d = h7Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        view.removeOnLayoutChangeListener(this);
        h7.Q(this.f111780d);
    }
}
