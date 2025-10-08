package com.tencent.mm.pluginsdk.ui.tools;

import android.view.View;

/* loaded from: classes3.dex */
public class p7 implements View.OnLayoutChangeListener {

    /* renamed from: d */
    public final /* synthetic */ View f181386d;

    public p7(View view) {
        this.f181386d = view;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        int i36 = i19 - i17;
        int i37 = i29 - i27;
        if (i36 <= 0 || i37 == i36) {
            return;
        }
        view.post(new o7(this, view));
    }
}
