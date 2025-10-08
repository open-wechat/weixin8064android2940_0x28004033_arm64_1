package fk2;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public int f230344a;

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentHashMap f230345b = new ConcurrentHashMap();

    public final String a(Object obj) {
        return ((f3) bv4.n0.c(f3.class)).sa(obj.hashCode());
    }

    public final boolean b(int i16) {
        int i17 = this.f230344a;
        return i17 == 0 || i17 != i16;
    }

    public void c(int i16, d4 d4Var) {
        if (b(i16) || d4Var == null) {
            return;
        }
        g gVar = new g(d4Var.hashCode(), false, "feedId:" + ((f3) bv4.n0.c(f3.class)).sa(d4Var.f230251a) + "  obj:" + a(d4Var), null, 8, null);
        ConcurrentHashMap concurrentHashMap = this.f230345b;
        List arrayList = (List) concurrentHashMap.get(Integer.valueOf(i16));
        if (arrayList == null) {
            arrayList = new ArrayList();
            concurrentHashMap.put(Integer.valueOf(i16), arrayList);
        }
        arrayList.add(gVar);
    }

    public void d(int i16, d4 d4Var) {
        if (b(i16) || d4Var == null) {
            return;
        }
        ConcurrentHashMap concurrentHashMap = this.f230345b;
        Iterable arrayList = (List) concurrentHashMap.get(Integer.valueOf(i16));
        if (arrayList == null) {
            arrayList = new ArrayList();
            concurrentHashMap.put(Integer.valueOf(i16), arrayList);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((g) next).f230327a == d4Var.hashCode()) {
                arrayList2.add(next);
            }
        }
        if (!(!arrayList2.isEmpty())) {
            arrayList2 = null;
        }
        g gVar = arrayList2 != null ? (g) arrayList2.get(0) : null;
        if (gVar != null) {
            gVar.f230328b = true;
        }
    }

    public void e(sf2.j5 j5Var, String prefixLog, d4 record) {
        kotlin.jvm.internal.o.g(prefixLog, "prefixLog");
        kotlin.jvm.internal.o.g(record, "record");
        if (!b(0) && (j5Var instanceof BaseFinderFeed)) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            String strSa = ((f3) bv4.n0.c(f3.class)).sa(baseFinderFeed.getItemId());
            b32.s1 contact = baseFinderFeed.getContact();
            String str = contact != null ? contact.field_nickname : null;
            if (str == null) {
                str = "";
            }
            com.tencent.mm.sdk.platformtools.m2.j("FeedReportWatcher", prefixLog + " --- nickName:" + str + " feedId:" + strSa + "        record obj:" + a(record), null);
        }
    }
}
