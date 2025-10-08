package j7;

import gl.d4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* loaded from: classes14.dex */
public class x {

    /* renamed from: a, reason: collision with root package name */
    public final h f278030a;

    /* renamed from: b, reason: collision with root package name */
    public final w f278031b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f278032c = false;

    public x(h hVar, w wVar) {
        this.f278030a = null;
        this.f278031b = null;
        this.f278030a = hVar;
        this.f278031b = wVar;
    }

    public static int a(List list, int i16, y1 y1Var) {
        int i17 = 0;
        if (i16 < 0) {
            return 0;
        }
        Object obj = list.get(i16);
        w1 w1Var = y1Var.f277729b;
        if (obj != w1Var) {
            return -1;
        }
        Iterator it = w1Var.f().iterator();
        while (it.hasNext()) {
            if (((a2) it.next()) == y1Var) {
                return i17;
            }
            i17++;
        }
        return -1;
    }

    public static List c(f fVar) {
        ArrayList arrayList = new ArrayList();
        while (!fVar.f()) {
            String strSubstring = null;
            if (!fVar.f()) {
                int i16 = fVar.f277914b;
                String str = fVar.f277913a;
                char cCharAt = str.charAt(i16);
                if ((cCharAt < 'A' || cCharAt > 'Z') && (cCharAt < 'a' || cCharAt > 'z')) {
                    fVar.f277914b = i16;
                } else {
                    int iA = fVar.a();
                    while (true) {
                        if ((iA < 65 || iA > 90) && (iA < 97 || iA > 122)) {
                            break;
                        }
                        iA = fVar.a();
                    }
                    strSubstring = str.substring(i16, fVar.f277914b);
                }
            }
            if (strSubstring == null) {
                break;
            }
            try {
                arrayList.add(h.valueOf(strSubstring));
            } catch (IllegalArgumentException unused) {
            }
            if (!fVar.p()) {
                break;
            }
        }
        return arrayList;
    }

    public static boolean f(s sVar, u uVar, int i16, List list, int i17, y1 y1Var) {
        v vVar = (v) ((ArrayList) uVar.f277983a).get(i16);
        if (!i(sVar, vVar, list, i17, y1Var)) {
            return false;
        }
        g gVar = g.DESCENDANT;
        g gVar2 = vVar.f277994a;
        if (gVar2 == gVar) {
            if (i16 == 0) {
                return true;
            }
            while (i17 >= 0) {
                if (h(sVar, uVar, i16 - 1, list, i17)) {
                    return true;
                }
                i17--;
            }
            return false;
        }
        if (gVar2 == g.CHILD) {
            return h(sVar, uVar, i16 - 1, list, i17);
        }
        int iA = a(list, i17, y1Var);
        if (iA <= 0) {
            return false;
        }
        return f(sVar, uVar, i16 - 1, list, i17, (y1) y1Var.f277729b.f().get(iA - 1));
    }

    public static boolean g(s sVar, u uVar, y1 y1Var) {
        ArrayList arrayList = new ArrayList();
        Object obj = y1Var.f277729b;
        while (true) {
            if (obj == null) {
                break;
            }
            arrayList.add(0, obj);
            obj = ((a2) obj).f277729b;
        }
        int size = arrayList.size() - 1;
        List list = uVar.f277983a;
        if ((list == null ? 0 : ((ArrayList) list).size()) == 1) {
            return i(sVar, (v) ((ArrayList) uVar.f277983a).get(0), arrayList, size, y1Var);
        }
        return f(sVar, uVar, (uVar.f277983a != null ? ((ArrayList) r0).size() : 0) - 1, arrayList, size, y1Var);
    }

    public static boolean h(s sVar, u uVar, int i16, List list, int i17) {
        v vVar = (v) ((ArrayList) uVar.f277983a).get(i16);
        y1 y1Var = (y1) list.get(i17);
        if (!i(sVar, vVar, list, i17, y1Var)) {
            return false;
        }
        g gVar = g.DESCENDANT;
        g gVar2 = vVar.f277994a;
        if (gVar2 == gVar) {
            if (i16 == 0) {
                return true;
            }
            while (i17 > 0) {
                i17--;
                if (h(sVar, uVar, i16 - 1, list, i17)) {
                    return true;
                }
            }
            return false;
        }
        if (gVar2 == g.CHILD) {
            return h(sVar, uVar, i16 - 1, list, i17 - 1);
        }
        int iA = a(list, i17, y1Var);
        if (iA <= 0) {
            return false;
        }
        return f(sVar, uVar, i16 - 1, list, i17, (y1) y1Var.f277729b.f().get(iA - 1));
    }

    public static boolean i(s sVar, v vVar, List list, int i16, y1 y1Var) {
        List list2;
        String str = vVar.f277995b;
        if (str != null && !str.equals(y1Var.o().toLowerCase(Locale.US))) {
            return false;
        }
        List list3 = vVar.f277996c;
        if (list3 != null) {
            Iterator it = ((ArrayList) list3).iterator();
            while (it.hasNext()) {
                c cVar = (c) it.next();
                String str2 = cVar.f277745a;
                str2.getClass();
                boolean zEquals = str2.equals(d4.COL_ID);
                String str3 = cVar.f277747c;
                if (zEquals) {
                    if (!str3.equals(y1Var.f278041c)) {
                        return false;
                    }
                } else if (!str2.equals("class") || (list2 = y1Var.f278045g) == null || !list2.contains(str3)) {
                    return false;
                }
            }
        }
        List list4 = vVar.f277997d;
        if (list4 == null) {
            return true;
        }
        Iterator it5 = ((ArrayList) list4).iterator();
        while (it5.hasNext()) {
            if (!((i) it5.next()).a(sVar, y1Var)) {
                return false;
            }
        }
        return true;
    }

