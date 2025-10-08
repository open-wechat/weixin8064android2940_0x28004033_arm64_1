package com.tencent.mm.plugin.finder.activity.uic;

import android.text.Editable;
import android.widget.CompoundButton;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public final class t0 implements CompoundButton.OnCheckedChangeListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c1 f96460a;

    public t0(c1 c1Var) {
        this.f96460a = c1Var;
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        c1 c1Var = this.f96460a;
        MMEditText mMEditText = c1Var.f96354e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        Editable text = mMEditText.getText();
        int length = text != null ? text.length() : 0;
        MMEditText mMEditText2 = c1Var.f96355f;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        Editable text2 = mMEditText2.getText();
        c1.D3(c1Var, length, text2 != null ? text2.length() : 0);
    }
}
