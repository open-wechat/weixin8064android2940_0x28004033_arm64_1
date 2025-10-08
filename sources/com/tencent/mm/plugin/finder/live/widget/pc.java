package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class pc implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDescEditView f112817d;

    /* renamed from: e */
    public final /* synthetic */ MMEditText f112818e;

    public pc(FinderLiveDescEditView finderLiveDescEditView, MMEditText mMEditText) {
        this.f112817d = finderLiveDescEditView;
        this.f112818e = mMEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String strValueOf = String.valueOf(editable);
        com.tencent.mm.ui.tools.o3 o3Var = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        if (com.tencent.mm.ui.tools.q3.e(strValueOf, o3Var) > 32) {
            String strH = com.tencent.mm.ui.tools.q3.h(strValueOf, 32);
            if (editable != null) {
                try {
                    editable.replace(strH.length(), strValueOf.length(), "");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveDescEditView", "etDesc replace: " + e16.getMessage(), null);
                }
            }
        }
        MMEditText this_apply = this.f112818e;
        kotlin.jvm.internal.o.f(this_apply, "$this_apply");
        TextView liveDescNewTitleTextCountTipsTv = this.f112817d.f111130h.f379884h;
        kotlin.jvm.internal.o.f(liveDescNewTitleTextCountTipsTv, "liveDescNewTitleTextCountTipsTv");
        a45.f fVarB = a45.f.b(this_apply);
        fVarB.f1004f = 0;
        fVarB.f1003e = 32;
        fVarB.f1005g = o3Var;
        fVarB.f999a = true;
        fVarB.d(new oc(liveDescNewTitleTextCountTipsTv, 32));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
