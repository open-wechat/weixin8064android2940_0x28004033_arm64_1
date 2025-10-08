package com.tencent.mm.plugin.finder.profile.uic;

import android.view.ViewGroup;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.tencent.mm.plugin.finder.feed.model.internal.DataBuffer;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.LinkedHashMap;
import java.util.List;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class q5 extends WxRecyclerAdapter {
    public final /* synthetic */ FinderProfileFeedUIC H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(FinderProfileFeedUIC finderProfileFeedUIC, c75.s sVar, DataBuffer dataBuffer) {
        super(sVar, dataBuffer, false);
        this.H = finderProfileFeedUIC;
    }

    @Override // c75.n0, com.tencent.mm.ui.recyclerview.SynchronizedAdapter, androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        super.onBindViewHolder(holder, i16, payloads);
        sf2.j5 j5Var = (sf2.j5) holder.f20435i;
        if (j5Var instanceof BaseFinderFeed) {
            BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
            if (md2.j4.f304079a.C(baseFinderFeed)) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(holder.itemView, "profile_live_room_card");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(holder.itemView, 40, 26236);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                jp1 liveInfo = baseFinderFeed.getFeedObject().getLiveInfo();
                if (liveInfo != null) {
                    linkedHashMap.put("live_id", ah0.v.t(liveInfo.getLong(0)));
                }
                linkedHashMap.put("feed_id", ah0.v.t(baseFinderFeed.getFeedObject().getFeedObject().getId()));
                String username = baseFinderFeed.getFeedObject().getFeedObject().getUsername();
                if (username == null) {
                    username = "";
                }
                linkedHashMap.put("finder_username", username);
                yc2.m1 m1Var = yc2.m1.f434097d;
                linkedHashMap.put("comment_scene", "temp_5");
                linkedHashMap.put("session_buffer", "");
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).Xd(holder.itemView, linkedHashMap);
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(holder.itemView, new p5(this.H, j5Var));
            }
        }
    }

    @Override // com.tencent.mm.view.recyclerview.WxRecyclerAdapter, androidx.recyclerview.widget.c2
    /* renamed from: x0 */
    public void onViewAttachedToWindow(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        super.onViewAttachedToWindow(holder);
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        if (layoutParams == null || !(layoutParams instanceof StaggeredGridLayoutManager.LayoutParams)) {
            return;
        }
        ((StaggeredGridLayoutManager.LayoutParams) layoutParams).f7623i = holder.getItemViewType() == FinderProfileFeedUIC.access$getFILTER_VIEW_TYPE$cp();
    }
}
