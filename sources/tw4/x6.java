package tw4;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import com.tencent.mm.ui.base.MMTagPanel;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public class x6 implements InputFilter {

    /* renamed from: d, reason: collision with root package name */
    public int f367868d;

    /* renamed from: e, reason: collision with root package name */
    public final List f367869e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMTagPanel f367870f;

    public x6(MMTagPanel mMTagPanel) {
        this.f367870f = mMTagPanel;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        String string;
        int i26 = i16;
        MMTagPanel mMTagPanel = this.f367870f;
        boolean z16 = mMTagPanel.f185982i;
        this.f367868d = -1;
        List<String> list = this.f367869e;
        ((LinkedList) list).clear();
        char[] cArr = new char[i17 - i26];
        TextUtils.getChars(charSequence, i26, i17, cArr, 0);
        char c16 = '\n';
        if (!mMTagPanel.f185985o) {
            StringBuilder sb6 = new StringBuilder();
            boolean z17 = false;
            while (i26 < i17) {
                char c17 = cArr[i26];
                if (c17 == '\n') {
                    z17 = true;
                } else {
                    sb6.append(c17);
                }
                i26++;
            }
            if (!z17) {
                return null;
            }
            String string2 = sb6.toString();
            sb6.insert(0, spanned.subSequence(0, i18));
            sb6.append(spanned.subSequence(i19, spanned.length()));
            mMTagPanel.post(new u6(this, sb6));
            return string2;
        }
        int i27 = i26;
        while (i27 < i17) {
            char c18 = cArr[i27];
            if (c18 == c16 || c18 == ',' || c18 == ';' || c18 == '\u3001' || c18 == '\uff0c' || c18 == '\uff1b') {
                int i28 = this.f367868d;
                if (-1 == i28) {
                    ((LinkedList) list).add((spanned.subSequence(0, i18).toString() + ((Object) charSequence.subSequence(i26, i27))).trim());
                } else {
                    ((LinkedList) list).add(charSequence.subSequence(i28, i27).toString().trim());
                }
                this.f367868d = i27 + 1;
            }
            i27++;
            c16 = '\n';
        }
        if (mMTagPanel.H) {
            int iF = com.tencent.mm.ui.tools.q3.f(spanned.toString());
            if (mMTagPanel.f185982i && charSequence.equals("\n") && 36 < iF) {
                ((LinkedList) list).clear();
            }
        }
        if (list.isEmpty()) {
            return null;
        }
        if (mMTagPanel.C != null) {
            for (String str : list) {
                if (str.length() > 0) {
                    mMTagPanel.post(new v6(this, str));
                }
            }
        }
        if (this.f367868d >= i17) {
            spanned.length();
            string = spanned.subSequence(i19, spanned.length()).toString();
        } else {
            string = charSequence.subSequence(this.f367868d, i17).toString() + ((Object) spanned.subSequence(i19, spanned.length()));
        }
        mMTagPanel.post(new w6(this, string));
        return "";
    }
}
