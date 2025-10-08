package tz2;

import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.mm.plugin.label.ui.widget.InputClearablePreference;

/* loaded from: classes7.dex */
public class i implements InputFilter {

    /* renamed from: d */
    public final char[] f368271d = {'\n', ',', ';', '\u3001', '\uff0c', '\uff1b'};

    /* renamed from: e */
    public final /* synthetic */ InputClearablePreference f368272e;

    public i(InputClearablePreference inputClearablePreference) {
        this.f368272e = inputClearablePreference;
    }

    @Override // android.text.InputFilter
    public CharSequence filter(CharSequence charSequence, int i16, int i17, Spanned spanned, int i18, int i19) {
        for (int i26 = i16; i26 < i17; i26++) {
            char[] cArr = new char[i17 - i16];
            TextUtils.getChars(charSequence, i16, i17, cArr, 0);
            for (char c16 : this.f368271d) {
                char c17 = cArr[i26];
                if (c17 == ' ' && i18 == 0 && i26 == 0) {
                    return "";
                }
                if (c17 == c16) {
                    InputClearablePreference inputClearablePreference = this.f368272e;
                    TextView textView = inputClearablePreference.T;
                    if (textView != null) {
                        textView.setText(inputClearablePreference.N);
                        inputClearablePreference.T.setVisibility(0);
                    }
                    return "";
                }
            }
        }
        return null;
    }
}
