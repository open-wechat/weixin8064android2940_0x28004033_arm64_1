package oi2;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import rd5.t0;
import wq4.tl2;
import wq4.ul2;

/* loaded from: classes10.dex */
public final class g {

    /* renamed from: a */
    public static final g f319966a = new g();

    /* renamed from: b */
    public static final tl2 f319967b;

    /* renamed from: c */
    public static final HashMap f319968c;

    static {
        tl2 tl2Var = new tl2();
        f319967b = tl2Var;
        f319968c = new HashMap();
        try {
            tl2Var.parseFrom(w6.O(j9.f96811l + "order-search-history.info", 0, -1));
        } catch (Exception e16) {
            m2.n("Finder.FinderSearchHistoryLogic", e16, "", new Object[0]);
        }
    }

    public final void a() {
        Iterator it = f319968c.values().iterator();
        while (it.hasNext()) {
            ((i) ((k) it.next())).f319973b.notifyDataSetChanged();
        }
    }

    public final void b(String query) {
        o.g(query, "query");
        ul2 ul2Var = new ul2();
        ul2Var.set(0, Long.valueOf(System.currentTimeMillis()));
        ul2Var.set(1, query);
        tl2 tl2Var = f319967b;
        int size = tl2Var.getList(0).size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                break;
            }
            if (o.b(((ul2) tl2Var.getList(0).get(i16)).getString(1), query)) {
                tl2Var.getList(0).remove(i16);
                break;
            }
            i16++;
        }
        tl2Var.getList(0).addFirst(ul2Var);
        if (tl2Var.getList(0).size() > 20) {
            tl2Var.getList(0).removeLast();
        }
        a();
        ((t0) t0.f344539d).g(f.f319965d);
    }
}
