package com.tencent.mm.ui.chatting.component;

import android.view.View;

/* loaded from: classes7.dex */
public final class k implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f187626d;

    public k(o oVar) {
        this.f187626d = oVar;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public final void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        o oVar = this.f187626d;
        if (!oVar.i0() || oVar.f187866i) {
            return;
        }
        oVar.f186947d.J(true);
    }
}
