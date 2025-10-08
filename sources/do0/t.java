package do0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
import js0.m0;
import org.json.JSONArray;
import ph5.c0;
import ph5.f1;
import ph5.n0;
import ph5.s1;
import wk5.e0;
import wk5.i0;
import zj0.h0;

/* loaded from: classes6.dex */
public abstract class t {
    public static final List a(JSONArray jSONArray, String wordKey, String beginTimeKey, String endTimeKey, boolean z16) {
        kotlin.jvm.internal.o.g(jSONArray, "<this>");
        kotlin.jvm.internal.o.g(wordKey, "wordKey");
        kotlin.jvm.internal.o.g(beginTimeKey, "beginTimeKey");
        kotlin.jvm.internal.o.g(endTimeKey, "endTimeKey");
        ArrayList arrayList = new ArrayList();
        p pVar = new p(z16, jSONArray, wordKey, beginTimeKey, endTimeKey, arrayList);
        int length = jSONArray.length();
        for (int i16 = 0; i16 < length; i16++) {
            pVar.invoke(Integer.valueOf(i16), jSONArray.get(i16));
        }
        return arrayList;
    }

    public static final List b(List list, String langId, int i16) {
        kotlin.jvm.internal.o.g(list, "<this>");
        kotlin.jvm.internal.o.g(langId, "langId");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            n nVar = (n) it.next();
            String strE = e(nVar.f215150a, "__");
            String strR = i0.r(strE, "__", "", false);
            if (strR.length() > 0) {
                arrayList2.add(new n(strR, nVar.f215151b, nVar.f215152c));
            }
            if (i0.l(strE, "__", false)) {
                arrayList.addAll(f(arrayList2, langId, i16));
                arrayList2.clear();
            }
        }
        if (!arrayList2.isEmpty()) {
            arrayList.addAll(f(arrayList2, langId, i16));
        }
        if (arrayList.isEmpty()) {
            return arrayList;
        }
        int i17 = 2;
        if (arrayList.size() <= 2) {
            return c0.d(new f(n0.e0(arrayList, "\n", null, null, arrayList.size(), null, r.f215161d, 22, null), ((f) n0.V(arrayList)).f215128b, ((f) n0.g0(arrayList)).f215129c));
        }
        s1.a(2, 2);
        int size = arrayList.size();
        ArrayList arrayList3 = new ArrayList((size / 2) + (size % 2 == 0 ? 0 : 1));
        f1 f1Var = new f1(arrayList);
        int i18 = 0;
        while (true) {
            if (!(i18 >= 0 && i18 < size)) {
                break;
            }
            int i19 = size - i18;
            if (i17 <= i19) {
                i19 = i17;
            }
            if (i19 < i17) {
                break;
            }
            int i26 = i19 + i18;
            ph5.h.f327404d.a(i18, i26, f1Var.f327398e.size());
            f1Var.f327399f = i18;
            f1Var.f327400g = i26 - i18;
            f fVar = (f) n0.V(f1Var);
            f fVar2 = (f) n0.i0(f1Var);
            arrayList3.add(new f(n0.e0(f1Var, "\n", null, null, f1Var.size(), null, s.f215162d, 22, null), fVar.f215128b, (fVar2 == null ? fVar : fVar2).f215129c));
            i18 += 2;
            i17 = 2;
        }
        return arrayList3;
    }

    public static final int c(String langId) {
        kotlin.jvm.internal.o.g(langId, "langId");
        Integer num = (Integer) ((ConcurrentHashMap) ((m0) ((h0) bv4.n0.c(h0.class))).fa()).get(langId);
        int iIntValue = num != null ? num.intValue() : 12;
        m2.j("Word_Ext", "getRecommendedTextLength: langId " + langId + " recommendedLength " + iIntValue, null);
        return iIntValue;
    }

    public static final boolean d(String input) {
        Pattern patternCompile = Pattern.compile("^[a-zA-Z]+(['-][a-zA-Z]+)*$");
        kotlin.jvm.internal.o.f(patternCompile, "compile(...)");
        kotlin.jvm.internal.o.g(input, "input");
        return patternCompile.matcher(input).matches();
    }

    public static final String e(String str, String newValue) {
        kotlin.jvm.internal.o.g(str, "<this>");
        kotlin.jvm.internal.o.g(newValue, "newValue");
        String strReplaceAll = Pattern.compile("[\\p{P}\\p{S}]").matcher(i0.s(str, '\u3001', ' ', false, 4, null)).replaceAll(newValue);
        kotlin.jvm.internal.o.f(strReplaceAll, "replaceAll(...)");
        return strReplaceAll;
    }

    public static final ArrayList f(List list, String str, int i16) {
        ArrayList arrayList;
        if (list.isEmpty()) {
            return new ArrayList();
        }
        if (i16 <= c(str) || list.size() <= 1) {
            arrayList = new ArrayList();
            StringBuilder sb6 = new StringBuilder();
            Iterator it = list.iterator();
            long j16 = 0;
            int i17 = 0;
            int length = 0;
            while (it.hasNext()) {
                int i18 = i17 + 1;
                n nVar = (n) it.next();
                if (j16 == 0) {
                    j16 = nVar.f215151b;
                }
                int length2 = nVar.f215150a.length() + length;
                String str2 = nVar.f215150a;
                if (length2 >= i16) {
                    sb6.append(str2);
                    long j17 = nVar.f215152c;
                    String string = sb6.toString();
                    kotlin.jvm.internal.o.f(string, "toString(...)");
                    arrayList.add(new f(string, j16, j17));
                    e0.d(sb6);
                    j16 = 0;
                    length = 0;
                } else {
                    sb6.append(str2);
                    length += str2.length();
                    if (i17 == c0.h(list)) {
                        long j18 = nVar.f215152c;
                        String string2 = sb6.toString();
                        kotlin.jvm.internal.o.f(string2, "toString(...)");
                        arrayList.add(new f(string2, j16, j18));
                    }
                }
                i17 = i18;
            }
        } else {
            int i19 = i16 / 2;
            ArrayList arrayList2 = new ArrayList(list.size());
            ArrayList arrayList3 = new ArrayList(list.size());
            ArrayList arrayList4 = new ArrayList(list.size());
            ArrayList arrayList5 = new ArrayList(list.size());
            arrayList = new ArrayList();
            Iterator it5 = list.iterator();
            int i26 = 0;
            int length3 = 0;
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                int i27 = i26 + 1;
                n nVar2 = (n) it5.next();
                if (nVar2.f215150a.length() > i19) {
                    arrayList4.add(nVar2);
                    if (i26 < c0.h(list)) {
                        arrayList5.addAll(list.subList(i27, list.size()));
                    }
                } else {
                    String str3 = nVar2.f215150a;
                    if (str3.length() + length3 <= i19) {
                        arrayList2.add(nVar2);
                    } else {
                        arrayList3.add(nVar2);
                    }
                    length3 += str3.length();
                    i26 = i27;
                }
            }
            if (!arrayList2.isEmpty()) {
                Iterator it6 = arrayList2.iterator();
                int length4 = 0;
                while (it6.hasNext()) {
                    length4 += ((n) it6.next()).f215150a.length();
                }
                arrayList.addAll(f(arrayList2, str, length4));
            }
            if (!arrayList3.isEmpty()) {
                Iterator it7 = arrayList3.iterator();
                int length5 = 0;
                while (it7.hasNext()) {
                    length5 += ((n) it7.next()).f215150a.length();
                }
                arrayList.addAll(f(arrayList3, str, length5));
            }
            if (!arrayList4.isEmpty()) {
                Iterator it8 = arrayList4.iterator();
                int length6 = 0;
                while (it8.hasNext()) {
                    length6 += ((n) it8.next()).f215150a.length();
                }
                arrayList.addAll(f(arrayList4, str, length6));
            }
            if (!arrayList5.isEmpty()) {
                Iterator it9 = arrayList5.iterator();
                int length7 = 0;
                while (it9.hasNext()) {
                    length7 += ((n) it9.next()).f215150a.length();
                }
                arrayList.addAll(f(arrayList5, str, length7));
            }
        }
        return arrayList;
    }
}
