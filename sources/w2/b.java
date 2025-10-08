package w2;

import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f388465a;

    /* renamed from: b, reason: collision with root package name */
    public final List f388466b;

    /* renamed from: c, reason: collision with root package name */
    public final List f388467c;

    /* renamed from: d, reason: collision with root package name */
    public final List f388468d;

    /* renamed from: e, reason: collision with root package name */
    public final List f388469e;

    public b(int i16, int i17, kotlin.jvm.internal.i iVar) {
        this.f388465a = new StringBuilder((i17 & 1) != 0 ? 16 : i16);
        this.f388466b = new ArrayList();
        this.f388467c = new ArrayList();
        this.f388468d = new ArrayList();
        this.f388469e = new ArrayList();
    }

    public final void a(g1 style, int i16, int i17) {
        kotlin.jvm.internal.o.g(style, "style");
        ((ArrayList) this.f388466b).add(new a(style, i16, i17, null, 8, null));
    }

    public final void b(d text) {
        kotlin.jvm.internal.o.g(text, "text");
        StringBuilder sb6 = this.f388465a;
        int length = sb6.length();
        sb6.append(text.f388478d);
        List list = text.f388479e;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            c cVar = (c) list.get(i16);
            a((g1) cVar.f388472a, cVar.f388473b + length, cVar.f388474c + length);
        }
        List list2 = text.f388480f;
        int size2 = list2.size();
        for (int i17 = 0; i17 < size2; i17++) {
            c cVar2 = (c) list2.get(i17);
            p style = (p) cVar2.f388472a;
            int i18 = length + cVar2.f388473b;
            int i19 = length + cVar2.f388474c;
            kotlin.jvm.internal.o.g(style, "style");
            ((ArrayList) this.f388467c).add(new a(style, i18, i19, null, 8, null));
        }
        List list3 = text.f388481g;
        int size3 = list3.size();
        for (int i26 = 0; i26 < size3; i26++) {
            c cVar3 = (c) list3.get(i26);
            ((ArrayList) this.f388468d).add(new a(cVar3.f388472a, cVar3.f388473b + length, cVar3.f388474c + length, cVar3.f388475d));
        }
    }

    public final void c(int i16) {
        List list = this.f388469e;
        if (!(i16 < ((ArrayList) list).size())) {
            throw new IllegalStateException((i16 + " should be less than " + ((ArrayList) list).size()).toString());
        }
        while (((ArrayList) list).size() - 1 >= i16) {
            ArrayList arrayList = (ArrayList) list;
            if (!(!arrayList.isEmpty())) {
                throw new IllegalStateException("Nothing to pop.".toString());
            }
            ((a) arrayList.remove(arrayList.size() - 1)).f388461c = this.f388465a.length();
        }
    }

    public final int d(g1 style) {
        kotlin.jvm.internal.o.g(style, "style");
        a aVar = new a(style, this.f388465a.length(), 0, null, 12, null);
        ((ArrayList) this.f388469e).add(aVar);
        ((ArrayList) this.f388466b).add(aVar);
        return ((ArrayList) r9).size() - 1;
    }

    public final d e() {
        StringBuilder sb6 = this.f388465a;
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "text.toString()");
        ArrayList arrayList = (ArrayList) this.f388466b;
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        int size = arrayList.size();
        for (int i16 = 0; i16 < size; i16++) {
            arrayList2.add(((a) arrayList.get(i16)).a(sb6.length()));
        }
        ArrayList arrayList3 = (ArrayList) this.f388467c;
        ArrayList arrayList4 = new ArrayList(arrayList3.size());
        int size2 = arrayList3.size();
        for (int i17 = 0; i17 < size2; i17++) {
            arrayList4.add(((a) arrayList3.get(i17)).a(sb6.length()));
        }
        ArrayList arrayList5 = (ArrayList) this.f388468d;
        ArrayList arrayList6 = new ArrayList(arrayList5.size());
        int size3 = arrayList5.size();
        for (int i18 = 0; i18 < size3; i18++) {
            arrayList6.add(((a) arrayList5.get(i18)).a(sb6.length()));
        }
        return new d(string, arrayList2, arrayList4, arrayList6);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public b(d text) {
        this(0, 1, null);
        kotlin.jvm.internal.o.g(text, "text");
        b(text);
    }
}
