package com.tencent.mm.ui.tools;

import android.content.Context;
import android.text.Editable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.ImageSpan;
import android.widget.EditText;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes12.dex */
public class zb {

    /* renamed from: a, reason: collision with root package name */
    public List f197573a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f197574b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f197575c;

    /* renamed from: d, reason: collision with root package name */
    public String f197576d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f197577e;

    public zb(EditText editText) {
        this.f197574b = new WeakReference(editText);
    }

    public static List a(String str, ArrayList arrayList) {
        int iIndexOf;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || arrayList == null || arrayList.size() == 0) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        int length = str.length();
        int i16 = 0;
        while (true) {
            if (i16 > length) {
                break;
            }
            Iterator it = arrayList.iterator();
            int i17 = length;
            int length2 = 0;
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str2) && (iIndexOf = str.indexOf(str2, i16)) >= 0 && (iIndexOf < i17 || (iIndexOf == i17 && str2.length() > length2))) {
                    length2 = str2.length();
                    i17 = iIndexOf;
                }
            }
            if (i17 < length) {
                if (i17 > i16) {
                    arrayList2.add(new yb(i16, i17 - i16, false));
                }
                arrayList2.add(new yb(i17, length2, true));
                i16 = i17 + length2;
            } else if (i17 > i16) {
                arrayList2.add(new yb(i16, i17 - i16, false));
            }
        }
        return arrayList2;
    }

    public static boolean b(EditText editText, ArrayList arrayList) {
        int i16;
        String string = editText.getText().toString();
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List listA = a(string, arrayList);
        if (listA != null) {
            ArrayList arrayList2 = (ArrayList) listA;
            if (arrayList2.size() > 0) {
                int selectionStart = editText.getSelectionStart();
                int selectionEnd = editText.getSelectionEnd();
                Context context = editText.getContext();
                TextPaint paint = editText.getPaint();
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    yb ybVar = (yb) it.next();
                    int i17 = ybVar.f197535a;
                    int i18 = ybVar.f197536b;
                    if (i17 < 0 || i18 <= 0 || (i16 = i17 + i18) > string.length()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WordsChecker", "start : %d, length : %d.", Integer.valueOf(i17), Integer.valueOf(i18));
                    } else if (ybVar.f197537c) {
                        String strSubstring = string.substring(i17, i16);
                        SpannableString spannableString = new SpannableString(strSubstring);
                        spannableString.setSpan(new ImageSpan(new xb(context, strSubstring, paint), 0), 0, strSubstring.length(), 33);
                        spannableStringBuilder.append((CharSequence) spannableString);
                    } else {
                        spannableStringBuilder.append((CharSequence) string.substring(i17, i16));
                    }
                }
                if (spannableStringBuilder.length() <= 0) {
                    return true;
                }
                editText.setText(spannableStringBuilder);
                editText.setTextKeepState(spannableStringBuilder);
                if (selectionStart != selectionEnd || selectionStart < 0) {
                    return true;
                }
                editText.setSelection(selectionStart);
                return true;
            }
        }
        return false;
    }

    public final yb c(Editable editable, int i16) {
        List list = this.f197573a;
        if (list == null) {
            return null;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            yb ybVar = (yb) it.next();
            int i17 = ybVar.f197535a;
            if (i16 <= ybVar.f197536b + i17 && i16 > i17) {
                return ybVar;
            }
        }
        return null;
    }
}
