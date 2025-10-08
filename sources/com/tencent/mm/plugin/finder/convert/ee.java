package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderBaseMediaBanner;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.indictor.FinderPageIndicatorView;
import com.tencent.mm.view.MediaBannerIndicator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import wq4.al2;

/* loaded from: classes2.dex */
public class ee extends od {
    public int T;
    public int U;
    public int V;
    public int W;
    public long X;
    public boolean Y;

    /* JADX WARN: Illegal instructions before constructor call */
    public ee(com.tencent.mm.plugin.finder.feed.j8 contract, boolean z16, int i16, boolean z17, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 2) != 0 ? false : z16;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        z17 = (i17 & 8) != 0 ? false : z17;
        kotlin.jvm.internal.o.g(contract, "contract");
        super(contract, z16, i16, z17);
        this.T = -1;
        this.U = -1;
        this.V = -1;
    }

    public final void G1(c75.s0 s0Var) {
        ViewGroup viewGroup;
        View viewN = s0Var.n(R.id.gbz);
        if (viewN == null || (viewGroup = (ViewGroup) s0Var.n(R.id.ee3)) == null) {
            return;
        }
        FinderBaseMediaBanner finderBaseMediaBanner = (FinderBaseMediaBanner) s0Var.n(R.id.fs3);
        View viewN2 = s0Var.n(R.id.h8n);
        if (viewN2 != null) {
            viewN2.post(new ud(s0Var, finderBaseMediaBanner, viewN2, viewGroup, viewN));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x014f  */
    @Override // com.tencent.mm.plugin.finder.convert.od
    /* renamed from: H1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void I(c75.s0 r22, sf2.c1 r23, int r24, int r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.ee.I(c75.s0, sf2.c1, int, int):void");
    }

    @Override // c75.r
    /* renamed from: I1 */
    public void h(c75.s0 holder, sf2.c1 item, int i16, int i17, boolean z16, List list) throws Exception {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullVideoConvert", "onBindViewHolder position=" + i16 + " type=" + i17 + " isHotPatch=" + z16, null);
        o(holder, item, i16, i17, z16, list);
    }

    public final void J1(c75.s0 holder, sf2.c1 item, FinderMediaLayout mediaLayout, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(mediaLayout, "mediaLayout");
        if (this.Y) {
            a20 a20Var = a20.f118939a;
            if (((Number) ((o32.g) ((oh5.n) a20.B0).getValue()).p()).intValue() == 0) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullImageConvert", "[reportExposed]", null);
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            al2 al2VarD = np2.c.d(context);
            j42.o0.d(mediaLayout, "finder_feed_photo", null, true, ph5.c1.j(new oh5.l("feedid", ah0.v.t(item.getItemId())), new oh5.l("finder_feed_photo_exp_type", Integer.valueOf(i16)), new oh5.l("feed_photo_index", Integer.valueOf(i17)), new oh5.l("feed_source_photo_index", Integer.valueOf(i18)), new oh5.l("session_buffer", ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(item.getItemId(), al2VarD != null ? al2VarD.getInteger(5) : 0))), null, 18, null);
        }
    }

    public final void K1(c75.s0 holder, sf2.c1 item, FinderMediaLayout mediaLayout) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(mediaLayout, "mediaLayout");
        if (this.U == -1 || !this.Y) {
            return;
        }
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.B0).getValue()).p()).intValue() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullImageConvert", "[reportUnExposed]", null);
            Context context = holder.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            al2 al2VarD = np2.c.d(context);
            String strMd = ((fk2.f3) bv4.n0.c(fk2.f3.class)).Md(item.getItemId(), al2VarD != null ? al2VarD.getInteger(5) : 0);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            long j16 = this.X;
            j42.o0.d(mediaLayout, "finder_feed_photo", "view_unexp", true, ph5.c1.j(new oh5.l("feedid", ah0.v.t(item.getItemId())), new oh5.l("finder_feed_photo_exp_type", Integer.valueOf(this.W)), new oh5.l("feed_photo_index", Integer.valueOf(this.U)), new oh5.l("feed_source_photo_index", Integer.valueOf(this.V)), new oh5.l("stay_time_ms", Long.valueOf(1 <= j16 && j16 < jElapsedRealtime ? jElapsedRealtime - j16 : 0L)), new oh5.l("session_buffer", strMd)), null, 16, null);
        }
    }

    @Override // c75.r
    public int e() {
        return ((Boolean) a20.f118939a.W().p()).booleanValue() ? R.layout.bks : R.layout.o;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        KeyEvent.Callback callbackI;
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.i(R.id.fs6);
        if (finderMediaLayout == null) {
            return;
        }
        com.tencent.mm.plugin.finder.view.fq fqVar = com.tencent.mm.plugin.finder.view.fq.f124216e;
        com.tencent.mm.plugin.finder.view.k0 k0Var = new com.tencent.mm.plugin.finder.view.k0();
        k0Var.f124465c = this.f98484f.getD();
        bv4.m mVarC = bv4.n0.c(ap.i.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (((Boolean) a20.f118939a.s0().p()).booleanValue()) {
            MediaBannerIndicator mediaBannerIndicator = (MediaBannerIndicator) holder.i(R.id.h8n);
            if (mediaBannerIndicator != null) {
                mediaBannerIndicator.setVisibility(8);
            }
            callbackI = holder.i(R.id.t9p);
            FinderPageIndicatorView finderPageIndicatorView = (FinderPageIndicatorView) callbackI;
            if (finderPageIndicatorView != null) {
                finderPageIndicatorView.setVisibility(0);
            }
        } else {
            FinderPageIndicatorView finderPageIndicatorView2 = (FinderPageIndicatorView) holder.i(R.id.t9p);
            if (finderPageIndicatorView2 != null) {
                finderPageIndicatorView2.setVisibility(8);
            }
            callbackI = holder.i(R.id.h8n);
            MediaBannerIndicator mediaBannerIndicator2 = (MediaBannerIndicator) callbackI;
            if (mediaBannerIndicator2 != null) {
                mediaBannerIndicator2.setVisibility(0);
            }
        }
        if (callbackI != null) {
            k0Var.f124464b = (s65.o1) callbackI;
        }
        k0Var.f124463a = recyclerView;
        finderMediaLayout.b(fqVar, k0Var);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void j0(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.j0(holder);
        this.Y = true;
        FinderBaseMediaBanner finderBaseMediaBanner = (FinderBaseMediaBanner) holder.n(R.id.fs3);
        if (finderBaseMediaBanner != null) {
            Object obj = holder.f20435i;
            BaseFinderFeed baseFinderFeed = obj instanceof BaseFinderFeed ? (BaseFinderFeed) obj : null;
            if (baseFinderFeed != null && (baseFinderFeed instanceof sf2.c1)) {
                sf2.d1 d1Var = ((sf2.c1) baseFinderFeed).f355286e;
                d1Var.f355306a.clear();
                d1Var.f355307b.clear();
                d1Var.f355308c.clear();
                d1Var.f355309d = baseFinderFeed.getFeedObject().getMediaList().size();
                d1Var.f355306a.put(Integer.valueOf(finderBaseMediaBanner.getFocusPosition()), Integer.valueOf(((Number) d1Var.f355306a.getOrDefault(Integer.valueOf(finderBaseMediaBanner.getFocusPosition()), 0)).intValue() + 1));
            }
        }
        RecyclerView recyclerView = this.C;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                View childAt = recyclerView.getChildAt(i16);
                if (childAt != null) {
                    androidx.recyclerview.widget.h3 h3VarV0 = recyclerView.v0(childAt);
                    c75.s0 s0Var = h3VarV0 instanceof c75.s0 ? (c75.s0) h3VarV0 : null;
                    if (s0Var != null && s0Var.getItemViewType() == 2) {
                        G1(s0Var);
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.convert.od, c75.r
    public void l(c75.s0 holder) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.l(holder);
        FinderMediaLayout finderMediaLayout = (FinderMediaLayout) holder.n(R.id.fs6);
        if (finderMediaLayout != null) {
            finderMediaLayout.getImageBanner().f();
        }
        this.T = -1;
        this.U = -1;
        this.V = -1;
        this.W = 0;
        this.X = 0L;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void p0(BaseFinderFeed baseFinderFeed, c75.s0 holder) {
        sf2.c1 item = (sf2.c1) baseFinderFeed;
        kotlin.jvm.internal.o.g(item, "item");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.p0(item, holder);
        G1(holder);
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void s0(c75.s0 holder, int i16, int i17, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.s0(holder, i16, i17, z16);
        this.Y = false;
    }

    @Override // com.tencent.mm.plugin.finder.convert.od
    public void t(c75.s0 holder) {
        View viewN;
        kotlin.jvm.internal.o.g(holder, "holder");
        G1(holder);
        View viewN2 = holder.n(R.id.g1y);
        if (viewN2 == null || (viewN = holder.n(R.id.h8n)) == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/convert/FinderFeedFullImageConvert", "adjustSeekLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/convert/FinderFeedFullImageConvert", "adjustSeekLayout", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.post(new vd(holder, viewN, viewN2, this));
    }
}
