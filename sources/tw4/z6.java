package tw4;

import android.text.InputFilter;
import android.text.Spanned;
import com.tencent.mm.ui.base.MMTagPanel;

/* loaded from: classes3.dex */
public class z6 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public int f367887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367888e;

    public z6(MMTagPanel mMTagPanel) {
        this.f367888e = mMTagPanel;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        int iF = com.tencent.mm.ui.tools.q3.f(spanned.toString()) + com.tencent.mm.ui.tools.q3.f(charSequence.toString());
        MMTagPanel mMTagPanel = this.f367888e;
        if (i19 > i18) {
            int i26 = iF - (i19 - i18);
            if (i26 > 36) {
                mMTagPanel.f185982i = true;
                this.f367887d = i26 - 36;
            } else {
                mMTagPanel.f185982i = false;
            }
        } else if (iF > 36) {
            mMTagPanel.f185982i = true;
            this.f367887d = iF - 36;
        } else {
            mMTagPanel.f185982i = false;
        }
        if (mMTagPanel.H && 1 == this.f367887d && charSequence.equals("\n")) {
            this.f367887d = 0;
        }
        if (mMTagPanel.C != null) {
            mMTagPanel.post(new y6(this));
        }
        return iF > 256 ? "" : charSequence;
    }
}
