package com.tencent.mm.plugin.finder.convert;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;
import com.tencent.mm.plugin.sns.ui.view.ImageIndicatorView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.RingProgressView;

/* loaded from: classes2.dex */
public final class jt extends androidx.recyclerview.widget.h3 {
    public final ImageView A;
    public final TextView B;
    public final View C;
    public final ImageView D;
    public final oh5.g E;

    /* renamed from: d, reason: collision with root package name */
    public final String f98134d;

    /* renamed from: e, reason: collision with root package name */
    public final View f98135e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f98136f;

    /* renamed from: g, reason: collision with root package name */
    public final WeImageView f98137g;

    /* renamed from: h, reason: collision with root package name */
    public final ImageIndicatorView f98138h;

    /* renamed from: i, reason: collision with root package name */
    public final FinderLiveOnliveWidget f98139i;

    /* renamed from: m, reason: collision with root package name */
    public final FinderLiveOnliveWidget f98140m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f98141n;

    /* renamed from: o, reason: collision with root package name */
    public final TextView f98142o;

    /* renamed from: p, reason: collision with root package name */
    public final View f98143p;

    /* renamed from: q, reason: collision with root package name */
    public final RingProgressView f98144q;

    /* renamed from: r, reason: collision with root package name */
    public final View f98145r;

    /* renamed from: s, reason: collision with root package name */
    public final View f98146s;

    /* renamed from: t, reason: collision with root package name */
    public final View f98147t;

    /* renamed from: u, reason: collision with root package name */
    public final TextView f98148u;

    /* renamed from: v, reason: collision with root package name */
    public final TextView f98149v;

    /* renamed from: w, reason: collision with root package name */
    public final View f98150w;

    /* renamed from: x, reason: collision with root package name */
    public ValueAnimator f98151x;

    /* renamed from: y, reason: collision with root package name */
    public final View f98152y;

