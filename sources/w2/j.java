package w2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class j implements o {

    /* renamed from: a */
    public final d f388545a;

    /* renamed from: b */
    public final List f388546b;

    /* renamed from: c */
    public final oh5.g f388547c;

    /* renamed from: d */
    public final oh5.g f388548d;

    /* renamed from: e */
    public final List f388549e;

    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v4, types: [java.util.ArrayList] */
    public j(d dVar, o1 o1Var, List placeholders, i3.f density, b3.g fontFamilyResolver) {
        int i16;
        String strSubstring;
        int i17;
        ?? arrayList;
        int i18;
        int i19;
        d annotatedString = dVar;
        o1 style = o1Var;
        kotlin.jvm.internal.o.g(annotatedString, "annotatedString");
        kotlin.jvm.internal.o.g(style, "style");
        kotlin.jvm.internal.o.g(placeholders, "placeholders");
        kotlin.jvm.internal.o.g(density, "density");
        kotlin.jvm.internal.o.g(fontFamilyResolver, "fontFamilyResolver");
        this.f388545a = annotatedString;
        this.f388546b = placeholders;
        oh5.i iVar = oh5.i.f319905f;
        this.f388547c = oh5.h.b(iVar, new i(this));
        this.f388548d = oh5.h.b(iVar, new h(this));
        d dVar2 = e.f388484a;
        p defaultParagraphStyle = style.f388588b;
        kotlin.jvm.internal.o.g(defaultParagraphStyle, "defaultParagraphStyle");
        int length = annotatedString.f388478d.length();
        ArrayList arrayList2 = new ArrayList();
        List list = annotatedString.f388480f;
        int size = list.size();
        int i26 = 0;
        int i27 = 0;
        while (i26 < size) {
            c cVar = (c) list.get(i26);
            p pVar = (p) cVar.f388472a;
            int i28 = cVar.f388473b;
            if (i28 != i27) {
                arrayList2.add(new c(defaultParagraphStyle, i27, i28));
            }
            p pVarA = defaultParagraphStyle.a(pVar);
            int i29 = cVar.f388474c;
            arrayList2.add(new c(pVarA, i28, i29));
            i26++;
            i27 = i29;
        }
        if (i27 != length) {
            arrayList2.add(new c(defaultParagraphStyle, i27, length));
        }
        if (arrayList2.isEmpty()) {
            i16 = 0;
            arrayList2.add(new c(defaultParagraphStyle, 0, 0));
        } else {
            i16 = 0;
        }
        ArrayList arrayList3 = new ArrayList(arrayList2.size());
        int size2 = arrayList2.size();
        int i36 = i16;
        while (i36 < size2) {
            c cVar2 = (c) arrayList2.get(i36);
            int i37 = cVar2.f388473b;
            String str = annotatedString.f388478d;
            int i38 = cVar2.f388474c;
            if (i37 != i38) {
                strSubstring = str.substring(i37, i38);
                kotlin.jvm.internal.o.f(strSubstring, "this as java.lang.String\u2026ing(startIndex, endIndex)");
            } else {
                strSubstring = "";
            }
            ph5.p0 paragraphStyles = ph5.p0.f327427d;
            if (i37 == i38) {
                i17 = i36;
                i18 = size2;
                arrayList = paragraphStyles;
            } else {
                i17 = i36;
                arrayList = annotatedString.f388479e;
                if (i37 != 0 || i38 < str.length()) {
                    ArrayList arrayList4 = new ArrayList(arrayList.size());
                    int size3 = arrayList.size();
                    i18 = size2;
                    int i39 = 0;
                    List list2 = arrayList;
                    while (i39 < size3) {
                        int i46 = size3;
                        Object obj = list2.get(i39);
                        List list3 = list2;
                        c cVar3 = (c) obj;
                        if (e.b(i37, i38, cVar3.f388473b, cVar3.f388474c)) {
                            arrayList4.add(obj);
                        }
                        i39++;
                        size3 = i46;
                        list2 = list3;
                    }
                    arrayList = new ArrayList(arrayList4.size());
                    int size4 = arrayList4.size();
                    int i47 = 0;
                    while (i47 < size4) {
                        c cVar4 = (c) arrayList4.get(i47);
                        arrayList.add(new c(cVar4.f388472a, ji5.p.f(cVar4.f388473b, i37, i38) - i37, ji5.p.f(cVar4.f388474c, i37, i38) - i37));
                        i47++;
                        size4 = size4;
                        arrayList4 = arrayList4;
                    }
                } else {
                    i18 = size2;
                }
            }
            ph5.p0 spanStyles = arrayList;
            spanStyles = (4 & 2) != 0 ? paragraphStyles : spanStyles;
            paragraphStyles = (4 & 4) == 0 ? null : paragraphStyles;
            kotlin.jvm.internal.o.g(spanStyles, "spanStyles");
            kotlin.jvm.internal.o.g(paragraphStyles, "paragraphStyles");
            int i48 = -1;
            int i49 = 0;
            while (i49 < 0) {
                c cVar5 = (c) paragraphStyles.get(i49);
                if (!(cVar5.f388473b >= i48)) {
                    throw new IllegalArgumentException("ParagraphStyle should not overlap".toString());
                }
                int length2 = strSubstring.length();
                int i56 = cVar5.f388474c;
                if (!(i56 <= length2)) {
                    throw new IllegalArgumentException(("ParagraphStyle range [" + cVar5.f388473b + ", " + i56 + ") is out of boundary").toString());
                }
                i49++;
                i48 = i56;
            }
            p pVar2 = (p) cVar2.f388472a;
            o1 o1Var2 = new o1(style.f388587a, defaultParagraphStyle.a(pVar2.f388591b == null ? new p(pVar2.f388590a, defaultParagraphStyle.f388591b, pVar2.f388592c, pVar2.f388593d, pVar2.f388594e, pVar2.f388595f, null) : pVar2));
            List list4 = this.f388546b;
            ArrayList arrayList5 = new ArrayList(list4.size());
            int size5 = list4.size();
            int i57 = 0;
            while (true) {
                i19 = cVar2.f388473b;
                if (i57 >= size5) {
                    break;
                }
                Object obj2 = list4.get(i57);
                List list5 = list4;
                c cVar6 = (c) obj2;
                p pVar3 = defaultParagraphStyle;
                if (e.b(i19, i38, cVar6.f388473b, cVar6.f388474c)) {
                    arrayList5.add(obj2);
                }
                i57++;
                list4 = list5;
                defaultParagraphStyle = pVar3;
            }
            p pVar4 = defaultParagraphStyle;
            ArrayList arrayList6 = new ArrayList(arrayList5.size());
            int i58 = 0;
            for (int size6 = arrayList5.size(); i58 < size6; size6 = size6) {
                c cVar7 = (c) arrayList5.get(i58);
                int i59 = cVar7.f388473b;
                int i66 = cVar7.f388474c;
                if (!(i19 <= i59 && i66 <= i38)) {
                    throw new IllegalArgumentException("placeholder can not overlap with paragraph.".toString());
                }
                arrayList6.add(new c(cVar7.f388472a, i59 - i19, i66 - i19));
                i58++;
            }
            arrayList3.add(new n(new e3.e(strSubstring, o1Var2, spanStyles, arrayList6, fontFamilyResolver, density), i19, i38));
            i36 = i17 + 1;
            annotatedString = dVar;
            style = o1Var;
            size2 = i18;
            defaultParagraphStyle = pVar4;
        }
        this.f388549e = arrayList3;
    }

    @Override // w2.o
    public boolean a() {
        ArrayList arrayList = (ArrayList) this.f388549e;
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            if (((n) arrayList.get(i16)).f388581a.a()) {
                return true;
            }
        }
        return false;
    }

    @Override // w2.o
    public float b() {
        return ((Number) this.f388547c.getValue()).floatValue();
    }

    @Override // w2.o
    public float c() {
        return ((Number) this.f388548d.getValue()).floatValue();
    }
}
