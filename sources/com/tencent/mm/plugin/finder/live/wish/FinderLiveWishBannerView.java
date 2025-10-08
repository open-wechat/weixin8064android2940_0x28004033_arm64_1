package com.tencent.mm.plugin.finder.live.wish;

import android.content.Context;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderFixedTextView;
import com.tencent.mm.plugin.finder.live.widget.FinderLiveLoopBannerView;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.ui.ad;
import d05.u;
import gj0.b;
import gj0.c;
import ij0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import le2.a;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import oh5.n;
import pp2.f5;
import qb2.w6;
import v72.t1;
import wq4.hz3;
import wq4.jo1;
import z52.h;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0019\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u00a2\u0006\u0004\b\b\u0010\tB!\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0004\b\b\u0010\f\u00a8\u0006\r"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/wish/FinderLiveWishBannerView;", "Lcom/tencent/mm/plugin/finder/live/widget/FinderLiveLoopBannerView;", "Lwq4/hz3;", "Lle2/a;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveWishBannerView extends FinderLiveLoopBannerView<hz3, a> {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveWishBannerView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.FinderLiveLoopBannerView
    public void d(h3 h3Var, int i16) {
        a holder = (a) h3Var;
        o.g(holder, "holder");
        hz3 hz3Var = getDataList().get(i16);
        o.f(hz3Var, "get(...)");
        hz3 hz3Var2 = hz3Var;
        m1 m1Var = new m1((e) ((n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue());
        w6 w6Var = w6.f335063a;
        jo1 jo1Var = (jo1) hz3Var2.getCustom(0);
        h hVarE = w6Var.e(jo1Var != null ? jo1Var.getString(0) : null);
        c cVarA = m1Var.a(new z3(hVarE != null ? hVarE.field_thumbnailFileUrl : null, f40.f119622f));
        t1 t1Var = holder.f297969d;
        ImageView wishIcon = t1Var.f379954b;
        o.f(wishIcon, "wishIcon");
        ((b) cVarA).c(wishIcon);
        long j16 = hz3Var2.getLong(2);
        long j17 = hz3Var2.getLong(1);
        FinderFixedTextView finderFixedTextView = t1Var.f379956d;
        FinderFixedTextView finderFixedTextView2 = t1Var.f379959g;
        FinderFixedTextView finderFixedTextView3 = t1Var.f379958f;
        if (j16 >= j17) {
            finderFixedTextView3.setVisibility(8);
            finderFixedTextView2.setVisibility(8);
            finderFixedTextView.setVisibility(0);
            return;
        }
        finderFixedTextView3.setVisibility(0);
        finderFixedTextView2.setVisibility(0);
        finderFixedTextView.setVisibility(8);
        finderFixedTextView3.setText(String.valueOf(hz3Var2.getLong(2)));
        finderFixedTextView2.setText("/" + hz3Var2.getLong(1));
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.FinderLiveLoopBannerView
    public h3 e(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        return new a(t1.a(ad.b(getContext()).inflate(R.layout.f45083b23, (ViewGroup) null, false)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderLiveWishBannerView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
    }
}