    /* renamed from: z, reason: collision with root package name */
    public final View f98153z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jt(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f98134d = "Finder.FinderProfileUIMediaViewHolder";
        this.E = oh5.h.a(ht.f97969d);
        this.f98135e = itemView.findViewById(R.id.fsw);
        View viewFindViewById = itemView.findViewById(R.id.f41436fz0);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f98136f = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.h9l);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f98138h = (ImageIndicatorView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.ffc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f98139i = (FinderLiveOnliveWidget) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.f98);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f98140m = (FinderLiveOnliveWidget) viewFindViewById4;
        this.f98137g = (WeImageView) itemView.findViewById(R.id.l9_);
        View viewFindViewById5 = itemView.findViewById(R.id.f42759l95);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f98142o = (TextView) viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.lb7);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f98144q = (RingProgressView) viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.lb6);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f98145r = viewFindViewById7;
        View viewFindViewById8 = itemView.findViewById(R.id.l96);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        this.f98146s = viewFindViewById8;
        View viewFindViewById9 = itemView.findViewById(R.id.l9e);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f98147t = viewFindViewById9;
        View viewFindViewById10 = itemView.findViewById(R.id.l9g);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        this.f98148u = (TextView) viewFindViewById10;
        View viewFindViewById11 = itemView.findViewById(R.id.fz6);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f98141n = (ImageView) viewFindViewById11;
        View viewFindViewById12 = itemView.findViewById(R.id.lqw);
        kotlin.jvm.internal.o.f(viewFindViewById12, "findViewById(...)");
        this.f98143p = viewFindViewById12;
        View viewFindViewById13 = itemView.findViewById(R.id.knz);
        kotlin.jvm.internal.o.f(viewFindViewById13, "findViewById(...)");
        this.f98150w = viewFindViewById13;
        this.f98149v = (TextView) itemView.findViewById(R.id.o7z);
        View viewFindViewById14 = itemView.findViewById(R.id.a_7);
        kotlin.jvm.internal.o.f(viewFindViewById14, "findViewById(...)");
        this.f98152y = viewFindViewById14;
        this.f98153z = itemView.findViewById(R.id.a8l);
        View viewFindViewById15 = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById15, "findViewById(...)");
        this.A = (ImageView) viewFindViewById15;
        View viewFindViewById16 = itemView.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById16, "findViewById(...)");
        this.B = (TextView) viewFindViewById16;
        this.C = itemView.findViewById(R.id.l5r);
        this.D = (ImageView) itemView.findViewById(R.id.f42756l91);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(com.tencent.mm.plugin.finder.model.BaseFinderFeed r15) {
        /*
            r14 = this;
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r15.getFeedObject()
            wq4.jp1 r0 = r0.getLiveInfo()
            r1 = 2
            r2 = 0
            if (r0 == 0) goto L14
            int r0 = r0.getInteger(r1)
            r3 = 1
            if (r0 != r3) goto L14
            goto L15
        L14:
            r3 = r2
        L15:
            com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget r0 = r14.f98140m
            com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget r4 = r14.f98139i
            r5 = 8
            if (r3 == 0) goto Le8
            r4.setVisibility(r2)
            java.lang.Class<s00.x0> r3 = s00.x0.class
            bv4.m r6 = bv4.n0.c(r3)
            s00.x0 r6 = (s00.x0) r6
            bv4.m r3 = bv4.n0.c(r3)
            s00.x0 r3 = (s00.x0) r3
            com.tencent.mm.plugin.finder.storage.FinderItem r7 = r15.getFeedObject()
            wq4.jp1 r7 = r7.getLiveInfo()
            com.tencent.mm.feature.finder.live.v4 r3 = (com.tencent.mm.feature.finder.live.v4) r3
            boolean r3 = r3.ae(r7)
            if (r3 == 0) goto L40
            r3 = r1
            goto L41
        L40:
            r3 = r2
        L41:
            wq4.s12 r7 = new wq4.s12
            r7.<init>()
            com.tencent.mm.plugin.finder.storage.FinderItem r8 = r15.getFeedObject()
            wq4.jp1 r8 = r8.getLiveInfo()
            if (r8 == 0) goto L57
            r9 = 37
            int r8 = r8.getInteger(r9)
            goto L58
        L57:
            r8 = r2
        L58:
            r9 = 38
            java.lang.Integer r8 = java.lang.Integer.valueOf(r8)
            r7.set(r9, r8)
            com.tencent.mm.feature.finder.live.v4 r6 = (com.tencent.mm.feature.finder.live.v4) r6
            r6.gf(r4, r2, r3, r7)
            r0.setVisibility(r5)
            com.tencent.mm.ui.widget.imageview.WeImageView r0 = r14.f98137g
            if (r0 != 0) goto L6e
            goto L71
        L6e:
            r0.setVisibility(r5)
        L71:
            com.tencent.mm.plugin.finder.storage.FinderItem r15 = r15.getFeedObject()
            wq4.jp1 r15 = r15.getLiveInfo()
            if (r15 == 0) goto L82
            r0 = 10
            int r15 = r15.getInteger(r0)
            goto L83
        L82:
            r15 = r2
        L83:
            android.widget.TextView r0 = r14.f98148u
            if (r15 <= 0) goto La0
            android.view.View r2 = r14.itemView
            android.content.Context r2 = r2.getContext()
            java.lang.String r15 = com.tencent.mm.plugin.finder.assist.w2.g(r1, r15)
            java.lang.Object[] r15 = new java.lang.Object[]{r15}
            r1 = 2131764665(0x7f1025b9, float:1.916047E38)
            java.lang.String r15 = r2.getString(r1, r15)
            r0.setText(r15)
            goto Lee
        La0:
            r0.setVisibility(r5)
            android.view.View r15 = r14.f98147t
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.lang.ThreadLocal r1 = je0.c.f279565a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
            r0.add(r1)
            java.util.Collections.reverse(r0)
            java.lang.Object[] r7 = r0.toArray()
            java.lang.String r8 = "com/tencent/mm/plugin/finder/convert/FinderProfileUIMediaViewHolder"
            java.lang.String r9 = "bindLive"
            java.lang.String r10 = "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V"
            java.lang.String r11 = "android/view/View_EXEC_"
            java.lang.String r12 = "setVisibility"
            java.lang.String r13 = "(I)V"
            r6 = r15
            ie0.a.d(r6, r7, r8, r9, r10, r11, r12, r13)
            java.lang.Object r0 = r0.get(r2)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r15.setVisibility(r0)
            java.lang.String r7 = "com/tencent/mm/plugin/finder/convert/FinderProfileUIMediaViewHolder"
            java.lang.String r8 = "bindLive"
            java.lang.String r9 = "(Lcom/tencent/mm/plugin/finder/model/BaseFinderFeed;)V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            r6 = r15
            ie0.a.f(r6, r7, r8, r9, r10, r11, r12)
            goto Lee
        Le8:
            r4.setVisibility(r5)
            r0.setVisibility(r2)
        Lee:
            android.widget.TextView r15 = r14.f98142o
            r15.setVisibility(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.jt.h(com.tencent.mm.plugin.finder.model.BaseFinderFeed):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:166:0x06a5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0ce2  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0ce9  */
    /* JADX WARN: Removed duplicated region for block: B:298:0x0d4b  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x0d54  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0d67  */
    /* JADX WARN: Removed duplicated region for block: B:303:0x0d70  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void i(com.tencent.mm.plugin.finder.model.BaseFinderFeed r45, int r46, boolean r47, boolean r48, di5.l r49) {
        /*
            Method dump skipped, instructions count: 3454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.convert.jt.i(com.tencent.mm.plugin.finder.model.BaseFinderFeed, int, boolean, boolean, di5.l):void");
    }

    public final boolean j(BaseFinderFeed baseFinderFeed) {
        b32.s1 contact = baseFinderFeed.getContact();
        String str = contact != null ? contact.field_username : null;
        Context context = this.itemView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (!wk5.i0.o(str, np2.c.e(context), false, 2, null)) {
            return false;
        }
        Object tag = this.itemView.getTag(R.id.l8m);
        return kotlin.jvm.internal.o.b(tag instanceof Boolean ? (Boolean) tag : null, Boolean.TRUE);
    }
}
