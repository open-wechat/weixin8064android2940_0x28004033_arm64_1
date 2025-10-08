package com.tencent.mm.plugin.finder.feed;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class yy implements c75.y0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f105346a;

    public yy(int i16) {
        this.f105346a = i16;
    }

    @Override // c75.y0
    public void a(RecyclerView recyclerView, c75.w0 data) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(data, "data");
        androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(to2.w1.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        to2.w1 w1Var = (to2.w1) c1VarA;
        if (this.f105346a == 4) {
            LinkedList linkedList = data.f20468g;
            ArrayList arrayList = new ArrayList();
            for (Object obj : linkedList) {
                if (((c75.x0) obj).f20472a instanceof BaseFinderFeed) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                c75.c cVar = ((c75.x0) it.next()).f20472a;
                kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.model.BaseFinderFeed");
                arrayList2.add((BaseFinderFeed) cVar);
            }
            w1Var.A3(20, arrayList2);
        }
    }
}
