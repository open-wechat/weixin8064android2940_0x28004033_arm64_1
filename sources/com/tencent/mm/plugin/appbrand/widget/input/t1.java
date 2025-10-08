package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Spanned;
import android.widget.EditText;
import com.tencent.mm.sdk.platformtools.x8;
import java.lang.ref.WeakReference;

/* loaded from: classes12.dex */
public final class t1 extends com.tencent.mm.ui.tools.q3 {

    /* renamed from: h, reason: collision with root package name */
    public final int f86399h;

    /* renamed from: i, reason: collision with root package name */
    public final com.tencent.mm.ui.tools.o3 f86400i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ u1 f86401m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var, int i16, com.tencent.mm.ui.tools.o3 o3Var) {
        super(i16, o3Var);
        this.f86401m = u1Var;
        this.f86399h = i16;
        this.f86400i = o3Var;
    }

    @Override // com.tencent.mm.ui.tools.q3, android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        String str = spanned.subSequence(0, i18).toString() + spanned.subSequence(i19, spanned.length()).toString();
        com.tencent.mm.ui.tools.o3 o3Var = this.f86400i;
        int iE = com.tencent.mm.ui.tools.q3.e(str, o3Var) + com.tencent.mm.ui.tools.q3.e(charSequence.subSequence(i16, i17).toString(), o3Var);
        int i26 = this.f86399h;
        boolean z16 = iE > i26;
        u1 u1Var = this.f86401m;
        if (z16) {
            int iMax = Math.max(i16, Math.min(i26 - (spanned.length() - (i19 - i18)), i17));
            u1Var.getClass();
            while (iMax > i16 && charSequence.length() >= iMax) {
                int i27 = iMax - 1;
                if (!Character.isHighSurrogate(charSequence.charAt(i27))) {
                    break;
                }
                iMax = i27;
            }
            charSequence = charSequence.subSequence(i16, iMax);
        }
        if (z16 && x8.J0(charSequence)) {
            WeakReference weakReference = u1Var.f1001c;
            EditText editText = weakReference == null ? null : (EditText) weakReference.get();
            a45.e eVar = u1Var.f1007i;
            if (editText != null && eVar != null) {
                editText.post(new s1(this, eVar, editText.getText() != null ? editText.getText().toString() : ""));
            }
        }
        return charSequence;
    }
}
