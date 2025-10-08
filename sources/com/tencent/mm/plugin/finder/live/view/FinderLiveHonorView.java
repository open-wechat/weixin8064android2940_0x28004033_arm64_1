package com.tencent.mm.plugin.finder.live.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorSecondaryDeviceUI;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorWithoutAffinityUI;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001\u00a8\u0006\u0002"}, d2 = {"Lcom/tencent/mm/plugin/finder/live/view/FinderLiveHonorView;", "Landroid/widget/RelativeLayout;", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderLiveHonorView extends RelativeLayout {
    public static final /* synthetic */ int M = 0;
    public final TextView A;
    public final TextView B;
    public final TextView C;
    public final WeImageView D;
    public final WeImageView E;
    public final WeImageView F;
    public final View G;
    public final View H;
    public final View I;

    /* renamed from: J, reason: collision with root package name */
    public final md2.n4 f109599J;
    public final View K;
    public com.tencent.mm.plugin.finder.live.plugin.i L;

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f109600d;

    /* renamed from: e, reason: collision with root package name */
    public final View f109601e;

    /* renamed from: f, reason: collision with root package name */
    public final View f109602f;

    /* renamed from: g, reason: collision with root package name */
    public final View f109603g;

    /* renamed from: h, reason: collision with root package name */
    public final View f109604h;

    /* renamed from: i, reason: collision with root package name */
    public final View f109605i;

    /* renamed from: m, reason: collision with root package name */
    public final View f109606m;

    /* renamed from: n, reason: collision with root package name */
    public final View f109607n;

    /* renamed from: o, reason: collision with root package name */
    public final ImageView f109608o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f109609p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageView f109610q;

    /* renamed from: r, reason: collision with root package name */
    public final ImageView f109611r;

    /* renamed from: s, reason: collision with root package name */
    public final ImageView f109612s;

    /* renamed from: t, reason: collision with root package name */
    public final ImageView f109613t;

    /* renamed from: u, reason: collision with root package name */
    public final View f109614u;

    /* renamed from: v, reason: collision with root package name */
    public final View f109615v;

    /* renamed from: w, reason: collision with root package name */
    public final View f109616w;

    /* renamed from: x, reason: collision with root package name */
    public final TextView f109617x;

    /* renamed from: y, reason: collision with root package name */
    public final TextView f109618y;

    /* renamed from: z, reason: collision with root package name */
    public final TextView f109619z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveHonorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, null, 12, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x018d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(wq4.th1 r28, android.view.View r29, android.view.View r30, android.widget.TextView r31, android.widget.TextView r32, android.view.View r33, android.widget.ImageView r34, android.widget.ImageView r35, android.widget.ImageView r36, android.view.View r37, int r38, int r39, int r40, int r41) {
        /*
            Method dump skipped, instructions count: 888
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveHonorView.a(wq4.th1, android.view.View, android.view.View, android.widget.TextView, android.widget.TextView, android.view.View, android.widget.ImageView, android.widget.ImageView, android.widget.ImageView, android.view.View, int, int, int, int):void");
    }

    public final void b() {
        View view = this.f109601e;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/FinderLiveHonorView", "hideGuideView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/view/FinderLiveHonorView", "hideGuideView", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(com.tencent.mm.plugin.finder.live.plugin.i r19, wq4.th1 r20, wq4.th1 r21, wq4.th1 r22) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveHonorView.c(com.tencent.mm.plugin.finder.live.plugin.i, wq4.th1, wq4.th1, wq4.th1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(com.tencent.mm.plugin.finder.live.view.k0 r14) {
        /*
            r13 = this;
            java.lang.String r0 = "layout"
            kotlin.jvm.internal.o.g(r14, r0)
            r0 = 0
            r13.setVisibility(r0)
            r13.b()
            md2.k4 r1 = md2.k4.f304092a
            boolean r1 = r1.A1()
            java.lang.Class<zd2.v0> r2 = zd2.v0.class
            r3 = 1
            if (r1 != 0) goto L2d
            qb2.nc r1 = qb2.nc.f334681a
            androidx.lifecycle.c1 r1 = r1.i(r2)
            zd2.v0 r1 = (zd2.v0) r1
            if (r1 == 0) goto L27
            boolean r1 = r1.Q
            if (r1 != r3) goto L27
            r1 = r3
            goto L28
        L27:
            r1 = r0
        L28:
            if (r1 == 0) goto L2b
            goto L2d
        L2b:
            r1 = r0
            goto L2e
        L2d:
            r1 = r3
        L2e:
            if (r1 == 0) goto L31
            return
        L31:
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            com.tencent.mm.storage.y2 r4 = com.tencent.mm.storage.y2.USERINFO_ACCOUNT_LIVE_VISITOR_HONOR_RANK_IS_VISITOR_GUIDE_SHOWN_BOOLEAN_SYNC
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            java.lang.Object r1 = r1.m(r4, r5)
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.Boolean"
            kotlin.jvm.internal.o.e(r1, r5)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            qb2.nc r5 = qb2.nc.f334681a
            androidx.lifecycle.c1 r2 = r5.i(r2)
            zd2.v0 r2 = (zd2.v0) r2
            if (r2 == 0) goto L5d
            int r2 = r2.Q3()
            if (r2 != r3) goto L5d
            goto L5e
        L5d:
            r3 = r0
        L5e:
            if (r3 != 0) goto L61
            return
        L61:
            if (r1 != 0) goto Lc1
            rg0.b0 r1 = rg0.j1.u()
            com.tencent.mm.storage.r2 r1 = r1.d()
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
            r1.x(r4, r2)
            android.view.View r1 = r13.f109601e
            if (r1 != 0) goto L75
            goto Lb7
        L75:
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            java.lang.ThreadLocal r3 = je0.c.f279565a
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            r2.add(r3)
            java.util.Collections.reverse(r2)
            java.lang.Object[] r6 = r2.toArray()
            java.lang.String r7 = "com/tencent/mm/plugin/finder/live/view/FinderLiveHonorView"
            java.lang.String r8 = "showView"
            java.lang.String r9 = "(Lcom/tencent/mm/plugin/finder/live/view/FinderBaseLivePluginLayout;)V"
            java.lang.String r10 = "android/view/View_EXEC_"
            java.lang.String r11 = "setVisibility"
            java.lang.String r12 = "(I)V"
            r5 = r1
            ie0.a.d(r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.Object r0 = r2.get(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r1.setVisibility(r0)
            java.lang.String r6 = "com/tencent/mm/plugin/finder/live/view/FinderLiveHonorView"
            java.lang.String r7 = "showView"
            java.lang.String r8 = "(Lcom/tencent/mm/plugin/finder/live/view/FinderBaseLivePluginLayout;)V"
            java.lang.String r9 = "android/view/View_EXEC_"
            java.lang.String r10 = "setVisibility"
            java.lang.String r11 = "(I)V"
            r5 = r1
            ie0.a.f(r5, r6, r7, r8, r9, r10, r11)
        Lb7:
            if (r1 == 0) goto Lc1
            com.tencent.mm.plugin.finder.live.view.l7 r0 = new com.tencent.mm.plugin.finder.live.view.l7
            r0.<init>(r13, r14)
            r1.setOnClickListener(r0)
        Lc1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.FinderLiveHonorView.d(com.tencent.mm.plugin.finder.live.view.k0):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FinderLiveHonorView(Context context, AttributeSet attributeSet, int i16) {
        this(context, attributeSet, i16, null, 8, null);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public FinderLiveHonorView(Context context, AttributeSet attributeSet, int i16, md2.n4 n4Var, int i17, kotlin.jvm.internal.i iVar) {
        attributeSet = (i17 & 2) != 0 ? null : attributeSet;
        i16 = (i17 & 4) != 0 ? 0 : i16;
        n4Var = (i17 & 8) != 0 ? null : n4Var;
        kotlin.jvm.internal.o.g(context, "context");
        super(context, attributeSet, i16);
        if (n4Var == null) {
            if (!(context instanceof FinderLiveAnchorWithoutAffinityUI) && !(context instanceof FinderLiveAnchorSecondaryDeviceUI)) {
                n4Var = md2.n4.f304135e;
            } else {
                n4Var = md2.n4.f304134d;
            }
        }
        md2.n4 n4Var2 = n4Var;
        this.f109599J = n4Var2;
        md2.p4 p4Var = md2.p4.f304158a;
        Context context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        Context context3 = getContext();
        kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
        LayoutInflater layoutInflater = ((Activity) context3).getLayoutInflater();
        kotlin.jvm.internal.o.f(layoutInflater, "getLayoutInflater(...)");
        View viewB = p4Var.b(R.layout.at6, this, true, n4Var2, context2, layoutInflater);
        ImageView imageView = (ImageView) viewB.findViewById(R.id.hkh);
        this.f109600d = imageView;
        if (imageView != null) {
            kotlinx.coroutines.x0 x0VarB = kotlinx.coroutines.y0.b();
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.l.d(x0VarB, kotlinx.coroutines.internal.b0.f293133a, null, new i7(imageView, null), 2, null);
        }
        this.K = viewB.findViewById(R.id.a4e);
        this.f109601e = viewB.findViewById(R.id.f4s);
        this.f109602f = viewB.findViewById(R.id.f41852hm1);
        this.f109603g = viewB.findViewById(R.id.hm_);
        this.f109604h = viewB.findViewById(R.id.hmi);
        this.f109605i = viewB.findViewById(R.id.f41851hm0);
        this.f109606m = viewB.findViewById(R.id.hm9);
        this.f109607n = viewB.findViewById(R.id.hmh);
        this.f109608o = (ImageView) viewB.findViewById(R.id.hlw);
        this.f109609p = (ImageView) viewB.findViewById(R.id.f41856hm5);
        this.f109610q = (ImageView) viewB.findViewById(R.id.hmd);
        this.f109611r = (ImageView) viewB.findViewById(R.id.hly);
        this.f109612s = (ImageView) viewB.findViewById(R.id.hm7);
        this.f109613t = (ImageView) viewB.findViewById(R.id.hmf);
        this.f109614u = viewB.findViewById(R.id.m6i);
        this.f109615v = viewB.findViewById(R.id.m6j);
        this.f109616w = viewB.findViewById(R.id.m6k);
        TextView textView = (TextView) viewB.findViewById(R.id.f41854hm3);
        if (textView != null) {
            sj.a(textView);
        } else {
            textView = null;
        }
        this.f109617x = textView;
        TextView textView2 = (TextView) viewB.findViewById(R.id.hmb);
        if (textView2 != null) {
            sj.a(textView2);
        } else {
            textView2 = null;
        }
        this.f109618y = textView2;
        TextView textView3 = (TextView) viewB.findViewById(R.id.hmk);
        if (textView3 != null) {
            sj.a(textView3);
        } else {
            textView3 = null;
        }
        this.f109619z = textView3;
        TextView textView4 = (TextView) viewB.findViewById(R.id.hlz);
        if (textView4 != null) {
            sj.a(textView4);
        } else {
            textView4 = null;
        }
        this.A = textView4;
        TextView textView5 = (TextView) viewB.findViewById(R.id.hm8);
        if (textView5 != null) {
            sj.a(textView5);
        } else {
            textView5 = null;
        }
        this.B = textView5;
        TextView textView6 = (TextView) viewB.findViewById(R.id.hmg);
        if (textView6 != null) {
            sj.a(textView6);
        } else {
            textView6 = null;
        }
        this.C = textView6;
        this.D = (WeImageView) viewB.findViewById(R.id.hn_);
        this.E = (WeImageView) viewB.findViewById(R.id.hna);
        this.F = (WeImageView) viewB.findViewById(R.id.hnb);
        this.G = viewB.findViewById(R.id.f41853hm2);
        this.H = viewB.findViewById(R.id.hma);
        this.I = viewB.findViewById(R.id.hmj);
        setVisibility(8);
        c(null, null, null, null);
    }
}
