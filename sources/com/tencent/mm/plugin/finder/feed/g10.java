package com.tencent.mm.plugin.finder.feed;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.regex.Pattern;
import wq4.ss0;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class g10 extends mi {

    /* renamed from: r */
    public final ss0 f100919r;

    /* renamed from: s */
    public int f100920s;

    /* renamed from: t */
    public final oh5.g f100921t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g10(MMActivity context, u00 presenter, int i16, int i17, ss0 ss0Var) {
        super(context, presenter, i16, i17);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(presenter, "presenter");
        this.f100919r = ss0Var;
        this.f100921t = oh5.h.a(new a10(context));
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public View g() {
        int i16 = this.f100920s;
        if (i16 == 16 || i16 == 23 || i16 == 24) {
            return (View) ((oh5.n) this.f100921t).getValue();
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.r0
    public void p(ArrayList data) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(data, "data");
        super.p(data);
        RefreshLoadMoreLayout refreshLoadMoreLayoutL = l();
        MMActivity mMActivity = this.f103030d;
        View viewInflate = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.bs5, (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        refreshLoadMoreLayoutL.setLoadMoreFooter(viewInflate);
        View f200111x = l().getF200111x();
        if (f200111x != null) {
            int color = f200111x.getContext().getResources().getColor(R.color.BW_0_Alpha_0_3_White_Mode);
            TextView textView = (TextView) f200111x.findViewById(R.id.ili);
            if (textView != null) {
                textView.setTextColor(color);
            }
            View viewFindViewById = f200111x.findViewById(R.id.bdv);
            if (viewFindViewById != null) {
                viewFindViewById.setBackgroundColor(color);
            }
            View viewFindViewById2 = f200111x.findViewById(R.id.i0a);
            if (viewFindViewById2 != null) {
                viewFindViewById2.setBackgroundColor(color);
            }
            View viewFindViewById3 = f200111x.findViewById(R.id.m3v);
            if (viewFindViewById3 != null) {
                viewFindViewById3.setBackgroundColor(color);
            }
        }
        ss0 ss0Var = this.f100919r;
        if (ss0Var != null && ss0Var.getInteger(10) == 2) {
            int dimension = (int) mMActivity.getResources().getDimension(R.dimen.dj);
            int dimension2 = (int) mMActivity.getResources().getDimension(R.dimen.cf);
            View viewInflate2 = com.tencent.mm.ui.ad.b(mMActivity).inflate(R.layout.d0x, (ViewGroup) null);
            ViewGroup.LayoutParams layoutParams = viewInflate2.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.MarginLayoutParams(-1, dimension2);
            }
            layoutParams.height = dimension2;
            viewInflate2.setMinimumHeight(dimension2);
            viewInflate2.setLayoutParams(layoutParams);
            l().setEnableRefresh(true);
            l().setRefreshHeaderView(viewInflate2);
            l().setLimitTopRequest(dimension2 - dimension);
            l().setRefreshTargetY(dimension - dimension2);
            l().setDamping(1.6f);
            l().setActionCallback(new d10(this));
        }
        this.f100920s = mMActivity.getIntent().getIntExtra("key_topic_type", 0);
        mMActivity.getIntent().getLongExtra("LoaderCacheStoreIntentKey", 0L);
        int i16 = this.f100920s;
        if (i16 == 5) {
            RefreshLoadMoreLayout rlLayout = l();
            kotlin.jvm.internal.o.g(rlLayout, "rlLayout");
            ((FrameLayout) mMActivity.findViewById(R.id.dg3)).setVisibility(0);
            ((ProgressBar) mMActivity.findViewById(R.id.lbi)).setVisibility(0);
            return;
        }
        if (i16 == 16 || i16 == 23 || i16 == 24) {
            ((FrameLayout) mMActivity.findViewById(R.id.dg3)).setVisibility(0);
            ((ProgressBar) mMActivity.findViewById(R.id.lbi)).setVisibility(0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.feed.mi, com.tencent.mm.plugin.finder.feed.r0
    public void s() {
        Pattern pattern = ah0.v.f3296a;
        ah0.v.I(e65.u.d(), new e10(this));
    }

    @Override // com.tencent.mm.plugin.finder.feed.mi
    public void v(s65.q3 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        int i16 = this.f100920s;
        if (i16 == 5) {
            Object obj = reason.f352592e;
            if ((obj instanceof vr2) && reason.f352589b != -1) {
                kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderTopicInfo");
                w();
                return;
            }
        }
        if (i16 == 16 || i16 == 23 || i16 == 24) {
            w();
            l0 l0Var = this.f103031e;
            l0Var.onRefreshEnd(reason);
            ArrayList arrayListE = l0Var.e();
            if (arrayListE != null && arrayListE.isEmpty()) {
                MMActivity mMActivity = this.f103030d;
                ((FrameLayout) mMActivity.findViewById(R.id.dg3)).setVisibility(0);
                ((TextView) mMActivity.findViewById(R.id.dft)).setVisibility(0);
            }
        }
    }

    public final void w() {
        MMActivity mMActivity = this.f103030d;
        ((FrameLayout) mMActivity.findViewById(R.id.dg3)).setVisibility(8);
        ((ProgressBar) mMActivity.findViewById(R.id.lbi)).setVisibility(8);
    }
}
