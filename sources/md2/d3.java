package md2;

import android.text.Spanned;

/* loaded from: classes3.dex */
public final class d3 extends com.tencent.mm.ui.tools.q3 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f303997h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.tools.o3 f303998i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d3(int i16, com.tencent.mm.ui.tools.o3 o3Var) {
        super(i16, o3Var);
        this.f303997h = i16;
        this.f303998i = o3Var;
    }

    @Override // com.tencent.mm.ui.tools.q3, android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        int iE;
        int length = spanned != null ? spanned.length() : 0;
        com.tencent.mm.ui.tools.o3 o3Var = this.f303998i;
        if (length > i18) {
            iE = com.tencent.mm.ui.tools.q3.e(String.valueOf(spanned != null ? spanned.subSequence(0, i18) : null), o3Var);
        } else {
            iE = com.tencent.mm.ui.tools.q3.e(String.valueOf(spanned), o3Var);
        }
        int iE2 = (spanned == null || spanned.length() <= i19) ? 0 : com.tencent.mm.ui.tools.q3.e(spanned.subSequence(i19, spanned.length()).toString(), o3Var);
        int iE3 = com.tencent.mm.ui.tools.q3.e(String.valueOf(charSequence), o3Var);
        int i26 = (this.f303997h - iE) - iE2;
        return iE3 > i26 ? k4.f304092a.g1(String.valueOf(charSequence), i26, false) : charSequence == null ? "" : charSequence;
    }
}
