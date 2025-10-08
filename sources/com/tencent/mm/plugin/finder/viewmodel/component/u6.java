package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes2.dex */
public final class u6 implements View.OnFocusChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMEditText f127981d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x6 f127982e;

    public u6(MMEditText mMEditText, x6 x6Var) {
        this.f127981d = mMEditText;
        this.f127982e = x6Var;
    }

    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z16) {
        x6 x6Var = this.f127982e;
        MMEditText mMEditText = this.f127981d;
        if (z16) {
            mMEditText.addTextChangedListener(x6Var);
        } else {
            mMEditText.removeTextChangedListener(x6Var);
        }
    }
}
