package com.tencent.mm.plugin.finder.convert;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.video.FinderLiveCardMediaLayout;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.af2;
import wq4.q04;

/* loaded from: classes2.dex */
public class m0 extends j0 {

    /* renamed from: r */
    public final xm2.k9 f98305r;

    /* renamed from: s */
    public final int f98306s;

    /* renamed from: t */
    public final af2 f98307t;

    /* renamed from: u */
    public FinderLiveOnliveWidget f98308u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(xm2.k9 videoCore, com.tencent.mm.plugin.finder.feed.j8 contract, int i16, d0 d0Var, int i17, af2 af2Var) {
        super(contract, false, d0Var, i17, af2Var, 2, null);
        kotlin.jvm.internal.o.g(videoCore, "videoCore");
        kotlin.jvm.internal.o.g(contract, "contract");
        this.f98305r = videoCore;
        this.f98306s = i16;
        this.f98307t = af2Var;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e2b;
    }

    @Override // c75.r
    public void g(RecyclerView recyclerView, WxRecyclerAdapter adapter) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(adapter, "adapter");
        super.g(recyclerView, adapter);
    }

    /* JADX WARN: Removed duplicated region for block: B:81:0x0118  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r9, c75.c r10, int r11, int r12, boolean r13, java.util.List r14) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.m0.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        View viewN = holder.n(R.id.ffc);
        kotlin.jvm.internal.o.f(viewN, "getView(...)");
        this.f98308u = (FinderLiveOnliveWidget) viewN;
        FinderLiveCardMediaLayout finderLiveCardMediaLayout = (FinderLiveCardMediaLayout) holder.n(R.id.svt);
        finderLiveCardMediaLayout.setScene(xh0.y.C);
        finderLiveCardMediaLayout.setPlayerItemScene(24);
        WeImageView weImageView = (WeImageView) holder.n(R.id.g99);
        if (weImageView != null) {
            weImageView.setFocusable(false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.b7, c75.r
    public void j(RecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.j(recyclerView);
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0, c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.l(holder);
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0
    public void p(c75.s0 holder, BaseFinderFeed baseFinderFeed, int i16, int i17) {
        FinderBaseMediaBanner finderBaseMediaBanner;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (baseFinderFeed == null || (finderBaseMediaBanner = (FinderBaseMediaBanner) holder.n(R.id.fs3)) == null) {
            return;
        }
        LinkedList<q04> mediaList = baseFinderFeed.getFeedObject().getMediaList();
        q04 first = mediaList.getFirst();
        Iterator<T> it = mediaList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            q04 q04Var = (q04) it.next();
            q04 q04Var2 = first;
            if ((q04Var2.getFloat(5) * 1.0f) / q04Var2.getFloat(4) < (q04Var.getFloat(5) * 1.0f) / q04Var.getFloat(4)) {
                first = q04Var;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullLiveConvert", "calculateMediaLayoutParams res:[" + q04Var.getFloat(4) + " x " + q04Var.getFloat(5), null);
        }
        finderBaseMediaBanner.getMediaView().getLayoutParams().width = i16;
        finderBaseMediaBanner.getMediaView().getLayoutParams().height = i17;
        ViewGroup.LayoutParams layoutParams = finderBaseMediaBanner.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        layoutParams2.topMargin = 0;
        layoutParams2.bottomMargin = 0;
        layoutParams2.gravity = 17;
        FinderVideoLayout finderVideoLayout = (FinderVideoLayout) holder.n(R.id.e_k);
        Object layoutParams3 = finderVideoLayout != null ? finderVideoLayout.getLayoutParams() : null;
        FrameLayout.LayoutParams layoutParams4 = layoutParams3 instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams3 : null;
        if (layoutParams4 != null) {
            layoutParams4.topMargin = 0;
            layoutParams4.bottomMargin = 0;
            layoutParams4.gravity = 17;
        }
        finderBaseMediaBanner.requestLayout();
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0
    public com.tencent.mm.plugin.finder.view.fq r() {
        return com.tencent.mm.plugin.finder.view.fq.f124220i;
    }

    @Override // com.tencent.mm.plugin.finder.convert.j0
    /* renamed from: s */
    public void q(c75.s0 holder, sf2.f1 item, int i16, int i17) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        com.tencent.mm.plugin.finder.view.t tVar = new com.tencent.mm.plugin.finder.view.t();
        tVar.f125037e = this.f98305r;
        tVar.f125035c = this.f98306s;
        finderMediaLayout.a(item, tVar);
    }
}
