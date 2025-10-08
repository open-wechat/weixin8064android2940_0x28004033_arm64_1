package dk5;

import com.tencent.midas.comm.log.util.APLogFileUtil;
import java.lang.reflect.Field;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import ph5.p0;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: c */
    public static final h f212226c = new h(null);

    /* renamed from: d */
    public static int f212227d = 1;

    /* renamed from: e */
    public static final int f212228e;

    /* renamed from: f */
    public static final int f212229f;

    /* renamed from: g */
    public static final int f212230g;

    /* renamed from: h */
    public static final int f212231h;

    /* renamed from: i */
    public static final int f212232i;

    /* renamed from: j */
    public static final int f212233j;

    /* renamed from: k */
    public static final int f212234k;

    /* renamed from: l */
    public static final int f212235l;

    /* renamed from: m */
    public static final i f212236m;

    /* renamed from: n */
    public static final i f212237n;

    /* renamed from: o */
    public static final i f212238o;

    /* renamed from: p */
    public static final i f212239p;

    /* renamed from: q */
    public static final i f212240q;

    /* renamed from: r */
    public static final List f212241r;

    /* renamed from: s */
    public static final List f212242s;

    /* renamed from: a */
    public final List f212243a;

    /* renamed from: b */
    public final int f212244b;

    static {
        g gVar;
        g gVar2;
        int i16 = f212227d;
        int i17 = i16 << 1;
        f212228e = i16;
        int i18 = i17 << 1;
        f212229f = i17;
        int i19 = i18 << 1;
        f212230g = i18;
        int i26 = i19 << 1;
        f212231h = i19;
        int i27 = i26 << 1;
        f212232i = i26;
        int i28 = i27 << 1;
        f212233j = i27;
        f212227d = i28 << 1;
        int i29 = i28 - 1;
        f212234k = i29;
        int i36 = i16 | i17 | i18;
        f212235l = i36;
        f212236m = new i(i29, null, 2, null);
        f212237n = new i(i26 | i27, null, 2, null);
        new i(i16, null, 2, null);
        new i(i17, null, 2, null);
        new i(i18, null, 2, null);
        f212238o = new i(i36, null, 2, null);
        new i(i19, null, 2, null);
        f212239p = new i(i26, null, 2, null);
        f212240q = new i(i27, null, 2, null);
        new i(i17 | i26 | i27, null, 2, null);
        Field[] fields = i.class.getFields();
        kotlin.jvm.internal.o.f(fields, "getFields(...)");
        ArrayList arrayList = new ArrayList();
        for (Field field : fields) {
            if (Modifier.isStatic(field.getModifiers())) {
                arrayList.add(field);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Field field2 = (Field) it.next();
            Object obj = field2.get(null);
            i iVar = obj instanceof i ? (i) obj : null;
            if (iVar != null) {
                String name = field2.getName();
                kotlin.jvm.internal.o.f(name, "getName(...)");
                gVar2 = new g(iVar.f212244b, name);
            } else {
                gVar2 = null;
            }
            if (gVar2 != null) {
                arrayList2.add(gVar2);
            }
        }
        f212241r = arrayList2;
        Field[] fields2 = i.class.getFields();
        kotlin.jvm.internal.o.f(fields2, "getFields(...)");
        ArrayList arrayList3 = new ArrayList();
        for (Field field3 : fields2) {
            if (Modifier.isStatic(field3.getModifiers())) {
                arrayList3.add(field3);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            if (kotlin.jvm.internal.o.b(((Field) next).getType(), Integer.TYPE)) {
                arrayList4.add(next);
            }
        }
        ArrayList arrayList5 = new ArrayList();
        Iterator it6 = arrayList4.iterator();
        while (it6.hasNext()) {
            Field field4 = (Field) it6.next();
            Object obj2 = field4.get(null);
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj2).intValue();
            if (iIntValue == ((-iIntValue) & iIntValue)) {
                String name2 = field4.getName();
                kotlin.jvm.internal.o.f(name2, "getName(...)");
                gVar = new g(iIntValue, name2);
            } else {
                gVar = null;
            }
            if (gVar != null) {
                arrayList5.add(gVar);
            }
        }
        f212242s = arrayList5;
    }

    public i(int i16, List excludes) {
        kotlin.jvm.internal.o.g(excludes, "excludes");
        this.f212243a = excludes;
        Iterator it = excludes.iterator();
        while (it.hasNext()) {
            i16 &= ~((f) it.next()).a();
        }
        this.f212244b = i16;
    }

    public final boolean a(int i16) {
        return (i16 & this.f212244b) != 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(i.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.DescriptorKindFilter");
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f212243a, iVar.f212243a) && this.f212244b == iVar.f212244b;
    }

    public int hashCode() {
        return (this.f212243a.hashCode() * 31) + this.f212244b;
    }

    public String toString() {
        Object next;
        Iterator it = f212241r.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((g) next).f212221a == this.f212244b) {
                break;
            }
        }
        g gVar = (g) next;
        String strE0 = gVar != null ? gVar.f212222b : null;
        if (strE0 == null) {
            List<g> list = f212242s;
            ArrayList arrayList = new ArrayList();
            for (g gVar2 : list) {
                String str = a(gVar2.f212221a) ? gVar2.f212222b : null;
                if (str != null) {
                    arrayList.add(str);
                }
            }
            strE0 = n0.e0(arrayList, APLogFileUtil.SEPARATOR_LOG, null, null, 0, null, null, 62, null);
        }
        return "DescriptorKindFilter(" + strE0 + ", " + this.f212243a + ')';
    }

    public /* synthetic */ i(int i16, List list, int i17, kotlin.jvm.internal.i iVar) {
        this(i16, (i17 & 2) != 0 ? p0.f327427d : list);
    }
}
