package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes9.dex */
public class s3 {

    /* renamed from: j, reason: collision with root package name */
    public static final com.tencent.mm.sdk.platformtools.u2 f180651j = new com.tencent.mm.sdk.platformtools.u2(50);

    /* renamed from: a, reason: collision with root package name */
    public final Context f180652a;

    /* renamed from: b, reason: collision with root package name */
    public StringBuilder f180653b;

    /* renamed from: d, reason: collision with root package name */
    public SpannableString f180655d;

    /* renamed from: g, reason: collision with root package name */
    public int f180658g;

    /* renamed from: h, reason: collision with root package name */
    public int f180659h;

    /* renamed from: c, reason: collision with root package name */
    public final SpannableStringBuilder f180654c = new SpannableStringBuilder();

    /* renamed from: e, reason: collision with root package name */
    public final SpannableStringBuilder f180656e = new SpannableStringBuilder();

    /* renamed from: f, reason: collision with root package name */
    public final CharacterStyle f180657f = new ForegroundColorSpan(-5066062);

    /* renamed from: i, reason: collision with root package name */
    public int f180660i = 3;

    public s3(Context context) {
        this.f180652a = context;
    }

    public final void a() {
        try {
            for (String str : ((String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINOF_VOICE_INPUT_DEF_LANG_HISTORY_STRING, "")).split(";")) {
                String[] strArrSplit = str.split(":");
                if (strArrSplit.length == 2) {
                    f180651j.put(strArrSplit[0], Integer.valueOf(x8.O(strArrSplit[1], 0)));
                }
            }
        } catch (Error unused) {
        }
    }

    public synchronized void b(String str, int i16) {
        com.tencent.mm.sdk.platformtools.u2 u2Var = f180651j;
        u2Var.put(str, Integer.valueOf(i16));
        StringBuilder sb6 = new StringBuilder();
        Object[] array = u2Var.keySet().toArray();
        Object[] array2 = u2Var.values().toArray();
        for (int i17 = 0; i17 < array.length; i17++) {
            sb6.append(array[i17]);
            sb6.append(":");
            sb6.append(array2[i17]);
            sb6.append(";");
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINOF_VOICE_INPUT_DEF_LANG_HISTORY_STRING, sb6.toString());
    }

    public void c(MMEditText mMEditText) {
        if (mMEditText == null) {
            return;
        }
        this.f180658g = mMEditText.getSelectionStart();
        this.f180659h = mMEditText.getSelectionEnd();
        this.f180653b = new StringBuilder(mMEditText.getText());
        if (mMEditText.getText().toString().equalsIgnoreCase("")) {
            this.f180654c.clear();
        }
        if (this.f180658g < 0) {
            this.f180658g = 0;
        }
        if (this.f180659h < 0) {
            this.f180659h = 0;
        }
    }

    public void d(MMEditText mMEditText) {
        if (mMEditText == null) {
            return;
        }
        this.f180660i = 0;
        SpannableString spannableStringSa = com.tencent.mm.smiley.w1.ga().sa(mMEditText.getText().toString(), true);
        this.f180655d = spannableStringSa;
        mMEditText.setText(spannableStringSa);
        mMEditText.setSelection(this.f180655d.length());
    }

    public void e(MMEditText mMEditText, String str, boolean z16) {
        int length;
        if (mMEditText == null) {
            return;
        }
        if (this.f180653b == null) {
            throw new IllegalStateException("You should saveHistory before setText");
        }
        int length2 = this.f180658g + str.length();
        SpannableStringBuilder spannableStringBuilder = this.f180654c;
        spannableStringBuilder.clear();
        SpannableStringBuilder spannableStringBuilder2 = this.f180656e;
        spannableStringBuilder2.clear();
        if (z16) {
            int i16 = 0;
            SpannableString spannableStringSa = com.tencent.mm.smiley.w1.ga().sa(this.f180653b.subSequence(0, this.f180658g), true);
            this.f180655d = spannableStringSa;
            SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) spannableStringSa);
            if (spannableStringBuilder2 != null && str.length() != 0) {
                if (str.length() < this.f180660i) {
                    length = str.length();
                } else {
                    length = str.length();
                    i16 = length - this.f180660i;
                }
                spannableStringBuilder2.append((CharSequence) str).setSpan(this.f180657f, i16, length, 33);
            }
            SpannableStringBuilder spannableStringBuilderAppend2 = spannableStringBuilderAppend.append((CharSequence) spannableStringBuilder2);
            StringBuilder sb6 = this.f180653b;
            spannableStringBuilderAppend2.append(sb6.subSequence(this.f180659h, sb6.length()));
        } else {
            SpannableString spannableStringSa2 = com.tencent.mm.smiley.w1.ga().sa(str, true);
            this.f180655d = spannableStringSa2;
            spannableStringBuilder.append((CharSequence) spannableStringSa2);
        }
        spannableStringBuilder.length();
        mMEditText.setText(spannableStringBuilder);
        if (length2 <= spannableStringBuilder.length()) {
            if (length2 == 0) {
                mMEditText.setSelection(spannableStringBuilder.length());
            } else {
                mMEditText.setSelection(length2);
            }
        }
    }
}
