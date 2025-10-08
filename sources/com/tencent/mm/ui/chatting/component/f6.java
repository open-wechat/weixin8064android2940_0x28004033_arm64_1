package com.tencent.mm.ui.chatting.component;

import android.view.View;
import java.util.Objects;

/* loaded from: classes7.dex */
public final class f6 implements View.OnLayoutChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i6 f187372d;

    public f6(i6 i6Var) {
        this.f187372d = i6Var;
    }

    @Override // android.view.View.OnLayoutChangeListener
    public void onLayoutChange(View view, int i16, int i17, int i18, int i19, int i26, int i27, int i28, int i29) {
        Objects.toString(view);
        if (view != null) {
            view.removeOnLayoutChangeListener(this);
        }
        ((oh5.n) this.f187372d.f187533b).getValue();
    }
}
