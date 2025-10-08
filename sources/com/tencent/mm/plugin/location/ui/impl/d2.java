package com.tencent.mm.plugin.location.ui.impl;

import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class d2 implements ViewStub.OnInflateListener {
    public d2(x1 x1Var) {
    }

    @Override // android.view.ViewStub.OnInflateListener
    public void onInflate(ViewStub viewStub, View view) {
        view.findViewById(R.id.in_).setOnTouchListener(new c2(this));
    }
}
