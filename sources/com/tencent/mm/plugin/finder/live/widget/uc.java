package com.tencent.mm.plugin.finder.live.widget;

import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class uc extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDescEditView f113299d;

    /* renamed from: e */
    public final /* synthetic */ MMEditText f113300e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(FinderLiveDescEditView finderLiveDescEditView, MMEditText mMEditText) {
        super(0);
        this.f113299d = finderLiveDescEditView;
        this.f113300e = mMEditText;
    }

    @Override // di5.a
    public Object invoke() {
        Object systemService = this.f113299d.getContext().getSystemService("input_method");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
        MMEditText mMEditText = this.f113300e;
        ((InputMethodManager) systemService).showSoftInput(mMEditText, 0);
        return Boolean.valueOf(mMEditText.requestFocus());
    }
}
