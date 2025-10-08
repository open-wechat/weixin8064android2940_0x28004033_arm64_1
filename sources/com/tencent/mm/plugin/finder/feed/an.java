package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.CheckBox;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiRelateListUI;
import com.tencent.mm.plugin.finder.view.manager.FinderStaggeredGridLayoutManager;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class an extends j1 {
    public boolean A;
    public int B;

    /* renamed from: v, reason: collision with root package name */
    public View f100417v;

    /* renamed from: w, reason: collision with root package name */
    public View f100418w;

    /* renamed from: x, reason: collision with root package name */
    public TextView f100419x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f100420y;

    /* renamed from: z, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.view.kk f100421z;

    /* JADX WARN: Illegal instructions before constructor call */
    public an(FinderPoiRelateListUI context, int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 8) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, i16, i17, z16, 0, false, 48, null);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void D(androidx.recyclerview.widget.c2 adapter, View view, int i16) {
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        CheckBox checkBox = (CheckBox) view.findViewById(R.id.bdj);
        int size = u().f103191e.getSize();
        int i17 = i16 - 1;
        if (checkBox != null) {
            if (size > 0 && i17 < size) {
                sf2.j5 j5Var = (sf2.j5) u().f103191e.getDataListJustForAdapter().get(i17);
                if (j5Var instanceof sf2.j4) {
                    sf2.j4 j4Var = (sf2.j4) j5Var;
                    boolean z16 = !checkBox.isChecked();
                    j4Var.f355428e = z16;
                    if (z16) {
                        this.B++;
                    } else {
                        this.B--;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiRelateUIContract", "[onGridItemClick], " + i16 + ", " + i17 + ", " + this.B + ", " + j4Var.f355428e, null);
                }
            }
            checkBox.setChecked(!checkBox.isChecked());
            S();
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void F() {
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void H(boolean z16) {
        View viewP = p();
        if (viewP != null) {
            WeImageView weImageView = (WeImageView) viewP.findViewById(R.id.m2c);
            if (!z16) {
                if (weImageView == null) {
                    return;
                }
                weImageView.setVisibility(8);
            } else if (weImageView != null) {
                weImageView.setVisibility(0);
                weImageView.setOnClickListener(new zm(viewP));
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public void J() {
        this.f100421z = new com.tencent.mm.plugin.finder.view.kk(this.f101159d, null, 2, null);
        View view = this.f100417v;
        if (view != null) {
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.iig);
            if (linearLayout != null) {
                linearLayout.setOnClickListener(new xm(this));
            }
            WeImageView weImageView = (WeImageView) view.findViewById(R.id.pnr);
            if (weImageView != null) {
                weImageView.setOnClickListener(new ym(this));
            }
        }
        super.J();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public boolean P() {
        return true;
    }

    public final void Q() {
        if (((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).ga(this.f101159d, new String[]{"android.permission.ACCESS_FINE_LOCATION", "android.permission.ACCESS_COARSE_LOCATION"}, 64, null, null)) {
            R();
        }
    }

    public final void R() {
        Intent intent = new Intent();
        intent.putExtra("map_view_type", 8);
        intent.putExtra("type_tag", -1);
        intent.putExtra("type_pick_location_btn", 2);
        oq4.l.n(this.f101159d, oa.b.LOCATION, ".ui.RedirectUI", intent, 16666);
        com.tencent.mm.plugin.report.service.c1.e(5, 10);
    }

    public final void S() {
        if (this.B > 0) {
            TextView textView = this.f100420y;
            if (textView != null) {
                textView.setBackgroundResource(R.drawable.aan);
                textView.setTextColor(textView.getContext().getResources().getColor(R.color.aay));
                return;
            }
            return;
        }
        TextView textView2 = this.f100420y;
        if (textView2 != null) {
            textView2.setBackgroundResource(R.drawable.aao);
            textView2.setTextColor(textView2.getContext().getResources().getColor(R.color.BW_0_Alpha_0_2));
        }
    }

    @Override // gj2.c
    public MMFragmentActivity getActivity() {
        return this.f101159d;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public String o(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View p() {
        return this.f101159d.findViewById(R.id.f40819dg3);
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public View r() {
        View viewInflate = View.inflate(this.f101159d, R.layout.b5b, null);
        this.f100417v = viewInflate;
        return viewInflate;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public androidx.recyclerview.widget.m2 s() {
        return new sm();
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public RecyclerView.LayoutManager t(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        FinderStaggeredGridLayoutManager finderStaggeredGridLayoutManager = new FinderStaggeredGridLayoutManager(1, 1);
        finderStaggeredGridLayoutManager.setItemPrefetchEnabled(true);
        return finderStaggeredGridLayoutManager;
    }

    @Override // com.tencent.mm.plugin.finder.feed.j1
    public CharSequence w(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        return null;
    }
}
