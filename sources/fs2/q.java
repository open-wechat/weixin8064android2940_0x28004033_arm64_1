package fs2;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.c0;
import iw1.e0;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* loaded from: classes9.dex */
public class q {

    /* renamed from: f */
    public static final m f233098f = new l();

    /* renamed from: a */
    public String f233099a;

    /* renamed from: b */
    public String f233100b;

    /* renamed from: c */
    public String[] f233101c;

    /* renamed from: d */
    public String[] f233102d;

    /* renamed from: e */
    public final List f233103e = new ArrayList();

    public static q b(String str, boolean z16) {
        return c(str, z16, f233098f);
    }

    public static q c(String str, boolean z16, m mVar) {
        char c16;
        boolean z17;
        int i16 = 0;
        if (!((oy1.e) ((e0) n0.c(e0.class))).Na(c0.clicfg_android_global_search_enable_more_split_char, true)) {
            q qVar = new q();
            qVar.f233099a = str != null ? str : "";
            String strTrim = es2.s.c(str.toLowerCase()).replaceAll("['*\":&\\-.]", " ").trim();
            qVar.f233100b = strTrim;
            qVar.f233101c = mVar.b(strTrim);
            qVar.f233102d = mVar.a(qVar.f233100b, 2);
            String[] strArr = qVar.f233101c;
            int length = strArr.length;
            while (i16 < length) {
                ((ArrayList) qVar.f233103e).add(e(strArr[i16], z16));
                i16++;
            }
            return qVar;
        }
        q qVar2 = new q();
        String str2 = str == null ? "" : str;
        qVar2.f233099a = str2;
        if (str2.equals("")) {
            qVar2.f233100b = "";
            qVar2.f233101c = new String[0];
            qVar2.f233102d = new String[0];
            return qVar2;
        }
        boolean zMatches = qVar2.f233099a.matches("^['\\*\":&\\\\\\-\\.;\uff1b,\uff0c\u3001 ]+$");
        List list = qVar2.f233103e;
        if (zMatches) {
            String strTrim2 = qVar2.f233099a.trim();
            qVar2.f233100b = strTrim2;
            qVar2.f233101c = mVar.b(strTrim2);
            qVar2.f233102d = mVar.a(qVar2.f233100b, 2);
            String[] strArr2 = qVar2.f233101c;
            int length2 = strArr2.length;
            while (i16 < length2) {
                ((ArrayList) list).add(e(strArr2[i16], z16));
                i16++;
            }
            return qVar2;
        }
        String str3 = qVar2.f233099a;
        int i17 = 0;
        while (true) {
            c16 = ' ';
            if (i17 >= str3.length()) {
                z17 = false;
                break;
            }
            if (str3.charAt(i17) == ' ') {
                z17 = true;
                break;
            }
            i17++;
        }
        if (!z17) {
            String strTrim3 = es2.s.c(str.toLowerCase()).replaceAll("['*\":&\\-.;\uff1b,\uff0c\u3001]", " ").trim();
            qVar2.f233100b = strTrim3;
            String[] strArrB = mVar.b(strTrim3);
            qVar2.f233101c = strArrB;
            qVar2.f233102d = new String[0];
            int length3 = strArrB.length;
            while (i16 < length3) {
                ((ArrayList) list).add(e(strArrB[i16], z16));
                i16++;
            }
            return qVar2;
        }
        if (!Pattern.compile("['\\*\":&\\\\\\-\\.;\uff1b,\uff0c\u3001]").matcher(qVar2.f233099a).find()) {
            String strTrim4 = qVar2.f233099a.trim();
            qVar2.f233100b = strTrim4;
            qVar2.f233101c = mVar.b(strTrim4);
            qVar2.f233102d = mVar.a(qVar2.f233100b, 2);
            String[] strArr3 = qVar2.f233101c;
            int length4 = strArr3.length;
            while (i16 < length4) {
                ((ArrayList) list).add(e(strArr3[i16], z16));
                i16++;
            }
            return qVar2;
        }
        String str4 = qVar2.f233099a;
        StringBuilder sb6 = new StringBuilder(str4.length());
        int i18 = 0;
        char c17 = 0;
        while (i18 < str4.length()) {
            if (str4.charAt(i18) == c16) {
                if (c17 != 1) {
                    sb6.append(c16);
                    c17 = 1;
                }
            } else if ("'*\":&\\-.;\uff1b,\uff0c\u3001".indexOf(str4.charAt(i18)) == -1) {
                sb6.append(str4.charAt(i18));
                c17 = 0;
            } else if (c17 != 2) {
                sb6.append(',');
                c17 = 2;
            }
            i18++;
            c16 = ' ';
        }
        String string = sb6.toString();
        int i19 = 0;
        while (true) {
            if (i19 >= string.length()) {
                i19 = 0;
                break;
            }
            if ("'*\":&\\-.;\uff1b,\uff0c\u3001 ".indexOf(string.charAt(i19)) != -1) {
                break;
            }
            i19++;
        }
        if ("'*\":&\\-.;\uff1b,\uff0c\u3001 ".indexOf(string.charAt(i19 + 1)) != -1) {
            String strTrim5 = es2.s.c(str.toLowerCase()).replaceAll("['*\":&\\-.;\uff1b,\uff0c\u3001]", " ").trim();
            qVar2.f233100b = strTrim5;
            String[] strArrB2 = mVar.b(strTrim5);
            qVar2.f233101c = strArrB2;
            qVar2.f233102d = new String[0];
            int length5 = strArrB2.length;
            while (i16 < length5) {
                ((ArrayList) list).add(e(strArrB2[i16], z16));
                i16++;
            }
            return qVar2;
        }
        String strTrim6 = es2.s.c(str.toLowerCase()).replaceAll("['*\":&\\-.;\uff1b,\uff0c\u3001]", " ").trim();
        qVar2.f233100b = strTrim6;
        qVar2.f233101c = mVar.b(strTrim6);
        qVar2.f233102d = mVar.a(qVar2.f233099a, 2);
        String[] strArr4 = qVar2.f233101c;
        int length6 = strArr4.length;
        while (i16 < length6) {
            ((ArrayList) list).add(e(strArr4[i16], z16));
            i16++;
        }
        return qVar2;
    }

