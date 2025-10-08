package rj5;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.b1;
import ph5.c0;
import ph5.d0;
import ph5.n0;
import ph5.u0;
import ph5.v0;
import ph5.w0;

/* loaded from: classes12.dex */
public abstract class i implements pj5.g {

    /* renamed from: d, reason: collision with root package name */
    public static final List f346670d;

    /* renamed from: a, reason: collision with root package name */
    public final String[] f346671a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f346672b;

    /* renamed from: c, reason: collision with root package name */
    public final List f346673c;

    static {
        String strE0 = n0.e0(c0.i('k', 'o', 't', 'l', 'i', 'n'), "", null, null, 0, null, null, 62, null);
        List listI = c0.i(strE0.concat("/Any"), strE0.concat("/Nothing"), strE0.concat("/Unit"), strE0.concat("/Throwable"), strE0.concat("/Number"), strE0.concat("/Byte"), strE0.concat("/Double"), strE0.concat("/Float"), strE0.concat("/Int"), strE0.concat("/Long"), strE0.concat("/Short"), strE0.concat("/Boolean"), strE0.concat("/Char"), strE0.concat("/CharSequence"), strE0.concat("/String"), strE0.concat("/Comparable"), strE0.concat("/Enum"), strE0.concat("/Array"), strE0.concat("/ByteArray"), strE0.concat("/DoubleArray"), strE0.concat("/FloatArray"), strE0.concat("/IntArray"), strE0.concat("/LongArray"), strE0.concat("/ShortArray"), strE0.concat("/BooleanArray"), strE0.concat("/CharArray"), strE0.concat("/Cloneable"), strE0.concat("/Annotation"), strE0.concat("/collections/Iterable"), strE0.concat("/collections/MutableIterable"), strE0.concat("/collections/Collection"), strE0.concat("/collections/MutableCollection"), strE0.concat("/collections/List"), strE0.concat("/collections/MutableList"), strE0.concat("/collections/Set"), strE0.concat("/collections/MutableSet"), strE0.concat("/collections/Map"), strE0.concat("/collections/MutableMap"), strE0.concat("/collections/Map.Entry"), strE0.concat("/collections/MutableMap.MutableEntry"), strE0.concat("/collections/Iterator"), strE0.concat("/collections/MutableIterator"), strE0.concat("/collections/ListIterator"), strE0.concat("/collections/MutableListIterator"));
        f346670d = listI;
        Iterable iterableW0 = n0.W0(listI);
        int iC = b1.c(d0.q(iterableW0, 10));
        if (iC < 16) {
            iC = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
        Iterator it = ((v0) iterableW0).iterator();
        while (true) {
            w0 w0Var = (w0) it;
            if (!w0Var.hasNext()) {
                return;
            }
            u0 u0Var = (u0) w0Var.next();
            linkedHashMap.put((String) u0Var.f327447b, Integer.valueOf(u0Var.f327446a));
        }
    }

    public i(String[] strings, Set localNameIndices, List records) {
        o.g(strings, "strings");
        o.g(localNameIndices, "localNameIndices");
        o.g(records, "records");
        this.f346671a = strings;
        this.f346672b = localNameIndices;
        this.f346673c = records;
    }

    @Override // pj5.g
    public String a(int i16) {
        return getString(i16);
    }

    @Override // pj5.g
    public boolean b(int i16) {
        return this.f346672b.contains(Integer.valueOf(i16));
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    @Override // pj5.g
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String getString(int r15) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rj5.i.getString(int):java.lang.String");
    }
}
