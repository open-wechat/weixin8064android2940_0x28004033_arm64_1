package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.Editable;

/* loaded from: classes12.dex */
public class g extends y45.b2 {

    /* renamed from: d */
    public final /* synthetic */ i f86189d;

    public g(i iVar) {
        this.f86189d = iVar;
    }

    @Override // android.text.TextWatcher
    public void afterTextChanged(Editable editable) {
        String strTrim;
        int length;
        int i16;
        if (editable != null && (length = (strTrim = editable.toString().trim()).length()) > 0) {
            i iVar = this.f86189d;
            int selectionEnd = iVar.f86224q.getSelectionEnd();
            boolean z16 = '\b' == iVar.f86224q.getLastKeyPressed();
            StringBuilder sb6 = new StringBuilder(length);
            int i17 = 0;
            int length2 = -1;
            for (int i18 = 0; i18 < length; i18++) {
                char cCharAt = strTrim.charAt(i18);
                if (z16 && selectionEnd - 1 == i18) {
                    if (!Character.isDigit(cCharAt) || 3 != i17 || (i16 = i18 + 1) >= length || !Character.isDigit(strTrim.charAt(i16))) {
                        if (!Character.isDigit(cCharAt) && i17 == 0) {
                            length2 = sb6.length();
                        }
                    }
                } else if (-1 == length2 && selectionEnd == i18) {
                    length2 = sb6.length();
                }
                if (Character.isDigit(cCharAt)) {
                    sb6.append(cCharAt);
                    i17++;
                    if (4 == i17) {
                        int i19 = i18 + 1;
                        if (i19 < length && Character.isDigit(strTrim.charAt(i19))) {
                            sb6.append(' ');
                        }
                        i17 = 0;
                    }
                } else if (i17 == 0) {
                    sb6.append(cCharAt);
                }
            }
            String string = sb6.toString();
            if (-1 == length2) {
                length2 = string.length();
            }
            int i26 = k4.f86266a;
            if (strTrim.equals(string)) {
                return;
            }
            iVar.f86224q.p();
            editable.clear();
            editable.append((CharSequence) string);
            iVar.f86224q.setSelection(length2);
            iVar.f86224q.t();
        }
    }
}
