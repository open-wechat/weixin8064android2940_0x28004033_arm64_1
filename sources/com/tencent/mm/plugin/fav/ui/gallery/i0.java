package com.tencent.mm.plugin.fav.ui.gallery;

import android.app.Activity;
import android.app.ProgressDialog;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.hardcoder.WXHardCoderJNI;
import com.tencent.mm.plugin.fav.ui.fa;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import vz1.g4;
import wq4.vl0;

/* loaded from: classes13.dex */
public class i0 implements h1, t0 {

    /* renamed from: a */
    public g1 f95374a;

    /* renamed from: b */
    public RecyclerView f95375b;

    /* renamed from: c */
    public a12.j f95376c;

    /* renamed from: d */
    public TextView f95377d;

    /* renamed from: e */
    public TextView f95378e;

    /* renamed from: f */
    public ImageButton f95379f;

    /* renamed from: g */
    public ImageButton f95380g;

    /* renamed from: h */
    public ProgressDialog f95381h;

    /* renamed from: i */
    public boolean f95382i;

    /* renamed from: k */
    public int f95384k;

    /* renamed from: l */
    public final Activity f95385l;

    /* renamed from: m */
    public final View f95386m;

    /* renamed from: n */
    public vl0 f95387n;

    /* renamed from: o */
    public h0 f95388o;

    /* renamed from: p */
    public long f95389p;

    /* renamed from: s */
    public final List f95392s;

    /* renamed from: j */
    public int f95383j = -1;

    /* renamed from: q */
    public long f95390q = 0;

    /* renamed from: r */
    public long f95391r = 0;

    public i0(Activity activity, View view, fa faVar) {
        this.f95382i = false;
        d0 d0Var = new d0(this);
        e0 e0Var = new e0(this);
        this.f95392s = new ArrayList();
        this.f95385l = activity;
        this.f95386m = view;
        this.f95382i = true;
        r1 r1Var = new r1(activity);
        r1Var.f95440a = this;
        this.f95374a = r1Var;
        r1Var.f95445f = this;
        ArrayList arrayList = l0.f95401a.f95409c;
        arrayList.remove(r1Var);
        arrayList.add(r1Var);
        vl0 vl0Var = new vl0();
        this.f95387n = vl0Var;
        vl0Var.f412605d = 2;
        vl0Var.f412606e = 2;
        vl0Var.f412607f = 0;
        vl0Var.f412608g = "";
        vl0Var.f412609h = "";
        vl0Var.f412610i = "";
        this.f95377d = (TextView) view.findViewById(R.id.rq);
        this.f95378e = (TextView) view.findViewById(R.id.mf6);
        this.f95375b = (RecyclerView) view.findViewById(R.id.h0u);
        this.f95379f = (ImageButton) view.findViewById(R.id.h0l);
        this.f95380g = (ImageButton) view.findViewById(R.id.h0k);
        this.f95375b.setLayoutManager(((r1) this.f95374a).c(activity));
        RecyclerView recyclerView = this.f95375b;
        r1 r1Var2 = (r1) this.f95374a;
        r1Var2.getClass();
        recyclerView.N(new k1(r1Var2, activity));
        RecyclerView recyclerView2 = this.f95375b;
        r1 r1Var3 = (r1) this.f95374a;
        f1 f1Var = new f1(r1Var3.f95442c, r1Var3.f95441b, 4, r1Var3.f95440a, faVar, new l1(r1Var3));
        r1Var3.f95443d = f1Var;
        f1Var.f95361i = new m1(r1Var3);
        f1Var.f95362m = r1Var3.f95445f;
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().C1(r1Var3.f95443d.f95366q);
        recyclerView2.setAdapter(r1Var3.f95443d);
        ((r1) this.f95374a).f95443d.f95363n = this.f95387n;
        this.f95375b.setHasFixedSize(true);
        this.f95375b.setOnScrollListener(new u(this));
        this.f95375b.f(new w(this));
        ((TextView) view.findViewById(R.id.select_btn)).setOnClickListener(d0Var);
        this.f95379f.setTag(0);
        this.f95379f.setOnClickListener(e0Var);
        this.f95380g.setTag(1);
        this.f95380g.setOnClickListener(e0Var);
        a12.j jVar = new a12.j();
        this.f95376c = jVar;
        jVar.a(view.findViewById(R.id.dva));
        this.f95376c.f468i = new c0(this);
        ((r1) this.f95374a).f95443d.f95368s = new x(this);
    }

    public boolean a() {
        g1 g1Var = this.f95374a;
        if (g1Var == null) {
            return false;
        }
        ((r1) g1Var).getClass();
        return l0.f95401a.f95408b;
    }

