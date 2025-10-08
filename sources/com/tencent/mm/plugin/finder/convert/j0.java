package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.SimpleTouchableLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import wq4.af2;
import wq4.at0;

/* loaded from: classes2.dex */
public abstract class j0 extends b7 {

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.plugin.finder.feed.j8 f98049f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f98050g;

    /* renamed from: h, reason: collision with root package name */
    public final d0 f98051h;

    /* renamed from: i, reason: collision with root package name */
    public final int f98052i;

    /* renamed from: m, reason: collision with root package name */
    public final af2 f98053m;

    /* renamed from: n, reason: collision with root package name */
    public int f98054n;

    /* renamed from: o, reason: collision with root package name */
    public int f98055o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f98056p;

    /* renamed from: q, reason: collision with root package name */
    public Map f98057q;

    public j0(com.tencent.mm.plugin.finder.feed.j8 contract, boolean z16, d0 d0Var, int i16, af2 af2Var, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 2) != 0 ? false : z16;
        d0Var = (i17 & 4) != 0 ? null : d0Var;
        i16 = (i17 & 8) != 0 ? 0 : i16;
        af2Var = (i17 & 16) != 0 ? null : af2Var;
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f98049f = contract;
        this.f98050g = z16;
        this.f98051h = d0Var;
        this.f98052i = i16;
        this.f98053m = af2Var;
        this.f98056p = oh5.h.a(i0.f97974d);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        Context context = holder.f20431e;
        int iIntValue = ((Number) ((oh5.n) this.f98056p).getValue()).intValue() - (context.getResources().getDimensionPixelSize(R.dimen.f36539dj) * 2);
        this.f98054n = iIntValue;
        this.f98055o = (int) ((iIntValue * 4.0f) / 3.0f);
        holder.itemView.getLayoutParams().width = this.f98054n;
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        if (finderMediaLayout != null) {
            ViewGroup.LayoutParams layoutParams = finderMediaLayout.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = this.f98054n;
                layoutParams.height = this.f98055o;
            } else {
                layoutParams = null;
            }
            finderMediaLayout.setLayoutParams(layoutParams);
            holder.itemView.requestLayout();
            com.tencent.mm.plugin.finder.view.fq fqVarR = r();
            com.tencent.mm.plugin.finder.view.k0 k0Var = new com.tencent.mm.plugin.finder.view.k0();
            k0Var.f124463a = recyclerView;
            finderMediaLayout.b(fqVarR, k0Var);
        }
        WeImageView weImageView = (WeImageView) holder.n(R.id.g99);
        if (weImageView != null) {
            weImageView.setFocusable(false);
        }
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.f36550dv);
        holder.itemView.setClipToOutline(true);
        holder.itemView.setOutlineProvider(new h0(dimensionPixelSize));
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        u42.b bVar = this.f97427e;
        bVar.getClass();
        bVar.b(holder);
        Object tag = holder.itemView.getTag(R.id.sw6);
        c0 c0Var = tag instanceof c0 ? (c0) tag : null;
        if (c0Var != null) {
            Iterator it = ((ArrayList) c0Var.f97479a).iterator();
            while (it.hasNext()) {
                ((n0) it.next()).a();
            }
            holder.itemView.setTag(R.id.sw6, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.b7
    public void o(c75.s0 holder, BaseFinderFeed item, int i16, int i17, boolean z16, List list) {
        String string;
        at0 at0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.o(holder, item, i16, i17, z16, list);
        p(holder, item, this.f98054n, this.f98055o);
        if (!z16) {
            q(holder, item, i16, i17);
        }
        Object tag = holder.itemView.getTag(R.id.sw6);
        c0 c0Var = tag instanceof c0 ? (c0) tag : null;
        if (c0Var != null) {
            Iterator it = ((ArrayList) c0Var.f97479a).iterator();
            while (it.hasNext()) {
                ((n0) it.next()).a();
            }
        }
        c0 c0Var2 = new c0(this, holder, item);
        holder.itemView.setTag(R.id.sw6, c0Var2);
        Iterator it5 = ((ArrayList) c0Var2.f97479a).iterator();
        while (it5.hasNext()) {
            n0 n0Var = (n0) it5.next();
            o0 o0Var = n0Var instanceof o0 ? (o0) n0Var : null;
            if (o0Var != null) {
                o0Var.b();
            }
        }
        qh5.m mVar = new qh5.m();
        af2 af2Var = this.f98053m;
        int integer = 0;
        if (af2Var == null || (string = af2Var.getString(0)) == null) {
            string = "";
        }
        mVar.put("feed_column_name", string);
        if (af2Var != null && (at0Var = (at0) af2Var.getCustom(11)) != null) {
            integer = at0Var.getInteger(0);
        }
        mVar.put("feed_columnid", Integer.valueOf(integer));
        mVar.put("column_exp_index", Integer.valueOf(this.f98052i + 1));
        mVar.put("column_card_index", Integer.valueOf(i16 + 1));
        mVar.put("session_buffer", item.c0());
        mVar.put("feed_id", ah0.v.t(item.getItemId()));
        this.f98057q = ph5.b1.b(mVar);
        SimpleTouchableLayout simpleTouchableLayout = (SimpleTouchableLayout) holder.n(R.id.tgj);
        if (simpleTouchableLayout != null) {
            simpleTouchableLayout.setOnSingleClickListener(new f0(this, i16, item));
        }
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        if (finderMediaLayout != null) {
            finderMediaLayout.setOnSingleClickListener(new g0(this, i16, item));
        }
        View itemView = holder.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        j42.o0.e(itemView, "column_card", 32, 0, false, false, this.f98057q, null, 92, null);
    }

    public void p(c75.s0 holder, BaseFinderFeed baseFinderFeed, int i16, int i17) {
        kotlin.jvm.internal.o.g(holder, "holder");
        if (baseFinderFeed == null) {
            return;
        }
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        finderMediaLayout.post(new e0(baseFinderFeed.getFeedObject().getMediaList(), i16, finderMediaLayout));
    }

    public abstract void q(c75.s0 s0Var, BaseFinderFeed baseFinderFeed, int i16, int i17);

    public abstract com.tencent.mm.plugin.finder.view.fq r();
}
