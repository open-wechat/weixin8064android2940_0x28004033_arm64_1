package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class qc implements TextWatcher {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveDescEditView f112907d;

    /* renamed from: e */
    public final /* synthetic */ MMEditText f112908e;

    public qc(FinderLiveDescEditView finderLiveDescEditView, MMEditText mMEditText) {
        this.f112907d = finderLiveDescEditView;
        this.f112908e = mMEditText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        FinderLiveDescEditView finderLiveDescEditView = this.f112907d;
        int i16 = finderLiveDescEditView.f111131i ? 200 : 120;
        String strValueOf = String.valueOf(editable);
        com.tencent.mm.ui.tools.o3 o3Var = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        if (com.tencent.mm.ui.tools.q3.e(strValueOf, o3Var) > i16) {
            String strH = com.tencent.mm.ui.tools.q3.h(strValueOf, i16);
            if (editable != null) {
                try {
                    editable.replace(strH.length(), strValueOf.length(), "");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("Finder.FinderLiveDescEditView", "etDesc replace: " + e16.getMessage(), null);
                }
            }
        }
        MMEditText this_apply = this.f112908e;
        kotlin.jvm.internal.o.f(this_apply, "$this_apply");
        TextView liveDescTextCountTipsTv = finderLiveDescEditView.f111130h.f379885i;
        kotlin.jvm.internal.o.f(liveDescTextCountTipsTv, "liveDescTextCountTipsTv");
        a45.f fVarB = a45.f.b(this_apply);
        fVarB.f1004f = 0;
        fVarB.f1003e = i16;
        fVarB.f1005g = o3Var;
        fVarB.f999a = true;
        fVarB.d(new oc(liveDescTextCountTipsTv, i16));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }
}
