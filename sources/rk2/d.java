package rk2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.ct;
import com.tencent.mm.plugin.finder.convert.jt;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.search.ui.FinderMixSearchFeedFragment;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import d05.z;
import java.util.List;
import lq1.v;
import ph5.c1;
import ph5.p0;
import pp2.wa;
import wq4.jp1;
import yc2.m1;

/* loaded from: classes2.dex */
public final class d extends c2 implements wa {

    /* renamed from: d */
    public final /* synthetic */ FinderMixSearchFeedFragment f346756d;

    public d(FinderMixSearchFeedFragment finderMixSearchFeedFragment) {
        this.f346756d = finderMixSearchFeedFragment;
    }

    @Override // pp2.wa
    public List getData() {
        return this.f346756d.f118487v;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f346756d.f118487v.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        int i17 = FinderMixSearchFeedFragment.A;
        return this.f346756d.f0() ? 7 : 4;
    }

    @Override // pp2.wa
    public List j() {
        return p0.f327427d;
    }

    @Override // pp2.wa
    public int l(int i16) {
        return i16;
    }

    /* JADX WARN: Removed duplicated region for block: B:306:0x03a9  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r34, int r35) {
        /*
            Method dump skipped, instructions count: 1536
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: rk2.d.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 != 7) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.b38, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new jt(viewInflate);
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        int i17 = FinderMixSearchFeedFragment.A;
        FinderMixSearchFeedFragment finderMixSearchFeedFragment = this.f346756d;
        View viewInflate2 = layoutInflaterFrom.inflate(finderMixSearchFeedFragment.f0() ? R.layout.c62 : R.layout.c60, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new ct(viewInflate2, finderMixSearchFeedFragment.f118485t);
    }

    public final void v(View view, Context context, BaseFinderFeed baseFinderFeed) {
        ((kq1.a) ((v) n0.c(v.class))).pe(view, "live_room_card");
        ((kq1.a) ((v) n0.c(v.class))).ae(view, 40, 26236);
        if (context != null) {
            long id6 = baseFinderFeed.getFeedObject().getFeedObject().getId();
            z zVar = z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((jz) zVar.a((AppCompatActivity) context).a(jz.class)).getClass();
            v vVar = (v) n0.c(v.class);
            oh5.l[] lVarArr = new oh5.l[5];
            lVarArr[0] = new oh5.l("feed_id", ah0.v.t(id6));
            jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
            lVarArr[1] = new oh5.l("live_id", liveInfo != null ? ah0.v.t(liveInfo.getLong(0)) : null);
            m1 m1Var = m1.f434097d;
            lVarArr[2] = new oh5.l("comment_scene", "temp_4");
            lVarArr[3] = new oh5.l("finder_username", baseFinderFeed.getFeedObject().getFeedObject().getUsername());
            lVarArr[4] = new oh5.l("session_buffer", "");
            ((kq1.a) vVar).Xd(view, c1.j(lVarArr));
            ((kq1.a) ((v) n0.c(v.class))).da(view, new c(context, baseFinderFeed));
        }
    }
}
