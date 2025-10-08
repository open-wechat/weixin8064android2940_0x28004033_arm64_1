package a02;

import com.tencent.mm.sdk.platformtools.m2;
import gl.m3;
import ht4.i0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import lt4.d0;
import lt4.g0;
import lt4.h0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public static final b f63a = new b();

    /* renamed from: b */
    public static final i0 f64b;

    static {
        f64b = i02.e.d() ? i02.e.f265980a.c() : i02.e.f265980a.a();
    }

    public final int a(a favTagInfo) {
        o.g(favTagInfo, "favTagInfo");
        kt4.c cVar = new kt4.c(kt4.b.f294022e, String.valueOf(favTagInfo.getPrimaryKeyValue()), "MicroMsg.SDK.BaseFavTagInfo");
        cVar.f294028d = favTagInfo;
        int iA = new it4.b(favTagInfo, cVar, m3.f250890q, "MicroMsg.SDK.BaseFavTagInfo").a(f64b);
        m2.j("MicroMsg.FavTagStorage", "[delete] result = " + iA + ", id = " + favTagInfo.field_id + ", name = " + favTagInfo.field_name, null);
        return iA;
    }

    public final long b(a favTagInfo) {
        o.g(favTagInfo, "favTagInfo");
        kt4.c cVar = new kt4.c(kt4.b.f294020c, String.valueOf(favTagInfo.getPrimaryKeyValue()), "MicroMsg.SDK.BaseFavTagInfo");
        cVar.f294028d = favTagInfo;
        long jA = new it4.c(favTagInfo, true, cVar, m3.f250890q, "MicroMsg.SDK.BaseFavTagInfo").a(f64b);
        m2.j("MicroMsg.FavTagStorage", "[insert] result = " + jA + ", id = " + favTagInfo.field_id + ", name = " + favTagInfo.field_name, null);
        return jA;
    }

    public final List c() {
        lt4.i0 i0Var = m3.f250882f;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        d0 d0VarG = m3.f250882f.g(linkedList);
        d0VarG.f300465d = null;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        g0 g0VarA = d0VarG.a();
        m2.j("MicroMsg.FavTagStorage", "[queryAll] sql = " + g0VarA, null);
        return g0VarA.k(f64b, a.class);
    }

    public final ArrayList d() {
        ArrayList arrayList = new ArrayList();
        lt4.i0 i0Var = m3.f250882f;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        d0 d0VarG = m3.f250882f.g(linkedList);
        d0VarG.f300465d = null;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        g0 g0VarA = d0VarG.a();
        m2.j("MicroMsg.FavTagStorage", "[queryAll] sql = " + g0VarA, null);
        Iterator it = ((ArrayList) g0VarA.k(f64b, a.class)).iterator();
        while (it.hasNext()) {
            a aVar = (a) it.next();
            arrayList.add(aVar.field_name);
            m2.j("MicroMsg.FavTagStorage", "[queryAll] tag id = " + aVar.field_id + ", tag name = " + aVar.field_name, null);
        }
        return arrayList;
    }

    public final a e(int i16) {
        lt4.i0 i0Var = m3.f250882f;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        h0 h0VarI = m3.f250883g.i(Integer.valueOf(i16));
        d0 d0VarG = m3.f250882f.g(linkedList);
        d0VarG.f300465d = h0VarI;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        g0 g0VarA = d0VarG.a();
        m2.j("MicroMsg.FavTagStorage", "[queryById] sql = " + g0VarA + ", id = " + i16, null);
        return (a) g0VarA.o(f64b, a.class);
    }

    public final a f(String name) {
        o.g(name, "name");
        lt4.i0 i0Var = m3.f250882f;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        h0 h0VarJ = m3.f250884h.j(name);
        d0 d0VarG = m3.f250882f.g(linkedList);
        d0VarG.f300465d = h0VarJ;
        d0VarG.d(linkedList2);
        d0VarG.b(linkedList3);
        g0 g0VarA = d0VarG.a();
        m2.j("MicroMsg.FavTagStorage", "[queryByName] sql = " + g0VarA + ", name = " + name, null);
        return (a) g0VarA.o(f64b, a.class);
    }

    public final int g(a favTagInfo) {
        o.g(favTagInfo, "favTagInfo");
        kt4.c cVar = new kt4.c(kt4.b.f294021d, String.valueOf(favTagInfo.getPrimaryKeyValue()), "MicroMsg.SDK.BaseFavTagInfo");
        cVar.f294028d = favTagInfo;
        int iA = new it4.e(favTagInfo, cVar, m3.f250890q, "MicroMsg.SDK.BaseFavTagInfo").a(f64b);
        m2.j("MicroMsg.FavTagStorage", "[update] result = " + iA + ", id = " + favTagInfo.field_id + ", name = " + favTagInfo.field_name, null);
        return iA;
    }
}
