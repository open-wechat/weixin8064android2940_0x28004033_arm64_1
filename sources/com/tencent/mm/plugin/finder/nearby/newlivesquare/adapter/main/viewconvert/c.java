package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import java.util.List;
import wq4.vo0;

/* loaded from: classes.dex */
public class c extends c75.r {

    /* renamed from: f */
    public static final a f114669f = new a(null);

    /* renamed from: g */
    public static final int f114670g = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 12);

    /* renamed from: h */
    public static final int f114671h;

    /* renamed from: e */
    public final boolean f114672e;

    static {
        int i16;
        lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 24);
        pg pgVarA = qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
        System.nanoTime();
        boolean z16 = oj.y() || oj.Q() || oj.A();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        int i17 = pgVarA.f196354a;
        if (!z16 && i17 > (i16 = pgVarA.f196355b)) {
            i17 = i16;
        }
        f114671h = i17;
    }

    public c(boolean z16) {
        this.f114672e = z16;
    }

    @Override // c75.r
    public int e() {
        return R.layout.c6l;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ug2.a item = (ug2.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        int color = 0;
        if (layoutParams != null && (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            a aVar = f114669f;
            boolean z17 = this.f114672e;
            int i18 = f114670g;
            if (z17) {
                StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = i18;
                if (item.f372828f != item.f372829g - 1) {
                    i18 = 0;
                }
                ((ViewGroup.MarginLayoutParams) layoutParams2).rightMargin = i18;
                layoutParams.width = a.a(aVar) - lk.a(holder.f20431e, 24);
            } else {
                StaggeredGridLayoutManager.LayoutParams layoutParams3 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
                ((ViewGroup.MarginLayoutParams) layoutParams3).leftMargin = i18;
                ((ViewGroup.MarginLayoutParams) layoutParams3).rightMargin = i18;
                layoutParams.width = a.a(aVar);
            }
        }
        ImageView imageView = (ImageView) holder.n(R.id.hk6);
        oe2.p1 p1Var = oe2.p1.f319052a;
        vo0 vo0Var = item.f372826d;
        if (imageView != null) {
            String string = vo0Var.getString(1);
            if (string == null) {
                string = "";
            }
            p1Var.e().c(new oe2.z3(string, f40.f119622f), imageView, p1Var.h(oe2.o1.f319037s));
        }
        ImageView imageView2 = (ImageView) holder.n(R.id.hk7);
        if (imageView2 != null) {
            String string2 = vo0Var.getString(2);
            p1Var.e().c(new oe2.z3(string2 != null ? string2 : "", f40.f119622f), imageView2, p1Var.h(oe2.o1.f319037s));
        }
        View viewN = holder.n(R.id.m66);
        if (viewN != null) {
            try {
                color = Color.parseColor("#" + vo0Var.getString(3));
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.AdConvert", "color Exception " + e16, null);
            }
            viewN.setBackgroundColor(color);
            viewN.setOnClickListener(new b(item, holder));
        }
        View viewN2 = holder.n(R.id.m66);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewN2, "live_square_banner_card");
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewN2, 40, 25388);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewN2, 40, 26236);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams instanceof StaggeredGridLayoutManager.LayoutParams) {
            ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = true;
        }
    }
}
