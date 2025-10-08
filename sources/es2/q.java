package es2;

import android.content.Context;
import android.text.Html;
import android.text.Spannable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes9.dex */
public abstract class q {
    public static int a(List list, List list2) {
        boolean z16;
        int i16 = 0;
        int i17 = 0;
        while (true) {
            boolean z17 = true;
            if (i16 >= (list.size() - list2.size()) + 1) {
                return -1;
            }
            while (i17 < list2.size()) {
                List list3 = (List) list.get(i16 + i17);
                String str = (String) list2.get(i17);
                if (!list3.contains(str)) {
                    if (i17 == list2.size() - 1) {
                        Iterator it = list3.iterator();
                        while (true) {
                            if (!it.hasNext()) {
                                z16 = false;
                                break;
                            }
                            if (((String) it.next()).startsWith(str)) {
                                z16 = true;
                                break;
                            }
                        }
                        if (z16) {
                        }
                    }
                    i17 = 0;
                    z17 = false;
                    break;
                }
                i17++;
            }
            if (z17) {
                return i16;
            }
            i16++;
        }
    }

    public static List b(String str, boolean z16) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < str.length(); i16++) {
            char cCharAt = str.charAt(i16);
            ArrayList arrayList2 = new ArrayList(2);
            if (s.a(cCharAt)) {
                String[] strArr = (String[]) s.f223703l.get(String.valueOf(cCharAt));
                if (strArr == null || strArr.length <= 0 || strArr[0].length() <= 0) {
                    arrayList.add(arrayList2);
                } else {
                    int length = strArr.length;
                    for (int i17 = 0; i17 < length; i17++) {
                        String strSubstring = strArr[i17];
                        if (z16) {
                            strSubstring = strSubstring.substring(0, 1);
                        }
                        if (!arrayList2.contains(strSubstring)) {
                            arrayList2.add(strSubstring);
                        }
                    }
                    arrayList.add(arrayList2);
                }
            } else {
                arrayList.add(arrayList2);
            }
        }
        return arrayList;
    }

    public static Spannable c(Context context, CharSequence charSequence, String str) {
        fs2.j jVarD = d(fs2.i.e(charSequence, str, false, false));
        CharSequence charSequence2 = jVarD.f233078a;
        return charSequence2 instanceof Spannable ? (Spannable) charSequence2 : new SpannableString(jVarD.f233078a);
    }

    public static final fs2.j d(fs2.i iVar) {
        fs2.j jVar = new fs2.j();
        SpannableString spannableString = new SpannableString(TextUtils.concat(iVar.f233074i, iVar.f233066a, iVar.f233075j));
        jVar.f233079b = -1;
        jVar.f233078a = spannableString;
        if (!((x8.J0(iVar.f233066a) || iVar.f233067b == null) ? false : true)) {
            return jVar;
        }
        String string = iVar.f233066a.toString();
        ((o10.u) ((q10.q) n0.c(q10.q.class))).getClass();
        HashMap map = n.f223678a;
        String strC = s.c(string.toLowerCase());
        List arrayList = new ArrayList();
        if (iVar.f233068c) {
            arrayList = b(strC, iVar.f233069d);
        }
        if (((ArrayList) iVar.f233067b.f233103e).size() == 1 || f(spannableString, iVar)) {
            fs2.h hVar = new fs2.h();
            if (((ArrayList) iVar.f233067b.f233103e).size() == 1) {
                hVar.f233063d = (fs2.o) ((ArrayList) iVar.f233067b.f233103e).get(0);
                if (iVar.f233068c) {
                    j(arrayList, hVar, iVar);
                } else {
                    i(strC, hVar, iVar);
                }
                if (!hVar.h()) {
                    return jVar;
                }
                try {
                    return k(spannableString, hVar, iVar);
                } catch (Exception unused) {
                    jVar.f233078a = spannableString;
                    return jVar;
                }
            }
            hVar.f233063d = (fs2.o) ((ArrayList) iVar.f233067b.f233103e).get(0);
            if (iVar.f233068c) {
                j(arrayList, hVar, iVar);
            } else {
                i(strC, hVar, iVar);
            }
            if (hVar.h()) {
                try {
                    jVar = k(spannableString, hVar, iVar);
                } catch (Exception unused2) {
                    jVar.f233078a = spannableString;
                }
            }
            String string2 = jVar.f233078a.toString();
            List arrayList2 = new ArrayList();
            if (iVar.f233068c) {
                arrayList2 = b(string2, iVar.f233069d);
            }
            for (int i16 = 1; i16 < ((ArrayList) iVar.f233067b.f233103e).size(); i16++) {
                hVar.f233063d = (fs2.o) ((ArrayList) iVar.f233067b.f233103e).get(i16);
                if (iVar.f233068c) {
                    j(arrayList2, hVar, iVar);
                } else {
                    i(string2, hVar, iVar);
                }
                if (hVar.h()) {
                    try {
                        jVar = k((Spannable) jVar.f233078a, hVar, iVar);
                    } catch (Exception unused3) {
                        jVar.f233078a = spannableString;
                    }
                }
            }
            return jVar;
        }
        fs2.h hVar2 = new fs2.h();
        fs2.o oVar = new fs2.o();
        hVar2.f233063d = oVar;
        fs2.n nVar = new fs2.n();
        nVar.f233090a = fs2.p.OTHER;
        nVar.f233091b = iVar.f233067b.f233100b;
        ((ArrayList) oVar.f233093a).add(nVar);
        if (iVar.f233068c) {
            j(arrayList, hVar2, iVar);
        } else {
            i(strC, hVar2, iVar);
        }
        if (hVar2.h()) {
            try {
                return k(spannableString, hVar2, iVar);
            } catch (Exception unused4) {
                jVar.f233078a = spannableString;
                return jVar;
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = ((ArrayList) iVar.f233067b.f233103e).iterator();
        while (it.hasNext()) {
            fs2.o oVar2 = (fs2.o) it.next();
            fs2.h hVar3 = new fs2.h();
            hVar3.f233063d = oVar2;
            arrayList3.add(hVar3);
        }
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            fs2.h hVar4 = (fs2.h) it5.next();
            if (iVar.f233068c) {
                j(arrayList, hVar4, iVar);
            } else {
                i(strC, hVar4, iVar);
            }
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            fs2.h hVar5 = (fs2.h) it6.next();
            if (hVar5.h()) {
                fs2.j jVarK = k(spannableString, hVar5, iVar);
                if (jVarK.f233079b == 0) {
                    jVar = jVarK;
                }
            }
        }
        return jVar;
    }

    public static final fs2.j e(String str, String str2, fs2.i iVar) {
        fs2.j jVarD = d(iVar);
        jVarD.f233078a = TextUtils.concat(str, jVarD.f233078a, str2);
        return jVarD;
    }

    public static boolean f(Spannable spannable, fs2.i iVar) {
        TextPaint textPaint;
        float f16 = iVar.f233072g;
        return f16 > 0.0f && (textPaint = iVar.f233073h) != null && f16 - (textPaint.getTextSize() * 2.0f) < iVar.f233073h.measureText(spannable.toString());
    }

    public static CharSequence g(String str) {
        return x8.K0(str) ? "" : Html.fromHtml(str.replaceAll("<em class=\"highlight\">", "<font color=\"#06AD56\">").replaceAll("</em>", "</font>"));
    }

    public static fs2.j h(Spannable spannable, fs2.h hVar, fs2.i iVar) {
        fs2.j jVar = new fs2.j();
        fs2.g gVar = iVar.f233070e;
        if (gVar == fs2.g.CustomTag) {
            String string = spannable.toString();
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append(string.substring(0, hVar.f233064e));
            stringBuffer.append(iVar.f233076k);
            stringBuffer.append(string.substring(hVar.f233064e, hVar.f233065f));
            stringBuffer.append(iVar.f233077l);
            if (hVar.f233065f < string.length()) {
                stringBuffer.append(string.substring(hVar.f233065f, string.length()));
            }
            jVar.f233078a = stringBuffer.toString();
            jVar.f233079b = 0;
        } else {
            try {
                spannable.setSpan(gVar == fs2.g.Background ? new BackgroundColorSpan(iVar.f233071f) : new ForegroundColorSpan(iVar.f233071f), hVar.f233064e, hVar.f233065f, 33);
                jVar.f233078a = spannable;
                jVar.f233079b = 0;
            } catch (Exception e16) {
                m2.n("MicroMsg.FTS.FTSUIHLLogic", e16, "setSpan %s", hVar.toString());
                jVar.f233078a = spannable;
                jVar.f233079b = -1;
            }
        }
        return jVar;
    }

    public static void i(String str, fs2.h hVar, fs2.i iVar) {
        String str2;
        CharSequence charSequence;
        fs2.o oVar = hVar.f233063d;
        if (oVar == null || ((ArrayList) oVar.f233093a).size() <= 0) {
            str2 = null;
        } else {
            Iterator it = ((ArrayList) hVar.f233063d.f233093a).iterator();
            while (it.hasNext()) {
                fs2.n nVar = (fs2.n) it.next();
                if (nVar.f233090a == fs2.p.OTHER) {
                    str2 = nVar.f233091b;
                    break;
                }
            }
            str2 = null;
        }
        if (x8.K0(str2)) {
            return;
        }
        int iIndexOf = str.indexOf(str2);
        if (iIndexOf >= 0) {
            hVar.f233064e = iIndexOf;
            hVar.f233065f = iIndexOf + str2.length();
        }
        if (!hVar.h() || (charSequence = iVar.f233074i) == null) {
            return;
        }
        hVar.f233064e += charSequence.length();
        hVar.f233065f += iVar.f233074i.length();
    }

    public static void j(List list, fs2.h hVar, fs2.i iVar) {
        int iA;
        CharSequence charSequence;
        fs2.n nVar;
        if (!iVar.f233069d) {
            Iterator it = ((ArrayList) hVar.f233063d.f233093a).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                fs2.n nVar2 = (fs2.n) it.next();
                if (nVar2.f233090a == fs2.p.FullPY && (iA = a(list, nVar2.f233092c)) >= 0) {
                    hVar.f233064e = iA;
                    hVar.f233065f = iA + nVar2.f233092c.size();
                    break;
                }
            }
        } else {
            Iterator it5 = ((ArrayList) hVar.f233063d.f233093a).iterator();
            while (true) {
                if (!it5.hasNext()) {
                    nVar = null;
                    break;
                } else {
                    nVar = (fs2.n) it5.next();
                    if (nVar.f233090a == fs2.p.ShortPY) {
                        break;
                    }
                }
            }
            if (nVar == null) {
                return;
            }
            int iA2 = a(list, nVar.f233092c);
            if (iA2 >= 0) {
                hVar.f233064e = iA2;
                hVar.f233065f = iA2 + nVar.f233092c.size();
            }
        }
        if (!hVar.h() || (charSequence = iVar.f233074i) == null) {
            return;
        }
        hVar.f233064e += charSequence.length();
        hVar.f233065f += iVar.f233074i.length();
    }

    public static fs2.j k(Spannable spannable, fs2.h hVar, fs2.i iVar) {
        SpannableString spannableString;
        if (!f(spannable, iVar)) {
            return h(spannable, hVar, iVar);
        }
        fs2.j jVar = new fs2.j();
        float textSize = iVar.f233072g - (iVar.f233073h.getTextSize() * 2.0f);
        float fMeasureText = iVar.f233073h.measureText("\u2026");
        float fMeasureText2 = iVar.f233073h.measureText(spannable, 0, hVar.f233064e);
        float fMeasureText3 = iVar.f233073h.measureText(spannable, hVar.f233064e, hVar.f233065f);
        float fMeasureText4 = iVar.f233073h.measureText(spannable, hVar.f233065f, spannable.length());
        float f16 = fMeasureText2 + fMeasureText3;
        if (f16 + fMeasureText4 < textSize) {
            return h(spannable, hVar, iVar);
        }
        CharSequence charSequenceSubSequence = spannable.subSequence(hVar.f233064e, hVar.f233065f);
        fs2.g gVar = iVar.f233070e;
        if (gVar == fs2.g.CustomTag) {
            spannableString = new SpannableString(TextUtils.concat(iVar.f233076k, charSequenceSubSequence, iVar.f233077l));
        } else {
            Object backgroundColorSpan = gVar == fs2.g.Background ? new BackgroundColorSpan(iVar.f233071f) : new ForegroundColorSpan(iVar.f233071f);
            SpannableString spannableString2 = new SpannableString(charSequenceSubSequence);
            try {
                spannableString2.setSpan(backgroundColorSpan, 0, spannableString2.length(), 33);
                spannableString = spannableString2;
            } catch (Exception e16) {
                m2.n("MicroMsg.FTS.FTSUIHLLogic", e16, "setSpan %s", hVar.toString());
                jVar.f233079b = -1;
                jVar.f233078a = spannable;
                return jVar;
            }
        }
        if (f16 + fMeasureText < textSize) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(spannable, 0, hVar.f233064e);
            spannableStringBuilder.append((CharSequence) spannableString);
            spannableStringBuilder.append(TextUtils.ellipsize(spannable.subSequence(hVar.f233065f, spannable.length()), iVar.f233073h, (textSize - fMeasureText2) - fMeasureText3, TextUtils.TruncateAt.END));
            jVar.f233078a = spannableStringBuilder;
        } else {
            float f17 = fMeasureText + fMeasureText3;
            if (f17 + fMeasureText4 < textSize) {
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder();
                spannableStringBuilder2.append(TextUtils.ellipsize(spannable.subSequence(0, hVar.f233064e), iVar.f233073h, (textSize - fMeasureText3) - fMeasureText4, TextUtils.TruncateAt.START));
                spannableStringBuilder2.append((CharSequence) spannableString);
                spannableStringBuilder2.append((CharSequence) spannable, hVar.f233065f, spannable.length());
                jVar.f233078a = spannableStringBuilder2;
            } else if (f17 + fMeasureText >= textSize) {
                SpannableStringBuilder spannableStringBuilder3 = new SpannableStringBuilder();
                spannableStringBuilder3.append(TextUtils.ellipsize(spannableString, iVar.f233073h, textSize, TextUtils.TruncateAt.END));
                jVar.f233078a = spannableStringBuilder3;
            } else {
                SpannableStringBuilder spannableStringBuilder4 = new SpannableStringBuilder();
                float f18 = (textSize - fMeasureText3) / 2.0f;
                CharSequence charSequenceSubSequence2 = spannable.subSequence(0, hVar.f233064e);
                CharSequence charSequenceSubSequence3 = spannable.subSequence(hVar.f233065f, spannable.length());
                spannableStringBuilder4.append(TextUtils.ellipsize(charSequenceSubSequence2, iVar.f233073h, f18, TextUtils.TruncateAt.START));
                spannableStringBuilder4.append((CharSequence) spannableString);
                spannableStringBuilder4.append(TextUtils.ellipsize(charSequenceSubSequence3, iVar.f233073h, f18, TextUtils.TruncateAt.END));
                jVar.f233078a = spannableStringBuilder4;
            }
        }
        jVar.f233079b = 0;
        return jVar;
    }

    public static final SpannableString l(CharSequence charSequence, int i16, int i17) {
        SpannableString spannableString = new SpannableString(charSequence);
        fs2.h hVar = new fs2.h();
        hVar.f233064e = i16;
        hVar.f233065f = i17;
        k(spannableString, hVar, new fs2.i());
        return spannableString;
    }

    public static final SpannableString m(String str, String str2, CharSequence charSequence) {
        return l(str + ((Object) charSequence) + str2, str.length(), str.length() + charSequence.length());
    }
}
