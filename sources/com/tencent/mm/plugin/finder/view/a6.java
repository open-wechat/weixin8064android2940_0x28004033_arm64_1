package com.tencent.mm.plugin.finder.view;

import android.text.SpannableString;
import android.text.Spanned;

/* loaded from: classes6.dex */
public final class a6 extends com.tencent.mm.ui.tools.q3 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f123784h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b6 f123785i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(int i16, com.tencent.mm.ui.tools.o3 o3Var, b6 b6Var) {
        super(i16, o3Var);
        this.f123784h = i16;
        this.f123785i = b6Var;
    }

    @Override // com.tencent.mm.ui.tools.q3, android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned dest, int i18, int i19) {
        int i26;
        kotlin.jvm.internal.o.g(dest, "dest");
        if (charSequence == null) {
            return "";
        }
        String string = dest.toString();
        b6 b6Var = this.f123785i;
        int iE = com.tencent.mm.ui.tools.q3.e(string, b6Var.f1005g);
        int iE2 = com.tencent.mm.ui.tools.q3.e(charSequence.toString(), b6Var.f1005g);
        int i27 = iE + iE2;
        int i28 = this.f123784h;
        if (i27 <= i28 || (i26 = i28 - iE) >= iE2) {
            return charSequence;
        }
        int i29 = 1;
        while (i29 <= charSequence.length() && com.tencent.mm.ui.tools.q3.e(charSequence.subSequence(0, i29).toString(), b6Var.f1005g) <= i26) {
            i29++;
        }
        int i36 = i29 - 1;
        if (i36 <= 0 || i36 > charSequence.length()) {
            return "";
        }
        com.tencent.mm.smiley.q0 q0Var = (com.tencent.mm.smiley.q0) ph5.z.L(SpannableString.valueOf(charSequence).getSpans(0, i36, com.tencent.mm.smiley.q0.class));
        return charSequence.subSequence(0, Math.min(i36 + (q0Var != null ? q0Var.f182860g - q0Var.f182859f : 0), charSequence.length()));
    }
}
