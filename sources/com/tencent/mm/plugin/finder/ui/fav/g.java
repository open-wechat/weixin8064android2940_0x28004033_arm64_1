package com.tencent.mm.plugin.finder.ui.fav;

import android.view.View;
import androidx.recyclerview.widget.c2;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.fav.ui.b3;
import com.tencent.mm.plugin.fav.ui.x2;
import com.tencent.mm.plugin.finder.assist.r7;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import vz1.o3;
import wq4.um2;

/* loaded from: classes2.dex */
public final class g extends a {

    /* renamed from: g, reason: collision with root package name */
    public final q00.h f121490g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f121491h;

    public g(q00.h hVar) {
        this.f121490g = hVar;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public boolean f() {
        return this.f121490g != null;
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void k(c2 adapter, View view, int i16, s0 holder) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        q00.h hVar = this.f121490g;
        if (hVar != null) {
            hVar.T(view, i16);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void n() {
        StringBuilder sb6 = new StringBuilder("requestInit stack=");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("FinderGlobalFavPresenter", sb6.toString(), null);
        ((x2) ((o3) n0.c(o3.class))).getClass();
        oh5.l lVarC = b3.f94946c.a().c(-1, 10);
        t((List) lVarC.f319908e, true, ((Boolean) lVarC.f319907d).booleanValue());
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void o() {
        StringBuilder sb6 = new StringBuilder("requestLoadMore stack=");
        boolean z16 = x8.f182599a;
        sb6.append(new c4());
        m2.j("FinderGlobalFavPresenter", sb6.toString(), null);
        o3 o3Var = (o3) n0.c(o3.class);
        int iH = ph5.c0.h(this.f121469d);
        ((x2) o3Var).getClass();
        oh5.l lVarC = b3.f94946c.a().c(iH, 10);
        t((List) lVarC.f319908e, false, ((Boolean) lVarC.f319907d).booleanValue());
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void r() {
    }

    @Override // com.tencent.mm.plugin.finder.ui.fav.a
    public void s() {
        this.f121469d.clear();
        this.f121491h = false;
    }

    public final void t(List data, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j("FinderGlobalFavPresenter", "updateData, data:" + data.size() + ", refresh:" + z16 + ", hasMore: " + z17, null);
        ArrayList arrayList = new ArrayList(ph5.d0.q(data, 10));
        Iterator it = data.iterator();
        while (it.hasNext()) {
            arrayList.add(r7.f97042a.c((um2) it.next()));
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(ph5.d0.q(arrayList, 10));
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            arrayList3.add(dl2.t.f214868a.p(FinderItem.Companion.a((FinderObject) it5.next(), 256)));
        }
        arrayList2.addAll(arrayList3);
        ArrayList arrayList4 = this.f121469d;
        if (z16) {
            arrayList4.clear();
        }
        int size = arrayList4.size();
        arrayList4.addAll(arrayList2);
        if (z16) {
            c2 adapter = e().d().getAdapter();
            if (adapter != null) {
                adapter.notifyDataSetChanged();
            }
        } else {
            c2 adapter2 = e().d().getAdapter();
            if (adapter2 != null) {
                adapter2.notifyItemRangeInserted(size, arrayList2.size());
            }
        }
        e().f();
        this.f121491h = z17;
        if (z16) {
            e().e().k(true);
        } else {
            e().e().f(true);
        }
        e().e().E(true ^ z17);
        if (arrayList4.isEmpty()) {
            e().k();
        }
    }
}
