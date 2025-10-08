package j42;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import com.tencent.mm.plugin.finder.assist.k1;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import nt0.kc;
import rg0.j1;
import wq4.k04;

/* loaded from: classes7.dex */
public abstract class q0 {

    /* renamed from: a */
    public static final ArrayList f276634a;

    /* renamed from: b */
    public static final oh5.g f276635b;

    static {
        List listI;
        ArrayList arrayList = new ArrayList();
        a20 a20Var = a20.f118939a;
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("FinderTopicInputStopTokenList");
        String str = strD instanceof String ? strD : null;
        if (str == null || kotlin.jvm.internal.o.b(str, "")) {
            listI = ph5.c0.i("\\s", "\\n", "#", "@", "\\t");
        } else {
            List listB0 = wk5.n0.b0(str, new String[]{"_"}, false, 0, 6, null);
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listB0) {
                if (!x8.K0((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            m2.j("FinderConfig", "endchars: " + arrayList2, null);
            listI = arrayList2;
        }
        Iterator it = listI.iterator();
        while (it.hasNext()) {
            arrayList.add(new wk5.t((String) it.next()));
        }
        f276634a = arrayList;
        f276635b = oh5.h.a(p0.f276633d);
    }

    public static final String a(String str, String key, String value) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(key, "key");
        kotlin.jvm.internal.o.g(value, "value");
        if (wk5.n0.y(str, "?", false)) {
            String str2 = String.format(str + '&' + key + '=' + value, Arrays.copyOf(new Object[0], 0));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            return str2;
        }
        String str3 = String.format(str + '?' + key + '=' + value, Arrays.copyOf(new Object[0], 0));
        kotlin.jvm.internal.o.f(str3, "format(...)");
        return str3;
    }

    public static final boolean b(String str, int i16, int i17) {
        String strSubstring;
        CharSequence charSequenceSubSequence = str.subSequence(i16, i17);
        wk5.t tVar = k1.f96830a;
        vk5.j jVar = new vk5.j((vk5.k) wk5.t.b(k1.f96830a, charSequenceSubSequence, 0, 2, null));
        while (jVar.hasNext()) {
            String strC = ((wk5.q) ((wk5.m) jVar.next())).c();
            int iL = wk5.n0.L(strC, '.', 0, false, 6, null);
            if (iL != -1) {
                strSubstring = strC.substring(iL);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            } else {
                strSubstring = "";
            }
            if (((Set) ((oh5.n) f276635b).getValue()).contains(strSubstring)) {
                return true;
            }
        }
        return false;
    }

    public static final int c(String str, int i16) {
        wk5.t tVar = k1.f96830a;
        Iterator it = k1.f96831b.iterator();
        int iIntValue = -1;
        while (it.hasNext()) {
            wk5.m mVarA = ((wk5.t) it.next()).a(str, i16);
            if (mVarA != null && (iIntValue < 0 || ((wk5.q) mVarA).b().h().intValue() < iIntValue)) {
                iIntValue = ((wk5.q) mVarA).b().h().intValue();
            }
        }
        return iIntValue;
    }

    public static final String d(String str, int i16, boolean z16, String reddotTitle) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(reddotTitle, "reddotTitle");
        String strA = a(a(str, "from_page", String.valueOf(i16)), "is_reddot", z16 ? "1" : "0");
        if (reddotTitle.length() > 0) {
            strA = a(strA, "reddot_title", reddotTitle);
        }
        m2.j("FinderSettingInfoUI", "formatUrlWithCreatorInfo, url: ".concat(strA), null);
        return strA;
    }

    public static final String e(String str, int i16) {
        kotlin.jvm.internal.o.g(str, "<this>");
        Pattern patternCompile = Pattern.compile("[\u4e00-\u9fa5]");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        int length = str.length();
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        while (i17 < length) {
            int i26 = i17 + 1;
            String strSubstring = str.substring(i17, i26);
            kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
            if (patternCompile.matcher(strSubstring).matches()) {
                i19++;
            } else {
                i18++;
            }
            if ((i19 * 2) + i18 > i16 * 2) {
                String strSubstring2 = str.substring(0, i17);
                kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
                return strSubstring2.concat("\u2026");
            }
            i17 = i26;
        }
        return str;
    }

    public static final oh5.l f(String str, boolean z16, di5.q qVar) {
        int iH;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (str == null || str.length() == 0) {
            return new oh5.l(arrayList, arrayList2);
        }
        LinkedList<String> linkedList = new LinkedList();
        int iC = 0;
        while (iC < str.length() && (iH = wk5.n0.H(str, '@', iC, false, 4, null)) != -1 && iH < str.length() - 1) {
            int i16 = iH + 1;
            iC = c(str, i16);
            if (iC == -1) {
                iC = str.length();
            }
            if (!z16 || !b(str, iH, iC)) {
                if (iC - iH > 1) {
                    String strSubstring = str.substring(i16, iC);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    linkedList.add(strSubstring);
                    if (qVar != null) {
                        qVar.invoke(Integer.valueOf(iH), Integer.valueOf(iC), strSubstring);
                    }
                    arrayList2.add(new com.tencent.mm.plugin.finder.assist.n0(iH, iC, strSubstring, null, 8, null));
                }
            }
        }
        m2.j("FinderStringExt", "after split @ :%s", linkedList);
        if (linkedList.size() <= 0) {
            return new oh5.l(arrayList, arrayList2);
        }
        if (linkedList.size() <= 0) {
            m2.s("FinderStringExt", "list is null or size 0", null);
            return new oh5.l(arrayList, arrayList2);
        }
        int i17 = 0;
        for (String str2 : linkedList) {
            k04 k04Var = new k04();
            k04Var.set(0, "");
            k04Var.set(1, "");
            k04Var.set(2, str2);
            k04Var.set(3, null);
            k04Var.set(4, Long.valueOf(kc.a()));
            k04Var.set(5, 5);
            k04Var.set(6, Integer.valueOf(i17));
            arrayList.add(k04Var);
            i17++;
        }
        return new oh5.l(arrayList, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:198:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.util.List g(java.lang.String r18, java.util.ArrayList r19, di5.p r20) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j42.q0.g(java.lang.String, java.util.ArrayList, di5.p):java.util.List");
    }

    public static final oh5.l h(String str, HashMap atContactMap, boolean z16, di5.q qVar) {
        int i16;
        int iH;
        kotlin.jvm.internal.o.g(atContactMap, "atContactMap");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        if (str == null || str.length() == 0) {
            return new oh5.l(arrayList, arrayList2);
        }
        LinkedList<String> linkedList = new LinkedList();
        int iC = 0;
        while (iC < str.length() && (iH = wk5.n0.H(str, '@', iC, false, 4, null)) != -1 && iH < str.length() - 1) {
            int i17 = iH + 1;
            iC = c(str, i17);
            if (iC == -1) {
                iC = str.length();
            }
            if (!z16 || !b(str, iH, iC)) {
                if (iC - iH > 1) {
                    String strSubstring = str.substring(i17, iC);
                    kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                    linkedList.add(strSubstring);
                    if (qVar != null) {
                        qVar.invoke(Integer.valueOf(iH), Integer.valueOf(iC), strSubstring);
                    }
                    arrayList2.add(new com.tencent.mm.plugin.finder.assist.n0(iH, iC, strSubstring, null, 8, null));
                }
                a20 a20Var = a20.f118939a;
                oh5.g gVar = a20.R0;
                if (((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue() != 1000 && arrayList2.size() >= ((Number) ((o32.g) ((oh5.n) gVar).getValue()).p()).intValue()) {
                    break;
                }
            }
        }
        m2.j("FinderStringExt", "after split @ :%s", linkedList);
        if (linkedList.size() <= 0) {
            return new oh5.l(arrayList, arrayList2);
        }
        if (linkedList.size() <= 0) {
            m2.s("FinderStringExt", "list is null or size 0", null);
            return new oh5.l(arrayList, arrayList2);
        }
        int i18 = 0;
        for (String str2 : linkedList) {
            if (atContactMap.containsKey(str2)) {
                k04 k04Var = (k04) atContactMap.get(str2);
                if (k04Var != null) {
                    k04 k04Var2 = new k04();
                    k04Var2.set(0, k04Var.getString(0));
                    k04Var2.set(1, k04Var.getString(1));
                    k04Var2.set(2, k04Var.getString(2));
                    k04Var2.set(3, (FinderAuthInfo) k04Var.getCustom(3));
                    k04Var2.set(4, Long.valueOf(k04Var.getLong(4)));
                    k04Var2.set(5, Integer.valueOf(k04Var.getInteger(5)));
                    k04Var2.set(7, Integer.valueOf(k04Var.getInteger(7)));
                    i16 = i18 + 1;
                    k04Var2.set(6, Integer.valueOf(i18));
                    arrayList.add(k04Var2);
                }
            } else {
                k04 k04Var3 = new k04();
                k04Var3.set(0, "");
                k04Var3.set(1, "");
                k04Var3.set(2, str2);
                k04Var3.set(3, null);
                k04Var3.set(4, Long.valueOf(kc.a()));
                k04Var3.set(5, 5);
                i16 = i18 + 1;
                k04Var3.set(6, Integer.valueOf(i18));
                arrayList.add(k04Var3);
            }
            i18 = i16;
        }
        return new oh5.l(arrayList, arrayList2);
    }

    public static final CharSequence i(CharSequence charSequence, Context context, char c16, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        int iH = wk5.n0.H(charSequence, c16, 0, false, 6, null);
        int color = context.getResources().getColor(i17);
        SpannableString spannableString = new SpannableString(charSequence);
        if (iH >= 0) {
            Drawable drawableE = gk.e(context, i16, color);
            drawableE.setBounds(0, 0, i18, i19);
            spannableString.setSpan(new y45.n(drawableE, 1), iH, iH + 1, 33);
        }
        return spannableString;
    }

    public static final CharSequence j(CharSequence charSequence, Context context, char c16, Drawable drawable, int i16, int i17) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(charSequence, "<this>");
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(drawable, "drawable");
        SpannableString spannableString = new SpannableString(charSequence);
        int iH = wk5.n0.H(spannableString, c16, 0, false, 6, null);
        int color = context.getResources().getColor(i16);
        if (iH >= 0) {
            gk.f(drawable, color);
            drawable.setBounds(0, 0, i17, i17);
            spannableString.setSpan(new y45.n(drawable, 1), iH, iH + 1, 33);
        }
        return spannableString;
    }
}
