package ap2;

import android.text.Spanned;
import com.tencent.mm.ui.tools.o3;
import com.tencent.mm.ui.tools.q3;
import md2.k4;

/* loaded from: classes3.dex */
public final class u extends q3 {

    /* renamed from: h */
    public final /* synthetic */ int f8563h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(int i16, o3 o3Var) {
        super(i16, o3Var);
        this.f8563h = i16;
    }

    @Override // com.tencent.mm.ui.tools.q3, android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        int iE;
        int length = spanned != null ? spanned.length() : 0;
        o3 o3Var = o3.MODE_CHINESE_AS_2;
        if (length > i18) {
            iE = q3.e(String.valueOf(spanned != null ? spanned.subSequence(0, i18) : null), o3Var);
        } else {
            iE = q3.e(String.valueOf(spanned), o3Var);
        }
        int iE2 = (spanned == null || spanned.length() <= i19) ? 0 : q3.e(spanned.subSequence(i19, spanned.length()).toString(), o3Var);
        int iE3 = q3.e(String.valueOf(charSequence), o3Var);
        int i26 = (this.f8563h - iE) - iE2;
        return iE3 > i26 ? k4.f304092a.g1(String.valueOf(charSequence), i26, false) : charSequence == null ? "" : charSequence;
    }
}
