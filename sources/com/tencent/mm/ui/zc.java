package com.tencent.mm.ui;

import android.text.TextUtils;
import android.widget.TextView;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes12.dex */
public abstract class zc {
    public static void a(NeatTextView neatTextView) {
        CharSequence charSequenceA = neatTextView.a();
        if (!TextUtils.isEmpty(charSequenceA)) {
            neatTextView.b(c(charSequenceA));
        }
        CharSequence hint = neatTextView.getHint();
        if (!TextUtils.isEmpty(hint)) {
            neatTextView.setHint(c(hint));
        }
        CharSequence contentDescription = neatTextView.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            return;
        }
        neatTextView.setContentDescription(c(contentDescription));
    }

    public static void b(TextView textView) {
        CharSequence text = textView.getText();
        if (!TextUtils.isEmpty(text)) {
            textView.setText(c(text));
        }
        CharSequence hint = textView.getHint();
        if (!TextUtils.isEmpty(hint)) {
            textView.setHint(c(hint));
        }
        CharSequence contentDescription = textView.getContentDescription();
        if (TextUtils.isEmpty(contentDescription)) {
            return;
        }
        textView.setContentDescription(c(contentDescription));
    }

    public static String c(CharSequence charSequence) {
        if (charSequence == null) {
            return null;
        }
        String string = charSequence.toString();
        return TextUtils.isEmpty(string) ? string : com.tencent.mm.sdk.platformtools.s9.e(string);
    }
}
