package com.tencent.mm.plugin.record.ui;

import android.content.Context;
import android.os.Looper;
import android.util.SparseArray;
import android.widget.BaseAdapter;
import android.widget.ListView;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.LinkedList;
import java.util.List;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class g0 extends BaseAdapter {

    /* renamed from: f, reason: collision with root package name */
    public final Context f146171f;

    /* renamed from: g, reason: collision with root package name */
    public final q3 f146172g;

    /* renamed from: o, reason: collision with root package name */
    public ListView f146177o;

    /* renamed from: p, reason: collision with root package name */
    public final List f146178p;

    /* renamed from: q, reason: collision with root package name */
    public a f146179q;

    /* renamed from: r, reason: collision with root package name */
    public e0 f146180r;

    /* renamed from: s, reason: collision with root package name */
    public k2 f146181s;

    /* renamed from: t, reason: collision with root package name */
    public int f146182t;

    /* renamed from: u, reason: collision with root package name */
    public String f146183u;

    /* renamed from: v, reason: collision with root package name */
    public String f146184v;

    /* renamed from: w, reason: collision with root package name */
    public final Runnable f146185w;

    /* renamed from: d, reason: collision with root package name */
    public int f146169d = -1;

    /* renamed from: e, reason: collision with root package name */
    public String f146170e = "";

    /* renamed from: h, reason: collision with root package name */
    public final SparseArray f146173h = new SparseArray();

    /* renamed from: i, reason: collision with root package name */
    public boolean f146174i = false;

    /* renamed from: m, reason: collision with root package name */
    public boolean f146175m = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f146176n = false;

    public g0(Context context, e0 e0Var) {
        this.f146172g = null;
        is4.a.b(this.f146171f, 35);
        this.f146178p = new LinkedList();
        this.f146182t = 0;
        this.f146183u = "";
        this.f146184v = "";
        this.f146185w = new a0(this);
        this.f146171f = context;
        this.f146172g = new z(this, Looper.getMainLooper());
        this.f146180r = e0Var;
    }

    public void a() {
        int i16 = 0;
        while (true) {
            SparseArray sparseArray = this.f146173h;
            if (i16 >= sparseArray.size()) {
                break;
            }
            f0 f0Var = (f0) sparseArray.valueAt(i16);
            if (f0Var != null) {
                f0Var.destroy();
            }
            i16++;
        }
        e0 e0Var = this.f146180r;
        if (e0Var != null) {
            e0Var.d();
            this.f146180r = null;
        }
    }

    public abstract int c();

    @Override // android.widget.Adapter
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public zk0 getItem(int i16) {
        List list = this.f146178p;
        if (list != null && i16 >= 0 && i16 < ((LinkedList) list).size()) {
            return (zk0) ((LinkedList) list).get(i16);
        }
        return null;
    }

    public final void f(String str) {
        if (nt0.b2.H(str)) {
            return;
        }
        com.tencent.mm.modelavatar.q0 q0Var = new com.tencent.mm.modelavatar.q0();
        q0Var.f66410a = str;
        ((com.tencent.mm.feature.avatar.w) ((rt.a0) bv4.n0.c(rt.a0.class))).getClass();
        com.tencent.mm.modelavatar.b1.ma().x0(q0Var);
    }

    public abstract void g(rh3.b bVar);

    @Override // android.widget.Adapter
    public int getCount() {
        List list = this.f146178p;
        if (list == null) {
            return 0;
        }
        return ((LinkedList) list).size();
    }

    @Override // android.widget.Adapter
    public long getItemId(int i16) {
        return i16;
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getItemViewType(int i16) {
        int i17 = getItem(i16).I;
        if (i17 == 1) {
            return 0;
        }
        if (i17 == 2) {
            return 1;
        }
        if (i17 != 3) {
            return i17 != 21 ? 3 : 5;
        }
        return 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:227:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:251:0x0537  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x0584  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0637  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x0656  */
    @Override // android.widget.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public android.view.View getView(int r29, android.view.View r30, android.view.ViewGroup r31) {
        /*
            Method dump skipped, instructions count: 1806
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.record.ui.g0.getView(int, android.view.View, android.view.ViewGroup):android.view.View");
    }

    @Override // android.widget.BaseAdapter, android.widget.Adapter
    public int getViewTypeCount() {
        return 6;
    }

    public abstract void h(a aVar);

    public com.tencent.mm.plugin.record.ui.viewWrappers.m j(com.tencent.mm.plugin.record.ui.viewWrappers.m mVar) {
        return mVar;
    }
}
