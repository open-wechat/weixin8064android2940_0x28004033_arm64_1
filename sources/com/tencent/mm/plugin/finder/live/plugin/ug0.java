package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class ug0 extends i {

    /* renamed from: p, reason: collision with root package name */
    public final aj0.c f108546p;

    /* renamed from: q, reason: collision with root package name */
    public final String f108547q;

    /* renamed from: r, reason: collision with root package name */
    public p62.hb f108548r;

    /* renamed from: s, reason: collision with root package name */
    public p62.ib f108549s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ug0(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108546p = statusMonitor;
        this.f108547q = "Finder.FinderLiveVisitorMusicSingSongListPlugin";
        ((zd2.e6) S0().a(zd2.e6.class)).f443753h.observe(this, new sg0(this, root));
        ((zd2.k2) S0().a(zd2.k2.class)).f443869i.observe(this, new tg0(root));
    }

    @Override // aj0.a
    public boolean B0() {
        LiveBottomSheetPanel liveBottomSheetPanel;
        if (this.f3734d.getVisibility() != 0) {
            return false;
        }
        p62.ib ibVar = this.f108549s;
        if (ibVar != null && (liveBottomSheetPanel = ((p62.e9) ibVar).f324728n) != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 97) {
            if (iOrdinal != 98) {
                return;
            }
            K0(8);
        } else {
            K0(0);
            p62.hb hbVar = this.f108548r;
            if (hbVar != null) {
                ((p62.x8) hbVar).c();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 2;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        super.y0();
        if (this.f108548r == null || this.f108549s == null) {
            ViewGroup viewGroup = this.f3734d;
            Context context = viewGroup.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f108548r = new p62.x8(context, S0(), this.f108546p, this);
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f108549s = new p62.e9(viewGroup, (MMActivity) context2, S0(), this.f108548r);
        }
        p62.hb hbVar = this.f108548r;
        if (hbVar != null) {
            p62.ib ibVar = this.f108549s;
            kotlin.jvm.internal.o.d(ibVar);
            p62.x8 x8Var = (p62.x8) hbVar;
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveVisitorMusicSingSongPresenter", "onAttach", null);
            x8Var.f325226h = ibVar;
            p62.e9 e9Var = (p62.e9) ibVar;
            String str = e9Var.f324724g;
            com.tencent.mm.sdk.platformtools.m2.j(str, "initView", null);
            View view = e9Var.f324721d;
            View viewFindViewById = view.findViewById(R.id.fq_);
            e9Var.f324726i = viewFindViewById;
            if (viewFindViewById != null) {
                viewFindViewById.setOnClickListener(e9Var);
            }
            e9Var.f324727m = view.findViewById(R.id.my7);
            e9Var.f324728n = (LiveBottomSheetPanel) view.findViewById(R.id.fpu);
            e9Var.f324732r = (ProgressBar) view.findViewById(R.id.mxy);
            e9Var.f324730p = (TextView) view.findViewById(R.id.fqa);
            LiveBottomSheetPanel liveBottomSheetPanel = e9Var.f324728n;
            if (liveBottomSheetPanel != null) {
                liveBottomSheetPanel.setOnClickListener(e9Var);
            }
            LiveBottomSheetPanel liveBottomSheetPanel2 = e9Var.f324728n;
            int i16 = e9Var.f324725h;
            if (liveBottomSheetPanel2 != null) {
                liveBottomSheetPanel2.setOnVisibilityListener(new p62.y8(e9Var));
                if (view.getContext().getResources().getConfiguration().orientation == 2) {
                    liveBottomSheetPanel2.setTranslationX(com.tencent.mm.ui.nk.b(view.getContext()).y);
                } else {
                    liveBottomSheetPanel2.setTranslationY(com.tencent.mm.ui.nk.b(view.getContext()).y);
                }
                liveBottomSheetPanel2.getLayoutParams().height = i16;
            }
            View viewFindViewById2 = view.findViewById(R.id.my6);
            e9Var.f324729o = viewFindViewById2;
            if (viewFindViewById2 != null) {
                viewFindViewById2.setOnClickListener(e9Var);
            }
            View view2 = e9Var.f324729o;
            if (view2 != null) {
                view2.setContentDescription(view.getContext().getString(R.string.dkw));
            }
            e9Var.f324731q = (FrameLayout) view.findViewById(R.id.my8);
            e9Var.f324734t = view.findViewById(R.id.my9);
            WxRecyclerView wxRecyclerView = (WxRecyclerView) view.findViewById(R.id.my_);
            e9Var.f324733s = wxRecyclerView;
            if (wxRecyclerView != null) {
                wxRecyclerView.P(new p62.z8());
            }
            WxRecyclerView wxRecyclerView2 = e9Var.f324733s;
            if (wxRecyclerView2 != null) {
                int iC = com.tencent.mm.ui.nk.c(view.getContext());
                View view3 = e9Var.f324727m;
                int dimensionPixelOffset = (view3 == null || (layoutParams = view3.getLayoutParams()) == null) ? 0 : layoutParams.height;
                if (dimensionPixelOffset <= 0) {
                    dimensionPixelOffset = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36543dn);
                }
                int i17 = (i16 - iC) - dimensionPixelOffset;
                wxRecyclerView2.getLayoutParams().height = i17;
                com.tencent.mm.sdk.platformtools.m2.j(str, "adjustRvHeight height:" + i17, null);
            }
            if (view.getContext().getResources().getConfiguration().orientation != 2) {
                view.post(new p62.a9(e9Var));
                LiveBottomSheetPanel liveBottomSheetPanel3 = e9Var.f324728n;
                if (liveBottomSheetPanel3 != null) {
                    liveBottomSheetPanel3.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), view.getPaddingBottom() + com.tencent.mm.ui.nk.c(view.getContext()));
                }
            } else {
                LiveBottomSheetPanel liveBottomSheetPanel4 = e9Var.f324728n;
                ViewGroup.LayoutParams layoutParams2 = liveBottomSheetPanel4 != null ? liveBottomSheetPanel4.getLayoutParams() : null;
                if (layoutParams2 != null) {
                    layoutParams2.width = com.tencent.mm.ui.nk.b(view.getContext()).y;
                }
                LiveBottomSheetPanel liveBottomSheetPanel5 = e9Var.f324728n;
                ViewGroup.LayoutParams layoutParams3 = liveBottomSheetPanel5 != null ? liveBottomSheetPanel5.getLayoutParams() : null;
                if (layoutParams3 != null) {
                    layoutParams3.height = com.tencent.mm.ui.nk.b(view.getContext()).x;
                }
            }
            od2.y8 y8Var = new od2.y8(x8Var.f325223e);
            x8Var.f325227i = y8Var;
            y8Var.f318742i = new p62.u8(x8Var);
            y8Var.f318743m = new p62.v8(x8Var);
            p62.ib ibVar2 = x8Var.f325226h;
            kotlin.jvm.internal.o.e(ibVar2, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.component.FinderLiveVisitorMusicSingSongViewCallback");
            WxRecyclerView wxRecyclerView3 = ((p62.e9) ibVar2).f324733s;
            if (wxRecyclerView3 != null) {
                wxRecyclerView3.setAdapter(x8Var.f325227i);
                wxRecyclerView3.setLayoutManager(new LinearLayoutManager(wxRecyclerView3.getContext()));
            }
        }
    }
}
