package com.tencent.mm.plugin.finder.ui;

import android.view.KeyEvent;
import android.view.inputmethod.InputConnection;
import com.tencent.mm.plugin.finder.widget.edit.FinderEditTextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class d5 implements com.tencent.mm.pluginsdk.ui.k0 {

    /* renamed from: a */
    public final /* synthetic */ FinderEditTextUI f121373a;

    public d5(FinderEditTextUI finderEditTextUI) {
        this.f121373a = finderEditTextUI;
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void a(String str) {
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        FinderEditTextView finderEditTextView = this.f121373a.f120879q;
        if (finderEditTextView == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        kotlin.jvm.internal.o.d(str);
        MMEditText mMEditText = finderEditTextView.f128752e;
        if (mMEditText != null) {
            mMEditText.m(str);
        } else {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void b() {
        FinderEditTextView finderEditTextView = this.f121373a.f120879q;
        if (finderEditTextView == null) {
            kotlin.jvm.internal.o.o("editView");
            throw null;
        }
        MMEditText mMEditText = finderEditTextView.f128752e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("editText");
            throw null;
        }
        InputConnection inputConnection = mMEditText.getInputConnection();
        if (inputConnection != null) {
            inputConnection.sendKeyEvent(new KeyEvent(0, 67));
            inputConnection.sendKeyEvent(new KeyEvent(1, 67));
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void c(boolean z16) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.k0
    public void d() {
    }
}
