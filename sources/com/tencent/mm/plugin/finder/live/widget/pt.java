package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.plugin.el0;
import com.tencent.mm.plugin.finder.live.view.FinderLiveAfterRecommendPanelView;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.HashMap;
import java.util.List;
import wq4.q04;

/* loaded from: classes3.dex */
public final class pt {

    /* renamed from: a, reason: collision with root package name */
    public final FinderLiveAfterRecommendPanelView f112863a;

    /* renamed from: b, reason: collision with root package name */
    public final el0 f112864b;

    /* renamed from: c, reason: collision with root package name */
    public final String f112865c;

    /* renamed from: d, reason: collision with root package name */
    public List f112866d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f112867e;

    public pt(FinderLiveAfterRecommendPanelView root, el0 plugin) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(plugin, "plugin");
        this.f112863a = root;
        this.f112864b = plugin;
        this.f112865c = "FinderLiveRecommendVideoWidget";
        this.f112866d = ph5.p0.f327427d;
    }

    public static final void b(ImageView imageView, pt ptVar, oe2.q3 q3Var) {
        oe2.p1 p1Var = oe2.p1.f319052a;
        gj0.c cVarB = p1Var.e().b(q3Var, p1Var.h(oe2.o1.f319025d));
        nt ntVar = new nt(ptVar);
        cVarB.getClass();
        cVarB.f247285d = ntVar;
        cVarB.c(imageView);
    }

    public final boolean a(List videoList, com.tencent.mm.protobuf.g gVar) {
        List list;
        kotlin.jvm.internal.o.g(videoList, "videoList");
        boolean zIsEmpty = videoList.isEmpty();
        int i16 = 0;
        FinderLiveAfterRecommendPanelView finderLiveAfterRecommendPanelView = this.f112863a;
        int i17 = 1;
        if (zIsEmpty || finderLiveAfterRecommendPanelView.getVisibility() == 0) {
            return finderLiveAfterRecommendPanelView.getVisibility() == 0;
        }
        this.f112866d = videoList;
        this.f112867e = gVar;
        if (videoList.isEmpty() || finderLiveAfterRecommendPanelView.getVisibility() == 0) {
            return true;
        }
        finderLiveAfterRecommendPanelView.getTitleView().setText(finderLiveAfterRecommendPanelView.getContext().getString(R.string.d3a));
        finderLiveAfterRecommendPanelView.getJumpBtnText().setText(finderLiveAfterRecommendPanelView.getContext().getString(R.string.ehi));
        finderLiveAfterRecommendPanelView.getJumpBtn().setOnClickListener(new ot(this));
        c(0);
        List list2 = this.f112866d;
        com.tencent.mm.protobuf.g gVar2 = this.f112867e;
        Context context = finderLiveAfterRecommendPanelView.getContext();
        int i18 = 0;
        for (Object obj : list2) {
            int i19 = i18 + 1;
            if (i18 < 0) {
                ph5.c0.p();
                throw null;
            }
            FinderItem finderItem = (FinderItem) obj;
            if (i18 >= 3 || finderItem.getMediaList().isEmpty()) {
                list = list2;
            } else {
                ViewGroup cardThree = i18 != 0 ? i18 != i17 ? finderLiveAfterRecommendPanelView.getCardThree() : finderLiveAfterRecommendPanelView.getCardTwo() : finderLiveAfterRecommendPanelView.getCardOne();
                q04 q04Var = (q04) ph5.n0.X(finderItem.getMediaList());
                if (q04Var == null) {
                    return true;
                }
                View viewInflate = LayoutInflater.from(context).inflate(R.layout.ala, (ViewGroup) null);
                viewInflate.setLayoutParams(new ViewGroup.LayoutParams((int) context.getResources().getDimension(R.dimen.f36474bu), (int) context.getResources().getDimension(R.dimen.f36486c5)));
                cardThree.removeAllViews();
                cardThree.addView(viewInflate);
                cardThree.setVisibility(i16);
                list = list2;
                cardThree.setOnClickListener(new lt(this, list2, i18, gVar2, cardThree, finderItem));
                View viewFindViewById = cardThree.findViewById(R.id.cl6);
                kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
                ImageView imageView = (ImageView) viewFindViewById;
                View viewFindViewById2 = cardThree.findViewById(R.id.i1g);
                kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
                ((TextView) viewFindViewById2).setText(com.tencent.mm.plugin.finder.assist.w2.g(1, finderItem.getLikeCount()));
                if (com.tencent.mm.sdk.platformtools.x8.K0(q04Var.getString(16))) {
                    b(imageView, this, new oe2.l1(q04Var, com.tencent.mm.plugin.finder.storage.f40.f119622f, null, null, 12, null));
                } else {
                    b(imageView, this, new oe2.a4(q04Var, com.tencent.mm.plugin.finder.storage.f40.f119621e, null, 4, null));
                }
                yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
                String strT = ah0.v.t(finderItem.getFeedObject().getId());
                p0Var.getClass();
                HashMap map = new HashMap();
                map.put("page_id", "1002");
                map.put("feed_id", strT);
                bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434472x1, map, null, null, null, null, false, 124, null);
                com.tencent.mm.sdk.platformtools.m2.j("HABBYGE-MALI.HellLiveVisitorReoprter", "report23057, page_id = " + ((String) map.get("page_id")) + ", feed_id = " + ((String) map.get("feed_id")), null);
            }
            list2 = list;
            i18 = i19;
            i16 = 0;
            i17 = 1;
        }
        return true;
    }

    public final void c(int i16) {
        FinderLiveAfterRecommendPanelView finderLiveAfterRecommendPanelView = this.f112863a;
        finderLiveAfterRecommendPanelView.setVisibility(i16);
        Context context = finderLiveAfterRecommendPanelView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (((bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class)).f14521e) {
            finderLiveAfterRecommendPanelView.setVisibility(8);
        }
    }
}
