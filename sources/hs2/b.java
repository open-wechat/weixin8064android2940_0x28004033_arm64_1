package hs2;

import com.tencent.mm.sdk.platformtools.x8;
import es2.n;
import es2.s;
import fs2.w;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes9.dex */
public class b implements Comparator {

    /* renamed from: d */
    public static final b f264699d = new b();

    @Override // java.util.Comparator
    public int compare(Object obj, Object obj2) {
        int iIntValue;
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        int i16 = wVar2.f233156p - wVar.f233156p;
        if (i16 != 0) {
            return i16;
        }
        Map map = es2.d.f223667n;
        int i17 = wVar.f233142b;
        int i18 = wVar2.f233142b;
        HashMap map2 = n.f223678a;
        if (i17 == i18) {
            iIntValue = 0;
        } else {
            Integer num = (Integer) map.get(Integer.valueOf(i17));
            int iIntValue2 = num == null ? Integer.MAX_VALUE : num.intValue();
            Integer num2 = (Integer) map.get(Integer.valueOf(i18));
            iIntValue = iIntValue2 - (num2 != null ? num2.intValue() : Integer.MAX_VALUE);
        }
        if (iIntValue != 0) {
            return iIntValue;
        }
        int iB = n.b(es2.d.f223669p, wVar.f233143c, wVar2.f233143c);
        if (iB != 0) {
            return iB;
        }
        int i19 = wVar.f233150j - wVar2.f233150j;
        if (i19 != 0) {
            return i19;
        }
        int i26 = wVar.f233143c;
        if (i26 != 11 && i26 != 17 && i26 != 18) {
            String str = wVar.f233151k;
            boolean z16 = x8.f182599a;
            if (str == null) {
                str = "";
            }
            String str2 = wVar2.f233151k;
            return str.compareToIgnoreCase(str2 != null ? str2 : "");
        }
        if (x8.K0(wVar.f233160t)) {
            String strE = n.e(wVar.f233145e);
            wVar.f233160t = strE;
            String lowerCase = strE.toLowerCase();
            wVar.f233160t = lowerCase;
            if (!s.b(lowerCase.charAt(0))) {
                wVar.f233160t = "~" + wVar.f233160t;
            }
        }
        if (x8.K0(wVar2.f233160t)) {
            String strE2 = n.e(wVar2.f233145e);
            wVar2.f233160t = strE2;
            String lowerCase2 = strE2.toLowerCase();
            wVar2.f233160t = lowerCase2;
            if (!s.b(lowerCase2.charAt(0))) {
                wVar2.f233160t = "~" + wVar2.f233160t;
            }
        }
        return wVar.f233160t.compareToIgnoreCase(wVar2.f233160t);
    }
}
