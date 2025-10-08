package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.inputmethod.InputMethodManager;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class br extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cr f111358d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(cr crVar) {
        super(0);
        this.f111358d = crVar;
    }

    @Override // di5.a
    public Object invoke() {
        Boolean boolValueOf;
        cr crVar = this.f111358d;
        MMEditText mMEditText = crVar.N;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descEdt");
            throw null;
        }
        boolean zRequestFocus = mMEditText.requestFocus();
        Context context = crVar.f111497e;
        InputMethodManager inputMethodManager = (InputMethodManager) context.getSystemService("input_method");
        if (inputMethodManager != null) {
            MMEditText mMEditText2 = crVar.N;
            if (mMEditText2 == null) {
                kotlin.jvm.internal.o.o("descEdt");
                throw null;
            }
            boolValueOf = Boolean.valueOf(inputMethodManager.showSoftInput(mMEditText2, 0));
        } else {
            boolValueOf = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(crVar.I, "[showKVB] imm:" + inputMethodManager + ", result:" + boolValueOf + ", inputEtFocused:" + zRequestFocus, null);
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.FALSE)) {
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            ((MMActivity) context).showVKB();
        }
        return oh5.f0.f319900a;
    }
}