    public void b(boolean z16, int i16) {
        m2.j("MicroMsg.MediaHistoryGalleryUI", "[onDataLoaded] isFirst:%s addCount:%s mIntentPos:%s", Boolean.valueOf(z16), Integer.valueOf(i16), Integer.valueOf(this.f95383j));
        if (this.f95388o != null) {
            this.f95388o.y5((int) (System.currentTimeMillis() - this.f95389p), i16);
        }
        if (!z16) {
            if (i16 > 0) {
                this.f95375b.getAdapter().notifyDataSetChanged();
                return;
            } else {
                this.f95375b.getAdapter().notifyItemChanged(0);
                return;
            }
        }
        f(false, null);
        this.f95375b.getAdapter().notifyDataSetChanged();
        int i17 = this.f95383j;
        if (i17 <= 0) {
            this.f95375b.getAdapter().getItemCount();
        } else if (i17 % 4 == 0) {
            this.f95383j = i17 + 1;
        }
        if (i16 > 0) {
            this.f95378e.setVisibility(8);
            this.f95375b.setVisibility(0);
        } else {
            this.f95378e.setVisibility(0);
            this.f95375b.setVisibility(8);
            this.f95378e.setText(this.f95385l.getString(R.string.cbo));
        }
    }

    public void c() {
        g1 g1Var = this.f95374a;
        if (g1Var != null) {
            r1 r1Var = (r1) g1Var;
            h1 h1Var = r1Var.f95440a;
            if (h1Var != null) {
                ((i0) h1Var).f95374a = null;
                r1Var.f95440a = null;
            }
            n0 n0Var = l0.f95401a;
            n0Var.f95409c.clear();
            n0Var.a();
            n0Var.f95408b = false;
            ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ma().y0(r1Var.f95443d.f95366q);
        }
    }

    public void d() {
        ri.m mVar;
        WXHardCoderJNI.getInstance().stopPerformance(WXHardCoderJNI.getInstance().getHcMediaGalleryScrollEnable(), this.f95384k);
        this.f95384k = 0;
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.f95390q = Math.max(0L, ((int) mVar.f346064e) - this.f95390q);
        }
        this.f95391r = x8.i1() > this.f95391r ? x8.i1() - this.f95391r : 1L;
        WXHardCoderJNI.getInstance().reportFPS(703, WXHardCoderJNI.getInstance().getHcMediaGalleryScrollAction(), 1, this.f95390q, this.f95391r);
        this.f95390q = 0L;
        this.f95391r = 0L;
    }

    public void e() {
        ri.m mVar;
        this.f95391r = x8.i1();
        if (pg.d.c() && pg.d.d().a(ki.b.class) != null && (mVar = ((ki.b) pg.d.d().a(ki.b.class)).f289571n) != null) {
            this.f95390q = (int) mVar.f346064e;
        }
        g1 g1Var = this.f95374a;
        if (g1Var != null) {
            r1 r1Var = (r1) g1Var;
            if (r1Var.f95446g) {
                n0 n0Var = l0.f95401a;
                if (n0Var.f95408b) {
                    h1 h1Var = r1Var.f95440a;
                    int size = n0Var.f95407a.size();
                    i0 i0Var = (i0) h1Var;
                    if (i0Var.a()) {
                        i0Var.f95376c.b(size > 0);
                    }
                    r1Var.f95443d.notifyDataSetChanged();
                }
            }
        }
        if (this.f95382i) {
            if (this.f95374a == null || !l0.f95401a.f95408b) {
                h();
            } else {
                i();
            }
        }
        this.f95382i = false;
    }

    public final void f(boolean z16, String str) {
        if (z16) {
            Activity activity = this.f95385l;
            if (str == null) {
                str = activity.getString(R.string.ggc);
            }
            this.f95381h = r3.g(activity, str, true, 0, null);
            return;
        }
        ProgressDialog progressDialog = this.f95381h;
        if (progressDialog == null || !progressDialog.isShowing()) {
            return;
        }
        this.f95381h.dismiss();
    }

    public void g(int i16) {
        View view = this.f95386m;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/fav/ui/gallery/FavMediaHistoryGallery", "setVisibility", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void h() {
        g1 g1Var = this.f95374a;
        if (g1Var != null) {
            r1 r1Var = (r1) g1Var;
            r1Var.f95443d.f95367r = false;
            n0 n0Var = l0.f95401a;
            n0Var.a();
            n0Var.f95408b = false;
            r1Var.f95443d.notifyDataSetChanged();
        }
        this.f95376c.c();
    }

    public void i() {
        g1 g1Var = this.f95374a;
        if (g1Var != null) {
            r1 r1Var = (r1) g1Var;
            r1Var.f95443d.f95367r = true;
            l0.f95401a.f95408b = true;
            GridLayoutManager gridLayoutManager = (GridLayoutManager) r1Var.c(r1Var.f95442c);
            int iW = gridLayoutManager.w();
            r1Var.f95443d.notifyItemRangeChanged(iW, (gridLayoutManager.y() - iW) + 1, 0);
        }
        this.f95376c.d(false, false, false);
        this.f95376c.b(false);
    }
}
