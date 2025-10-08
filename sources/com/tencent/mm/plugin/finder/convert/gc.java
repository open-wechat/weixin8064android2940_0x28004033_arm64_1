package com.tencent.mm.plugin.finder.convert;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.RoundLinearLayout;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.a20;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes2.dex */
public final class gc implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97849d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f97850e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f97851f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ od f97852g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f97853h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ float f97854i;

    public gc(c75.s0 s0Var, List list, int i16, od odVar, List list2, float f16) {
        this.f97849d = s0Var;
        this.f97850e = list;
        this.f97851f = i16;
        this.f97852g = odVar;
        this.f97853h = list2;
        this.f97854i = f16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView;
        int iIntValue;
        c75.s0 holder = this.f97849d;
        Object tag = holder.itemView.getTag(R.id.edv);
        if (kotlin.jvm.internal.o.b(tag instanceof Boolean ? (Boolean) tag : null, Boolean.FALSE)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullConvert", "no focus, no avatarAnimator", null);
            return;
        }
        List list = this.f97853h;
        float f16 = this.f97854i;
        od odVar = this.f97852g;
        List avatarLayoutList = this.f97850e;
        fc fcVar = new fc(odVar, list, avatarLayoutList, f16);
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(avatarLayoutList, "avatarLayoutList");
        RoundLinearLayout roundLinearLayout = (RoundLinearLayout) holder.n(R.id.i1_);
        if (roundLinearLayout == null || (imageView = (ImageView) holder.n(R.id.i19)) == null) {
            return;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) holder.f20435i;
        LinkedList linkedListH = jm2.m1.f281151h.h(baseFinderFeed.getFeedObject().getFeedObject());
        roundLinearLayout.setRadius(0.1f);
        roundLinearLayout.getChildAt(0).setBackground(null);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).ma(imageView, nt0.w1.s(), 0.0f);
        roundLinearLayout.setVisibility(0);
        ViewGroup viewGroup = (ViewGroup) holder.n(R.id.lkg);
        if (viewGroup == null) {
            return;
        }
        View viewN = holder.n(R.id.h6i);
        Rect rect = new Rect();
        viewGroup.getGlobalVisibleRect(rect);
        Rect rect2 = new Rect();
        viewN.getGlobalVisibleRect(rect2);
        int i16 = rect2.top - rect.top;
        int i17 = rect2.left - rect.left;
        int size = linkedListH.size();
        int i18 = this.f97851f;
        int size2 = size <= 3 ? (linkedListH.size() - 1) * i18 : linkedListH.size() > 3 ? i18 * 2 : 0;
        int i19 = (int) (rect2.left - (i17 * 0.5f));
        int i26 = (int) (rect2.top - (i16 * 2.0f));
        int i27 = rect.left + size2;
        if (rg0.j1.u().d().o(com.tencent.mm.storage.y2.USERINFO_FINDER_LIKE_ANIMATION_SVR_DISABLE_BOOLEAN_SYNC, false)) {
            iIntValue = 0;
        } else {
            a20 a20Var = a20.f118939a;
            iIntValue = ((Number) ((o32.g) ((oh5.n) a20.f119036g6).getValue()).p()).intValue();
        }
        Context context = holder.f20431e;
        int dimension = i27 + ((iIntValue != 1 || linkedListH.size() < 1) ? 0 : (int) context.getResources().getDimension(R.dimen.f36462bl));
        int i28 = rect.top;
        int iB = linkedListH.size() != 1 ? is4.a.b(context, 2) : 0;
        Path path = new Path();
        path.moveTo(rect2.left, rect2.top);
        path.quadTo(i19, i26, dimension, i28 + iB);
        PathMeasure pathMeasure = new PathMeasure(path, false);
        roundLinearLayout.setVisibility(0);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, pathMeasure.getLength());
        valueAnimatorOfFloat.setDuration(470L);
        valueAnimatorOfFloat.setInterpolator(new pn2.a(0.6f));
        float[] fArr = new float[2];
        di5.a aVar = pn2.f0.f329015c;
        if (aVar != null) {
            holder.itemView.removeCallbacks(new pn2.a0(aVar));
        }
        com.tencent.mm.sdk.platformtools.m2.j("LikeIconAnimationHelper", "register runnable", null);
        pn2.c cVar = new pn2.c(baseFinderFeed, avatarLayoutList, fcVar, holder);
        pn2.f0.f329015c = cVar;
        holder.itemView.postDelayed(new pn2.a0(cVar), 250L);
        valueAnimatorOfFloat.addUpdateListener(new pn2.d(pathMeasure, fArr, roundLinearLayout));
        valueAnimatorOfFloat.addListener(new pn2.e(roundLinearLayout, avatarLayoutList, baseFinderFeed, holder, viewGroup));
        valueAnimatorOfFloat.start();
        pn2.f0.f329014b = valueAnimatorOfFloat;
    }
}
