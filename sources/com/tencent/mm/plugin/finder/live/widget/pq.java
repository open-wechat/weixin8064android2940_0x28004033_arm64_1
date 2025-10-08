package com.tencent.mm.plugin.finder.live.widget;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.TextView;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes3.dex */
public final class pq implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ cr f112840d;

    public pq(cr crVar) {
        this.f112840d = crVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String string;
        String strValueOf = String.valueOf(editable);
        com.tencent.mm.ui.tools.o3 o3Var = com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2;
        int iE = com.tencent.mm.ui.tools.q3.e(strValueOf, o3Var);
        String str = "";
        cr crVar = this.f112840d;
        if (iE > 32) {
            String strH = com.tencent.mm.ui.tools.q3.h(strValueOf, 32);
            if (editable != null) {
                try {
                    editable.replace(strH.length(), strValueOf.length(), "");
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e(crVar.I, "etDesc replace: " + e16.getMessage(), null);
                }
            }
        }
        if (editable != null && (string = editable.toString()) != null) {
            str = string;
        }
        ((kotlinx.coroutines.flow.g3) ((zd2.z0) crVar.H.a(zd2.z0.class)).f444370q).i(str);
        crVar.f111481x0 = str;
        MMEditText mMEditText = crVar.N;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descEdt");
            throw null;
        }
        TextView textView = crVar.P;
        if (textView == null) {
            kotlin.jvm.internal.o.o("descEdtTips");
            throw null;
        }
        crVar.getClass();
        a45.f fVarB = a45.f.b(mMEditText);
        fVarB.f1004f = 0;
        fVarB.f1003e = 32;
        fVarB.f1005g = o3Var;
        fVarB.f999a = true;
        fVarB.d(new nq(textView, 32));
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence charSequence, int i16, int i17, int i18) {
        int iE = com.tencent.mm.ui.tools.q3.e(String.valueOf(charSequence), com.tencent.mm.ui.tools.o3.MODE_CHINESE_AS_2);
        boolean z16 = false;
        if (!(charSequence == null || charSequence.length() == 0) && iE <= 32) {
            z16 = true;
        }
        this.f112840d.R(z16);
    }
}
