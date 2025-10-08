package com.tencent.mm.plugin.finder.search;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.jt;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pp2.wa;
import wq4.wl2;

/* loaded from: classes2.dex */
public final class o3 extends androidx.recyclerview.widget.c2 implements wa {

    /* renamed from: d */
    public final boolean f118361d;

    /* renamed from: e */
    public final /* synthetic */ s3 f118362e;

    public o3(s3 s3Var, boolean z16) {
        this.f118362e = s3Var;
        this.f118361d = z16;
    }

    public static void v(o3 o3Var, androidx.recyclerview.widget.h3 h3Var, int i16, int i17, boolean z16, int i18, Object obj) {
        String username;
        s3 s3Var = o3Var.f118362e;
        if (i17 != 1) {
            if (i17 == 2) {
                int i19 = i16 - 1;
                wl2 wl2Var = (wl2) ((FinderMixSearchPresenter) s3Var.f118407e).f118132m.get(i19);
                FinderContact finderContact = (FinderContact) wl2Var.getCustom(0);
                ((FinderMixSearchPresenter) s3Var.f118407e).c((finderContact == null || (username = finderContact.getUsername()) == null) ? "" : username, i19, 1, null, 0);
                kotlin.jvm.internal.o.e(h3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.FinderMixSearchContactItemHolder");
                m3 m3Var = new m3(i16, s3Var);
                int i26 = u2.B;
                ((u2) h3Var).j(wl2Var, m3Var, null, true);
                View view = h3Var.itemView;
                View viewFindViewById = view.findViewById(R.id.ffc);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                FinderLiveOnliveWidget finderLiveOnliveWidget = (FinderLiveOnliveWidget) viewFindViewById;
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(finderLiveOnliveWidget, "living_label");
                FinderContact finderContact2 = (FinderContact) wl2Var.getCustom(0);
                if (finderContact2 != null && finderContact2.getLiveStatus() == 1) {
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(finderLiveOnliveWidget, 40, 26236);
                    Object tag = view.getTag();
                    kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderSearchInfo");
                    lq1.v vVar = (lq1.v) bv4.n0.c(lq1.v.class);
                    oh5.l[] lVarArr = new oh5.l[5];
                    lVarArr[0] = new oh5.l("feed_id", "");
                    lVarArr[1] = new oh5.l("live_id", "");
                    lVarArr[2] = new oh5.l("comment_scene", "23");
                    FinderContact finderContact3 = (FinderContact) ((wl2) tag).getCustom(0);
                    lVarArr[3] = new oh5.l("finder_username", finderContact3 != null ? finderContact3.getUsername() : null);
                    lVarArr[4] = new oh5.l("session_buffer", " ");
                    ((kq1.a) vVar).Xd(finderLiveOnliveWidget, ph5.c1.j(lVarArr));
                    ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(finderLiveOnliveWidget, n3.f118351a);
                    return;
                }
                return;
            }
            if (i17 != 8) {
                if (i17 != 9) {
                    return;
                }
                kotlin.jvm.internal.o.e(h3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.FinderMixSearchSafetyHintHolder");
                String safetyHint = ((FinderMixSearchPresenter) o3Var.f118362e.f118407e).f118136q;
                kotlin.jvm.internal.o.g(safetyHint, "safetyHint");
                ((d3) h3Var).f118218e.setText(safetyHint);
                return;
            }
        }
        kotlin.jvm.internal.o.e(h3Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.search.FinderMixSearchContactHeaderHolder");
        q2 q2Var = (q2) h3Var;
        FinderMixSearchPresenter finderMixSearchPresenter = (FinderMixSearchPresenter) s3Var.f118407e;
        boolean z17 = finderMixSearchPresenter.f118132m.size() > 3 && finderMixSearchPresenter.e();
        l3 l3Var = new l3(s3Var);
        TextView textView = q2Var.f118384e;
        if (z17) {
            textView.setVisibility(0);
            View view2 = q2Var.f118385f;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchContactHeaderHolder", "onBindView", "(ZLandroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/search/FinderMixSearchContactHeaderHolder", "onBindView", "(ZLandroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q2Var.itemView.setOnClickListener(l3Var);
        } else {
            textView.setVisibility(8);
            View view3 = q2Var.f118385f;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/search/FinderMixSearchContactHeaderHolder", "onBindView", "(ZLandroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/search/FinderMixSearchContactHeaderHolder", "onBindView", "(ZLandroid/view/View$OnClickListener;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            q2Var.itemView.setOnClickListener(null);
        }
        q2Var.f118386g.setText(q2Var.f118383d);
    }

    @Override // pp2.wa
    public List getData() {
        return ph5.p0.f327427d;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        s3 s3Var = this.f118362e;
        return s3.a(s3Var) + (!x8.K0(((FinderMixSearchPresenter) s3Var.f118407e).f118136q) ? 1 : 0);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        s3 s3Var = this.f118362e;
        int iA = s3.a(s3Var);
        boolean z16 = !x8.K0(((FinderMixSearchPresenter) s3Var.f118407e).f118136q);
        int iW = w(i16);
        com.tencent.mm.sdk.platformtools.m2.j(s3Var.f118409g, "getItemViewType adapterPosition: " + i16 + "  position:" + iW, null);
        if (i16 == 0 && z16) {
            return 9;
        }
        if (iW >= iA) {
            return 1;
        }
        if (iW == 0) {
            return s3Var.e() ? 8 : 1;
        }
        return 2;
    }

    @Override // pp2.wa
    public List j() {
        return ((FinderMixSearchPresenter) this.f118362e.f118407e).f118132m;
    }

    @Override // pp2.wa
    public int l(int i16) {
        return i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16, List payloads) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        com.tencent.mm.sdk.platformtools.m2.j(this.f118362e.f118409g, "onBindViewHolder position:" + i16, null);
        v(this, holder, w(i16), getItemViewType(i16), false, 8, null);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) throws Resources.NotFoundException {
        q2 q2Var;
        kotlin.jvm.internal.o.g(parent, "parent");
        s3 s3Var = this.f118362e;
        com.tencent.mm.sdk.platformtools.m2.j(s3Var.f118409g, "onCreateViewHolder viewType: " + i16, null);
        int i17 = R.layout.b35;
        boolean z16 = this.f118361d;
        if (i16 == 1) {
            MMActivity mMActivity = s3Var.f118406d;
            kotlin.jvm.internal.o.d(mMActivity);
            LayoutInflater layoutInflater = mMActivity.getLayoutInflater();
            if (!z16) {
                i17 = R.layout.b34;
            }
            View viewInflate = layoutInflater.inflate(i17, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            String string = parent.getResources().getString(R.string.f2l);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            q2Var = new q2(viewInflate, string);
        } else {
            if (i16 == 2) {
                MMActivity mMActivity2 = s3Var.f118406d;
                kotlin.jvm.internal.o.d(mMActivity2);
                View viewInflate2 = mMActivity2.getLayoutInflater().inflate(z16 ? R.layout.afj : R.layout.afi, parent, false);
                kotlin.jvm.internal.o.d(viewInflate2);
                return new u2(viewInflate2, false, false, false, 14, null);
            }
            if (i16 != 8) {
                if (i16 != 9) {
                    View viewInflate3 = LayoutInflater.from(parent.getContext()).inflate(R.layout.b38, parent, false);
                    kotlin.jvm.internal.o.d(viewInflate3);
                    return new jt(viewInflate3);
                }
                View viewInflate4 = LayoutInflater.from(parent.getContext()).inflate(R.layout.aik, parent, false);
                kotlin.jvm.internal.o.d(viewInflate4);
                return new d3(viewInflate4);
            }
            MMActivity mMActivity3 = s3Var.f118406d;
            kotlin.jvm.internal.o.d(mMActivity3);
            LayoutInflater layoutInflater2 = mMActivity3.getLayoutInflater();
            if (!z16) {
                i17 = R.layout.b34;
            }
            View viewInflate5 = layoutInflater2.inflate(i17, parent, false);
            kotlin.jvm.internal.o.d(viewInflate5);
            String string2 = parent.getResources().getString(R.string.f2z);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            q2Var = new q2(viewInflate5, string2);
        }
        return q2Var;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onViewAttachedToWindow(androidx.recyclerview.widget.h3 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        StaggeredGridLayoutManager.LayoutParams layoutParams2 = (StaggeredGridLayoutManager.LayoutParams) layoutParams;
        boolean z16 = true;
        if (holder.getItemViewType() != 1 && holder.getItemViewType() != 8 && holder.getItemViewType() != 2 && holder.getItemViewType() != 9) {
            z16 = false;
        }
        layoutParams2.f7623i = z16;
    }

    public final int w(int i16) {
        boolean z16 = !x8.K0(((FinderMixSearchPresenter) this.f118362e.f118407e).f118136q);
        if (z16 && i16 == 0) {
            return 0;
        }
        return z16 ? i16 - 1 : i16;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        v(this, holder, w(i16), getItemViewType(i16), false, 8, null);
    }
}