    public final void b(t tVar, f fVar) throws a {
        int iIntValue;
        int iR;
        boolean z16;
        String strT = fVar.t();
        fVar.q();
        if (strT == null) {
            throw new a("Invalid '@' rule");
        }
        int i16 = 0;
        if (!this.f278032c && strT.equals("media")) {
            List listC = c(fVar);
            if (!fVar.d('{')) {
                throw new a("Invalid @media rule: missing rule set");
            }
            fVar.q();
            Iterator it = ((ArrayList) listC).iterator();
            while (it.hasNext()) {
                h hVar = (h) it.next();
                if (hVar == h.all || hVar == this.f278030a) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
            if (z16) {
                this.f278032c = true;
                tVar.b(e(fVar));
                this.f278032c = false;
            } else {
                e(fVar);
            }
            if (!fVar.f() && !fVar.d('}')) {
                throw new a("Invalid @media rule: expected '}' at end of rule set");
            }
        } else if (this.f278032c || !strT.equals("import")) {
            String.format("Ignoring @%s rule", strT);
            while (!fVar.f() && ((iIntValue = fVar.h().intValue()) != 59 || i16 != 0)) {
                if (iIntValue != 123) {
                    if (iIntValue == 125 && i16 > 0 && i16 - 1 == 0) {
                        break;
                    }
                } else {
                    i16++;
                }
            }
        } else {
            String strS = null;
            if (!fVar.f()) {
                int i17 = fVar.f277914b;
                if (fVar.e("url(")) {
                    fVar.q();
                    String strS2 = fVar.s();
                    if (strS2 == null) {
                        StringBuilder sb6 = new StringBuilder();
                        while (!fVar.f()) {
                            int i18 = fVar.f277914b;
                            String str = fVar.f277913a;
                            char cCharAt = str.charAt(i18);
                            if (cCharAt == '\'' || cCharAt == '\"' || cCharAt == '(' || cCharAt == ')' || fVar.g(cCharAt) || Character.isISOControl((int) cCharAt)) {
                                break;
                            }
                            fVar.f277914b++;
                            if (cCharAt == '\\') {
                                if (!fVar.f()) {
                                    int i19 = fVar.f277914b;
                                    fVar.f277914b = i19 + 1;
                                    cCharAt = str.charAt(i19);
                                    if (cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\f') {
                                        int iR2 = fVar.r(cCharAt);
                                        if (iR2 != -1) {
                                            for (int i26 = 1; i26 <= 5 && !fVar.f() && (iR = fVar.r(str.charAt(fVar.f277914b))) != -1; i26++) {
                                                fVar.f277914b++;
                                                iR2 = (iR2 * 16) + iR;
                                            }
                                            sb6.append((char) iR2);
                                        }
                                    }
                                }
                            }
                            sb6.append(cCharAt);
                        }
                        strS2 = sb6.length() == 0 ? null : sb6.toString();
                    }
                    if (strS2 == null) {
                        fVar.f277914b = i17;
                    } else {
                        fVar.q();
                        if (fVar.f() || fVar.e(")")) {
                            strS = strS2;
                        } else {
                            fVar.f277914b = i17;
                        }
                    }
                }
            }
            if (strS == null) {
                strS = fVar.s();
            }
            if (strS == null) {
                throw new a("Invalid @import rule: expected string or url()");
            }
            fVar.q();
            c(fVar);
            if (!fVar.f() && !fVar.d(';')) {
                throw new a("Invalid @media rule: expected '}' at end of rule set");
            }
        }
        fVar.q();
    }

    public final boolean d(t tVar, f fVar) throws a {
        List listV = fVar.v();
        if (listV == null) {
            return false;
        }
        ArrayList arrayList = (ArrayList) listV;
        if (arrayList.isEmpty()) {
            return false;
        }
        if (!fVar.d('{')) {
            throw new a("Malformed rule block: expected '{'");
        }
        fVar.q();
        r1 r1Var = new r1();
        do {
            String strT = fVar.t();
            fVar.q();
            if (!fVar.d(':')) {
                throw new a("Expected ':'");
            }
            fVar.q();
            String strU = fVar.u();
            if (strU == null) {
                throw new a("Expected property value");
            }
            fVar.q();
            if (fVar.d('!')) {
                fVar.q();
                if (!fVar.e("important")) {
                    throw new a("Malformed rule set: found unexpected '!'");
                }
                fVar.q();
            }
            fVar.d(';');
            r3.H(r1Var, strT, strU);
            fVar.q();
            if (fVar.f()) {
                break;
            }
        } while (!fVar.d('}'));
        fVar.q();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            tVar.a(new r((u) it.next(), r1Var, this.f278031b));
        }
        return true;
    }

    public final t e(f fVar) {
        t tVar = new t();
        while (!fVar.f()) {
            try {
                if (!fVar.e("<!--") && !fVar.e("-->")) {
                    if (!fVar.d('@')) {
                        if (!d(tVar, fVar)) {
                            break;
                        }
                    } else {
                        b(tVar, fVar);
                    }
                }
            } catch (a e16) {
                e16.getMessage();
            }
        }
        return tVar;
    }
}
