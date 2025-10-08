package com.tencent.mm.plugin.finder.search;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Iterator;
import wq4.tl2;
import wq4.ul2;

/* loaded from: classes2.dex */
public final class j5 {

    /* renamed from: a */
    public static final j5 f118298a = new j5();

    /* renamed from: b */
    public static final tl2 f118299b;

    /* renamed from: c */
    public static final HashMap f118300c;

    static {
        tl2 tl2Var = new tl2();
        f118299b = tl2Var;
        f118300c = new HashMap();
        try {
            tl2Var.parseFrom(w6.O(j9.f96811l + "ringtone-search-history.info", 0, -1));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderSearchHistoryLogic", e16, "", new Object[0]);
        }
    }

    public final void a() {
        Iterator it = f118300c.values().iterator();
        while (it.hasNext()) {
            ((c5) it.next()).update();
        }
    }

    public final void b(String query) {
        kotlin.jvm.internal.o.g(query, "query");
        ul2 ul2Var = new ul2();
        ul2Var.set(0, Long.valueOf(System.currentTimeMillis()));
        ul2Var.set(1, query);
        tl2 tl2Var = f118299b;
        int size = tl2Var.getList(0).size();
        int i16 = 0;
        while (true) {
            if (i16 >= size) {
                break;
            }
            if (kotlin.jvm.internal.o.b(((ul2) tl2Var.getList(0).get(i16)).getString(1), query)) {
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
        ((rd5.t0) rd5.t0.f344539d).g(i5.f118287d);
    }
}
