package com.tencent.mm.plugin.finder.playlist;

import com.tencent.mm.plugin.finder.feed.model.z9;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import wq4.ss0;

/* loaded from: classes2.dex */
public final class f2 {

    /* renamed from: a */
    public final ArrayList f115399a = new ArrayList();

    /* renamed from: b */
    public final z9 f115400b = new z9();

    /* renamed from: c */
    public ss0 f115401c;

    public final oh5.l a(long j16, ss0 ss0Var, boolean z16) {
        b bVar;
        List list;
        Object next;
        Object next2;
        this.f115401c = ss0Var;
        if (!this.f115399a.isEmpty()) {
            this.f115399a.clear();
        }
        boolean z17 = false;
        long j17 = ss0Var != null ? ss0Var.getLong(0) : 0L;
        int integer = ss0Var != null ? ss0Var.getInteger(10) : 0;
        if (z16) {
            synchronized (c.f115366a) {
                list = (List) ((LinkedHashMap) c.f115367b).get(new a(j17, integer));
            }
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((a2) next).f115352d) {
                        break;
                    }
                }
                a2 a2Var = (a2) next;
                if (a2Var != null && a2Var.getItemId() != j16) {
                    a2Var.f115352d = false;
                }
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    if (j16 == ((a2) next2).getItemId()) {
                        break;
                    }
                }
                a2 a2Var2 = (a2) next2;
                if (a2Var2 != null) {
                    a2Var2.f115352d = true;
                }
                this.f115399a.addAll(list);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListLoader", "onAttach hit data cache, size: " + list.size(), null);
                z17 = true;
            }
            synchronized (c.f115366a) {
                bVar = (b) ((LinkedHashMap) c.f115368c).get(new a(j17, integer));
            }
        } else {
            bVar = null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPlayListLoader", "onAttach id: " + j17 + ", extra:" + bVar + ", hitCache:" + z17, null);
        if (!z17) {
            return new oh5.l(new b(null, true, true), Boolean.valueOf(z17));
        }
        kotlin.jvm.internal.o.d(bVar);
        return new oh5.l(bVar, Boolean.valueOf(z17));
    }
}
