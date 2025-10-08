package com.tencent.mm.plugin.luckymoney.ui;

import android.text.Editable;
import android.text.TextWatcher;
import android.widget.EditText;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class la implements TextWatcher {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ EditText f138516d;

    public la(EditText editText) {
        this.f138516d = editText;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable s16) {
        kotlin.jvm.internal.o.g(s16, "s");
        String string = s16.toString();
        Matcher matcher = Pattern.compile("(\\d+\\.?\\d{0,2})").matcher(string);
        if (matcher.find()) {
            String strGroup = matcher.group();
            if (!kotlin.jvm.internal.o.b(strGroup, string) && !wk5.i0.x(string, ".", false, 2, null)) {
                s16.replace(0, s16.length(), strGroup);
                return;
            }
        }
        boolean zX = wk5.i0.x(string, ".", false, 2, null);
        EditText editText = this.f138516d;
        if (zX) {
            s16.insert(0, "0");
        } else if (WalletFormView.f(string, editText)) {
            return;
        }
        String string2 = s16.toString();
        int I = wk5.n0.I(string2, ".", 0, false, 6, null);
        int length = string2.length();
        if (I >= 0 && length - I > 3) {
            s16.delete(I + 3, length);
        } else if (I > 6) {
            s16.delete(6, I);
        } else if (I == -1 && length > 6) {
            s16.delete(6, length);
        }
        editText.setContentDescription(s16.toString());
    }

    @Override // android.text.TextWatcher
    public void beforeTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }

    @Override // android.text.TextWatcher
    public void onTextChanged(CharSequence s16, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(s16, "s");
    }
}
