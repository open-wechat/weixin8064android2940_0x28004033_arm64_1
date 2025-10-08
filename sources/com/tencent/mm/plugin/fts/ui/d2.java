package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.autogen.mmdata.rpt.KFContactSessionSearchLogStruct;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public final class d2 extends c0 implements is2.j {

    /* renamed from: q, reason: collision with root package name */
    public final LinkedList f129732q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f129733r;

    /* renamed from: s, reason: collision with root package name */
    public final q3 f129734s;

    /* renamed from: t, reason: collision with root package name */
    public int f129735t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f129736u;

    /* renamed from: v, reason: collision with root package name */
    public final q3 f129737v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(t0 t0Var, HashSet searchTypeSet, int i16) {
        super(t0Var);
        kotlin.jvm.internal.o.g(searchTypeSet, "searchTypeSet");
        Context contextH = h();
        kotlin.jvm.internal.o.f(contextH, "getContext(...)");
        this.f129732q = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ba(searchTypeSet, contextH, this, i16);
        this.f129734s = new q3(Looper.getMainLooper());
        this.f129735t = -1;
        this.f129737v = new c2(this, Looper.getMainLooper());
    }

    @Override // is2.j
    public void a(is2.k unit, String query, boolean z16) {
        kotlin.jvm.internal.o.g(unit, "unit");
        kotlin.jvm.internal.o.g(query, "query");
        if (query.equals(this.f129715h)) {
            s();
        }
        new b2(this, unit, query).run();
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void c() {
        super.c();
        LinkedList<is2.k> linkedList = this.f129732q;
        if (linkedList != null) {
            for (is2.k kVar : linkedList) {
                kVar.a();
                kVar.c();
            }
        }
        this.f129737v.removeMessages(1);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        LinkedList linkedList = this.f129732q;
        js2.g gVarB = null;
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext() && (gVarB = ((is2.k) it.next()).b(i16)) == null) {
            }
        }
        return gVarB;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        this.f129733r = false;
        this.f129735t = -1;
        s();
        ts2.j.f366826e = 0L;
        String str = this.f129715h;
        kotlin.jvm.internal.o.f(str, "getQuery(...)");
        ts2.j.f366825d = str;
        KFContactSessionSearchLogStruct kFContactSessionSearchLogStruct = new KFContactSessionSearchLogStruct();
        kFContactSessionSearchLogStruct.q(ts2.j.f366824c);
        kFContactSessionSearchLogStruct.f55709d = 4L;
        kFContactSessionSearchLogStruct.f55710e = ts2.j.f366823b;
        kFContactSessionSearchLogStruct.p(ts2.j.f366825d);
        kFContactSessionSearchLogStruct.f55712g = ts2.j.f366826e;
        kFContactSessionSearchLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSKefuBoxReporter", "report 29105 " + kFContactSessionSearchLogStruct.m(), null);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void g() {
        super.g();
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g ftsDataItem, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(ftsDataItem, "ftsDataItem");
        LinkedList linkedList = this.f129732q;
        if (linkedList == null) {
            return false;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            if (((is2.k) it.next()).f(view, ftsDataItem, z16)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0, android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView view, int i16) {
        kotlin.jvm.internal.o.g(view, "view");
        super.onScrollStateChanged(view, i16);
        if (i16 == 2) {
            this.f129736u = true;
            ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).g();
            ((com.tencent.mm.plugin.sns.model.i1) cw3.q0.d()).H();
        } else {
            this.f129736u = false;
            if (((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c) {
                return;
            }
            q3 q3Var = this.f129737v;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessageDelayed(1, 200L);
        }
    }

    public final void s() {
        LinkedList linkedList = this.f129732q;
        if (linkedList != null) {
            int i16 = this.f129735t + 1;
            this.f129735t = i16;
            if (i16 < linkedList.size()) {
                Object obj = linkedList.get(this.f129735t);
                kotlin.jvm.internal.o.f(obj, "get(...)");
                ((is2.k) obj).g(this.f129715h, this.f129734s, new HashSet(), 0L);
            }
        }
    }
}
