package gx2;

import android.util.Pair;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import nt0.kc;
import rd5.t0;

/* loaded from: classes7.dex */
public class j {

    /* renamed from: a */
    public final ConcurrentHashMap f256786a = new ConcurrentHashMap();

    /* renamed from: b */
    public final ConcurrentLinkedQueue f256787b = new ConcurrentLinkedQueue();

    /* renamed from: c */
    public final ConcurrentHashMap f256788c = new ConcurrentHashMap();

    /* renamed from: d */
    public final ConcurrentHashMap f256789d = new ConcurrentHashMap();

    /* renamed from: e */
    public final ConcurrentHashMap f256790e = new ConcurrentHashMap();

    /* renamed from: f */
    public final Pattern f256791f;

    /* renamed from: g */
    public final Pattern f256792g;

    /* renamed from: h */
    public final Pattern f256793h;

    /* renamed from: i */
    public final Pattern f256794i;

    /* renamed from: j */
    public final Pattern f256795j;

    /* renamed from: k */
    public final Pattern f256796k;

    /* renamed from: l */
    public final Pattern f256797l;

    public j() {
        rj.j jVar = g.f256781a;
        this.f256791f = Pattern.compile(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_solitaire_content_regex, "^([0-9]{1,3})(\\s*)([[)]\uff0e.,~\u3002\uff0c\u3001:;\\-_#@!&*%\uff09\uff1a\uff1b\\\u2014\\\u2014\uff01])(\\s*)", true));
        this.f256792g = Pattern.compile(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_solitaire_example_regex, "(\u4f8b|\u4f8b\u5982|\u5982|\u683c\u5f0f|\u683c\u5f0f\u5982)(\\s*)([,.:\uff0c\uff1a\u3001 ])(.+)", true));
        this.f256793h = Pattern.compile(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_solitaire_separator_regex, "^([0-9]{1,3})(\\s*)([[)]\uff0e.,~\u3002\uff0c\u3001:;\\-_#@!&*%\uff09\uff1a\uff1b\\\u2014\\\u2014\uff01])", true));
        this.f256794i = Pattern.compile(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_solitaire_num_regex, "^\\d{1,3}", true));
        this.f256795j = Pattern.compile(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_solitaire_content_separator_regex, "([0-9]{1,3})(\\s*)([.\u3002;\uff1b\u3001:,\uff0c])", true));
        this.f256796k = Pattern.compile(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_solitaire_content_num_regex, "\\d{1,3}", true));
        this.f256797l = Pattern.compile(((oy1.e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_android_solitaire_single_num_regex, "^\\d{1,3}$", true));
        try {
            if (r4.H("group_solitatire").f("analyze_crash_content_num")) {
                r4.H("group_solitatire").remove("analyze_crash_content_num");
            }
            String[] strArrSplit = r4.H("group_solitatire").getString("analyze_crash_content_num_new", "").split(";");
            if (strArrSplit != null) {
                int i16 = 0;
                for (int length = strArrSplit.length - 1; length >= 0; length--) {
                    String str = strArrSplit[length];
                    if (!x8.K0(str)) {
                        i16++;
                        if (i16 > 20) {
                            return;
                        }
                        String[] strArrSplit2 = str.split(",");
                        if (strArrSplit2 != null && strArrSplit2.length == 2) {
                            i iVar = new i(this, strArrSplit2[0], x8.O(strArrSplit2[1], 0));
                            this.f256786a.put(strArrSplit2[0], iVar);
                            this.f256787b.add(iVar);
                        }
                    }
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.groupsolitaire.GroupSolitatireManager", "GroupSolitatireManager %s %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    public static String d(String str) {
        if (str.length() > 200) {
            str = str.substring(0, 199);
        }
        return rj.k.g(str.getBytes());
    }

    public final void a(String str) {
        if (x8.K0(str)) {
            return;
        }
        String strD = d(str);
        ConcurrentHashMap concurrentHashMap = this.f256786a;
        if (concurrentHashMap.containsKey(strD)) {
            ((i) concurrentHashMap.get(strD)).f256785b++;
        } else {
            i iVar = new i(this, strD, 1);
            concurrentHashMap.put(strD, iVar);
            this.f256787b.add(iVar);
        }
        m();
    }

    public void b(String str, String str2) {
        this.f256788c.remove(str + str2);
    }

    public a c(String str) {
        if (x8.K0(str)) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = this.f256790e;
        a aVar = (a) concurrentHashMap.get(str);
        if (aVar == null) {
            aVar = new a();
            aVar.f256779e = kc.e();
            List listS0 = ((cx2.e) n0.c(cx2.e.class)).fa().S0(str, 0);
            List listS02 = ((cx2.e) n0.c(cx2.e.class)).fa().S0(str, 1);
            ArrayList arrayList = (ArrayList) listS0;
            if (arrayList.size() > g.s()) {
                aVar.f256777c = false;
                aVar.f256778d = ((hx2.a) arrayList.get(g.s() - 1)).field_lastActiveTime;
            } else {
                aVar.f256777c = true;
                aVar.f256778d = kc.e() - (g.p() * hx2.c.f265591f.longValue());
            }
            ArrayList arrayList2 = (ArrayList) listS02;
            if (arrayList2.size() > g.r()) {
                aVar.f256775a = false;
                aVar.f256776b = ((hx2.a) arrayList2.get(g.r() - 1)).field_lastActiveTime;
            } else {
                aVar.f256775a = true;
                aVar.f256776b = kc.e() - (5 * hx2.c.f265590e.longValue());
            }
            concurrentHashMap.put(str, aVar);
        } else if (aVar.f256779e - kc.e() > 10) {
            aVar.f256779e = kc.e();
            if (!x8.K0(str)) {
                long jE = kc.e() - (g.p() * hx2.c.f265591f.longValue());
                if (aVar.f256777c) {
                    aVar.f256778d = jE;
                } else if (aVar.f256778d < jE) {
                    aVar.f256777c = true;
                    aVar.f256778d = jE;
                }
            }
            if (!x8.K0(str)) {
                long jE2 = kc.e();
                rj.j jVar = g.f256781a;
                long jLongValue = jE2 - (5 * hx2.c.f265590e.longValue());
                if (aVar.f256775a) {
                    aVar.f256776b = jLongValue;
                } else if (aVar.f256776b < jLongValue) {
                    aVar.f256775a = true;
                    aVar.f256776b = jLongValue;
                }
            }
        }
        return aVar;
    }

    public final int e(String str) {
        if (!x8.K0(str)) {
            String strD = d(str);
            ConcurrentHashMap concurrentHashMap = this.f256786a;
            if (concurrentHashMap.containsKey(strD)) {
                return ((i) concurrentHashMap.get(strD)).f256785b;
            }
        }
        return 0;
    }

    public hx2.a f(String str, String str2) {
        int i16;
        if (x8.K0(str) || x8.K0(str2)) {
            return null;
        }
        hx2.a aVarR0 = (hx2.a) this.f256788c.get(str + str2);
        if (aVarR0 == null) {
            aVarR0 = ((cx2.e) n0.c(cx2.e.class)).fa().R0(str, str2, true);
            if (aVarR0 != null) {
                this.f256788c.put(str + str2, aVarR0);
            }
        } else {
            a aVarC = ((cx2.e) n0.c(cx2.e.class)).aa().c(str);
            if (aVarC != null && (((i16 = aVarR0.field_active) == 1 && aVarR0.field_lastActiveTime < aVarC.f256776b) || (i16 == 0 && aVarR0.field_lastActiveTime < aVarC.f256778d))) {
                b(str, str2);
                ((t0) t0.f344539d).g(new h(this, str, str2));
                return null;
            }
        }
        return aVarR0;
    }

    public final List g(hx2.a aVar, String str) {
        hx2.b bVar;
        ArrayList arrayList = new ArrayList();
        hx2.b bVar2 = new hx2.b();
        Matcher matcher = this.f256793h.matcher(str.trim());
        String strTrim = str.trim();
        Pattern pattern = this.f256794i;
        Matcher matcher2 = pattern.matcher(strTrim);
        if (matcher.find()) {
            Matcher matcher3 = pattern.matcher(matcher.group(0).trim());
            if (matcher3.find()) {
                bVar2.f265589f = x8.O(matcher3.group(0), 0);
            }
            bVar2.f265586c = matcher3.replaceFirst("").trim();
            bVar2.f265588e = matcher.replaceFirst("").trim();
        } else if (matcher2.find()) {
            bVar2.f265589f = x8.O(matcher2.group(0), 0);
            String strTrim2 = matcher2.replaceFirst("").trim();
            bVar2.f265588e = strTrim2;
            if (x8.K0(strTrim2) || x8.K0(bVar2.f265588e.trim())) {
                return null;
            }
        }
        if (aVar != null) {
            Matcher matcher4 = this.f256795j.matcher(bVar2.f265588e);
            if (matcher4.find()) {
                int iIndexOf = bVar2.f265588e.indexOf(matcher4.group(0));
                if (iIndexOf != -1) {
                    String strSubstring = bVar2.f265588e.substring(0, iIndexOf);
                    if (x8.K0(strSubstring) || x8.K0(strSubstring.trim())) {
                        arrayList.add(bVar2);
                    } else {
                        int i16 = 1;
                        while (true) {
                            if (i16 > aVar.N.size()) {
                                bVar = null;
                                break;
                            }
                            if (hx2.b.b(((hx2.b) aVar.N.get(Integer.valueOf(i16))).f265588e, strSubstring.trim())) {
                                bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
                                break;
                            }
                            i16++;
                        }
                        if (bVar != null) {
                            String str2 = bVar2.f265588e;
                            bVar2.f265588e = bVar.f265588e;
                            arrayList.add(bVar2);
                            String strSubstring2 = str2.substring(iIndexOf);
                            if (!x8.K0(strSubstring2) && !x8.K0(strSubstring2.trim())) {
                                h(arrayList, aVar, strSubstring2.trim());
                            }
                        } else {
                            arrayList.add(bVar2);
                        }
                    }
                } else {
                    arrayList.add(bVar2);
                }
            } else {
                arrayList.add(bVar2);
            }
        } else {
            arrayList.add(bVar2);
        }
        if (arrayList.size() == 0) {
            return null;
        }
        return arrayList;
    }

    public final void h(List list, hx2.a aVar, String str) {
        hx2.b bVar;
        if (x8.K0(str)) {
            return;
        }
        hx2.b bVar2 = new hx2.b();
        Pattern pattern = this.f256795j;
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            Matcher matcher2 = this.f256796k.matcher(matcher.group(0).trim());
            if (matcher2.find()) {
                bVar2.f265589f = x8.O(matcher2.group(0), 0);
            }
            bVar2.f265586c = matcher2.replaceFirst("").trim();
            String strTrim = matcher.replaceFirst("").trim();
            bVar2.f265588e = strTrim;
            Matcher matcher3 = pattern.matcher(strTrim);
            if (!matcher3.find()) {
                list.add(bVar2);
                return;
            }
            int iIndexOf = bVar2.f265588e.indexOf(matcher3.group(0));
            if (iIndexOf == -1) {
                list.add(bVar2);
                return;
            }
            String strSubstring = bVar2.f265588e.substring(0, iIndexOf);
            if (x8.K0(strSubstring) || x8.K0(strSubstring.trim())) {
                list.add(bVar2);
                return;
            }
            int i16 = 1;
            while (true) {
                if (i16 > aVar.N.size()) {
                    bVar = null;
                    break;
                } else {
                    if (x8.D0(((hx2.b) aVar.N.get(Integer.valueOf(i16))).f265588e, strSubstring.trim())) {
                        bVar = (hx2.b) aVar.N.get(Integer.valueOf(i16));
                        break;
                    }
                    i16++;
                }
            }
            if (bVar == null) {
                list.add(bVar2);
                return;
            }
            String str2 = bVar2.f265588e;
            bVar2.f265588e = bVar.f265588e;
            list.add(bVar2);
            String strSubstring2 = str2.substring(iIndexOf);
            if (x8.K0(strSubstring2) || x8.K0(strSubstring2.trim())) {
                return;
            }
            h(list, aVar, strSubstring2.trim());
        }
    }

    public final Pair i(String str, String[] strArr) {
        int iIndexOf;
        boolean z16;
        int length;
        int iIndexOf2;
        int length2 = str.length();
        int length3 = strArr.length - 1;
        while (true) {
            if (length3 < 0) {
                iIndexOf = 0;
                length3 = 0;
                z16 = false;
                break;
            }
            String str2 = strArr[length3];
            int length4 = length2 - str2.length();
            if (this.f256797l.matcher(str2.trim()).find()) {
                iIndexOf = str.indexOf(str2, length4);
                z16 = true;
                break;
            }
            length2 = length4 - 1;
            length3--;
        }
        if (!z16) {
            return new Pair(Boolean.FALSE, null);
        }
        hx2.a aVar = new hx2.a();
        if (iIndexOf >= 0 && iIndexOf <= str.length()) {
            int i16 = 0;
            int length5 = 0;
            while (true) {
                if (i16 >= length3) {
                    iIndexOf2 = -1;
                    break;
                }
                String str3 = strArr[i16];
                Matcher matcher = this.f256792g.matcher(str3.trim());
                if (matcher.find()) {
                    String strGroup = matcher.group(0);
                    iIndexOf2 = x8.K0(strGroup) ? str.indexOf(str3, length5) : str.indexOf(strGroup, length5);
                } else {
                    length5 = length5 + str3.length() + 1;
                    i16++;
                }
            }
            if (iIndexOf2 != 0) {
                if (iIndexOf2 == -1) {
                    aVar.H = str.substring(0, iIndexOf).trim();
                } else {
                    aVar.H = str.substring(0, iIndexOf2).trim();
                }
            }
            if (g.F(aVar.H)) {
                return new Pair(Boolean.FALSE, null);
            }
            if (iIndexOf2 >= 0 && iIndexOf2 <= iIndexOf) {
                aVar.I = str.substring(iIndexOf2, iIndexOf).trim();
            }
        }
        if (length3 >= 0 && length3 < strArr.length && (length = iIndexOf + strArr[length3].length()) > 0 && length < str.length()) {
            aVar.f265583J = str.substring(length).trim();
        }
        if (g.y(aVar.f265583J) > g.t() * 2) {
            return new Pair(Boolean.FALSE, null);
        }
        aVar.Q++;
        return new Pair(Boolean.TRUE, aVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:571:0x0456, code lost:
    
        l(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:572:0x045b, code lost:
    
        r11 = r35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:573:0x045e, code lost:
    
        r0 = new android.util.Pair(r11, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0461, code lost:
    
        r2 = nt0.kc.d() - r32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x0469, code lost:
    
        if (r2 > 1000) goto L577;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x046b, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 0, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x047b, code lost:
    
        if (r2 > 2000) goto L580;
     */
    /* JADX WARN: Code restructure failed: missing block: B:579:0x047d, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 1, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x048d, code lost:
    
        if (r2 > 3000) goto L583;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x048f, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 2, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:584:0x049f, code lost:
    
        if (r2 > 4000) goto L586;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x04a1, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 3, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:587:0x04b3, code lost:
    
        if (r2 > 5000) goto L589;
     */
    /* JADX WARN: Code restructure failed: missing block: B:588:0x04b5, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 4, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:589:0x04c3, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 5, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:590:0x04cf, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j(r34, r31, java.lang.Long.valueOf(r2), java.lang.Integer.valueOf(r12.N.size()), java.lang.Boolean.TRUE);
     */
    /* JADX WARN: Code restructure failed: missing block: B:591:0x04ea, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:592:0x04eb, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:593:0x04ec, code lost:
    
        r3 = r31;
        r4 = r34;
     */
    /* JADX WARN: Code restructure failed: missing block: B:598:0x0501, code lost:
    
        r2 = r3;
        r3 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:716:0x0849, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 0, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:718:0x0859, code lost:
    
        if (r4 <= 2000) goto L719;
     */
    /* JADX WARN: Code restructure failed: missing block: B:719:0x085b, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 1, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:721:0x086b, code lost:
    
        if (r4 <= 3000) goto L722;
     */
    /* JADX WARN: Code restructure failed: missing block: B:722:0x086d, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 2, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:724:0x087d, code lost:
    
        if (r4 <= 4000) goto L725;
     */
    /* JADX WARN: Code restructure failed: missing block: B:725:0x087f, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 3, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:727:0x0891, code lost:
    
        if (r4 <= 5000) goto L728;
     */
    /* JADX WARN: Code restructure failed: missing block: B:728:0x0893, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 4, 1, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:729:0x08a1, code lost:
    
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1174, 5, 1, false);
     */
    /* JADX WARN: Removed duplicated region for block: B:716:0x0849  */
    /* JADX WARN: Removed duplicated region for block: B:717:0x0857  */
    /* JADX WARN: Removed duplicated region for block: B:735:0x08d1  */
    /* JADX WARN: Removed duplicated region for block: B:748:0x0929  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.util.Pair j(java.lang.String r46, int r47, java.lang.String r48) {
        /*
            Method dump skipped, instructions count: 2382
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gx2.j.j(java.lang.String, int, java.lang.String):android.util.Pair");
    }

    public void k(String str, hx2.a aVar) {
        if (aVar == null || x8.K0(aVar.field_key)) {
            return;
        }
        this.f256789d.put(str + aVar.field_key, aVar);
    }

    public final void l(String str) {
        if (x8.K0(str)) {
            return;
        }
        this.f256787b.remove((i) this.f256786a.remove(d(str)));
        m();
    }

    public final void m() {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = this.f256787b.iterator();
        while (it.hasNext()) {
            i iVar = (i) it.next();
            sb6.append(iVar.f256784a);
            sb6.append(",");
            sb6.append(iVar.f256785b);
            sb6.append(";");
        }
        r4 r4VarH = r4.H("group_solitatire");
        r4VarH.getClass();
        r4VarH.putString("analyze_crash_content_num_new", sb6.toString());
    }
}