    public static q d(List list) {
        q qVar = new q();
        qVar.f233099a = "";
        qVar.f233100b = "";
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String[] strArrSplit = ((String) it.next()).split(",");
            o oVar = new o();
            for (String str : strArrSplit) {
                n nVar = new n();
                nVar.f233090a = p.OTHER;
                nVar.f233091b = str;
                ((ArrayList) oVar.f233093a).add(nVar);
            }
            ((ArrayList) qVar.f233103e).add(oVar);
        }
        return qVar;
    }

    public static o e(String str, boolean z16) {
        boolean z17;
        gs2.a aVar;
        if (z16) {
            for (int i16 = 0; i16 < str.length(); i16++) {
                if (!es2.s.b(str.charAt(i16))) {
                    z17 = false;
                    break;
                }
            }
            z17 = z16;
        } else {
            z17 = z16;
        }
        o oVar = new o();
        p pVar = p.OTHER;
        List list = oVar.f233093a;
        if (z17) {
            gs2.b bVar = es2.s.f223701j;
            bVar.getClass();
            ArrayList arrayList = new ArrayList();
            char[] charArray = str.toLowerCase().toCharArray();
            int i17 = 0;
            while (true) {
                if (i17 >= charArray.length) {
                    break;
                }
                char c16 = charArray[i17];
                if (bVar.f255593b.f255594a[c16 - 'a'] == null) {
                    arrayList.clear();
                    break;
                }
                arrayList.add(String.valueOf(c16));
                i17++;
            }
            if (arrayList.size() > 0) {
                n nVar = new n();
                nVar.f233090a = p.ShortPY;
                nVar.f233091b = x8.c1(arrayList, "\u200b");
                nVar.f233092c = arrayList;
                ((ArrayList) list).add(nVar);
            }
            gs2.b bVar2 = es2.s.f223701j;
            bVar2.getClass();
            ArrayDeque arrayDeque = new ArrayDeque();
            arrayDeque.offer(new gs2.a(0, 0, null));
            char[] charArray2 = str.toLowerCase().toCharArray();
            ArrayList arrayList2 = new ArrayList();
            while (!arrayDeque.isEmpty() && (aVar = (gs2.a) arrayDeque.poll()) != null) {
                int i18 = aVar.f255588b;
                gs2.c cVar = bVar2.f255593b;
                for (int i19 = i18; i19 < charArray2.length; i19++) {
                    cVar = cVar.f255594a[charArray2[i19] - 'a'];
                    if (cVar == null) {
                        break;
                    }
                    if (cVar.f255595b || i19 == charArray2.length - 1) {
                        if (aVar.f255590d == null) {
                            aVar.f255590d = new ArrayList();
                        }
                        int i26 = i19 + 1;
                        gs2.a aVar2 = new gs2.a(i18, i26, aVar);
                        ((ArrayList) aVar.f255590d).add(aVar2);
                        if (i26 == charArray2.length) {
                            aVar2.f255591e = true;
                        }
                        arrayDeque.offer(aVar2);
                    }
                }
                if (aVar.f255591e) {
                    ArrayList arrayList3 = new ArrayList();
                    while (aVar != null) {
                        int i27 = aVar.f255588b;
                        int i28 = aVar.f255587a;
                        if (i27 > i28) {
                            arrayList3.add(str.substring(i28, i27));
                        }
                        aVar = aVar.f255589c;
                    }
                    Collections.reverse(arrayList3);
                    arrayList2.add(arrayList3);
                }
            }
            if (arrayList2.size() > 0) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    List list2 = (List) it.next();
                    if (list2.size() > 0) {
                        n nVar2 = new n();
                        nVar2.f233090a = p.FullPY;
                        nVar2.f233091b = x8.c1(list2, "\u200b");
                        nVar2.f233092c = list2;
                        ((ArrayList) list).add(nVar2);
                    }
                }
            }
            n nVar3 = new n();
            nVar3.f233090a = pVar;
            nVar3.f233091b = str;
            ((ArrayList) list).add(nVar3);
        } else {
            n nVar4 = new n();
            nVar4.f233090a = pVar;
            nVar4.f233091b = str;
            ((ArrayList) list).add(nVar4);
        }
        return oVar;
    }

    public boolean a() {
        return x8.K0(this.f233099a.trim()) || x8.K0(this.f233100b.trim());
    }

    public String f() {
        StringBuffer stringBuffer = new StringBuffer();
        int i16 = 0;
        while (true) {
            List list = this.f233103e;
            if (i16 >= ((ArrayList) list).size()) {
                return stringBuffer.toString();
            }
            stringBuffer.append("(");
            stringBuffer.append(((o) ((ArrayList) list).get(i16)).a());
            stringBuffer.append(")");
            if (i16 != ((ArrayList) list).size() - 1) {
                stringBuffer.append(" AND ");
            }
            i16++;
        }
    }
}
