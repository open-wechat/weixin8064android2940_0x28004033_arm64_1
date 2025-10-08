package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Resources;
import android.graphics.Paint;
import android.os.Message;
import android.text.style.ImageSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.FinderLiveInterceptTouchRelativeLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes3.dex */
public final class pb0 extends i {
    public final oh5.g A;
    public final oh5.g B;

    /* renamed from: p */
    public final String f107813p;

    /* renamed from: q */
    public final oh5.g f107814q;

    /* renamed from: r */
    public final oh5.g f107815r;

    /* renamed from: s */
    public final oh5.g f107816s;

    /* renamed from: t */
    public final int f107817t;

    /* renamed from: u */
    public final int f107818u;

    /* renamed from: v */
    public final int f107819v;

    /* renamed from: w */
    public final int f107820w;

    /* renamed from: x */
    public View f107821x;

    /* renamed from: y */
    public final long f107822y;

    /* renamed from: z */
    public final oh5.g f107823z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pb0(ViewGroup root, aj0.c statusMonitor) throws Resources.NotFoundException {
        super(root, statusMonitor, null);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f107813p = "FinderLiveTopCommentPlugin";
        this.f107814q = oh5.h.a(new mb0(root));
        this.f107815r = oh5.h.a(new ab0(root));
        this.f107816s = oh5.h.a(new bb0(root));
        this.f107817t = 1;
        this.f107818u = 2;
        this.f107819v = 3;
        this.f107820w = 4;
        long jB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().b("FinderLiveTopCommentDisplayTimeSec", 10) * 1000;
        this.f107822y = jB;
        if (!v0()) {
            int dimensionPixelSize = root.getContext().getResources().getDimensionPixelSize(R.dimen.dp);
            root.setPadding(dimensionPixelSize, root.getPaddingTop(), dimensionPixelSize, root.getPaddingBottom());
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveTopCommentPlugin", "STAY_DURATION:" + jB, null);
        ((FinderLiveInterceptTouchRelativeLayout) root.findViewById(R.id.fnp)).setInterceptTouch(true);
        u1().getPaint().setStyle(Paint.Style.FILL_AND_STROKE);
        u1().getPaint().setStrokeWidth(1.0f);
        this.f107823z = oh5.h.a(new gb0(this));
        this.A = oh5.h.a(new ib0(root, this));
        this.B = oh5.h.a(new ob0(root, this));
    }

    public static final TextView s1(pb0 pb0Var) {
        return (TextView) ((oh5.n) pb0Var.f107814q).getValue();
    }

    public static final String t1(pb0 pb0Var, String str, ImageSpan imageSpan, String str2) {
        StringBuilder sb6 = new StringBuilder();
        StringBuilder sb7 = new StringBuilder("createTopCommentMsg:");
        if (str.length() > 0) {
            sb6.append(str);
            sb7.append("anchorTag:" + str + ',');
        }
        if (imageSpan != null) {
            sb6.append(" ");
            sb7.append("globalBadgeSpan:true,");
        }
        sb6.append(str2 == null ? "" : str2);
        sb7.append("content:" + str2 + '!');
        md2.k4 k4Var = md2.k4.f304092a;
        String str3 = pb0Var.f107813p;
        String string = sb7.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        k4Var.M2(str3, string);
        String string2 = sb6.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        return string2;
    }

    public static final String x1(boolean z16, boolean z17, boolean z18) throws Resources.NotFoundException {
        if (z16) {
            String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d60);
            kotlin.jvm.internal.o.d(string);
            return string;
        }
        if (z17) {
            String string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.dtf);
            kotlin.jvm.internal.o.d(string2);
            return string2;
        }
        if (z18) {
            String string3 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.nj1);
            kotlin.jvm.internal.o.d(string3);
            return string3;
        }
        String string4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.d5o);
        kotlin.jvm.internal.o.d(string4);
        return string4;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        super.O0();
        v1().removeMessages(this.f107817t);
        v1().removeMessages(this.f107818u);
        v1().removeMessages(this.f107819v);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void b1(boolean z16) {
        if (z16) {
            this.f3734d.setVisibility(8);
        } else {
            K0(this.f106922i);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final TextView u1() {
        return (TextView) this.f107815r.getValue();
    }

    public final com.tencent.mm.sdk.platformtools.q3 v1() {
        return (com.tencent.mm.sdk.platformtools.q3) ((oh5.n) this.f107823z).getValue();
    }

    public final void w1(View view) {
        int[] iArr = new int[2];
        g82.a.f236748a.e(view, iArr);
        int dimensionPixelOffset = iArr[1] + (v0() ? view.getContext().getResources().getDimensionPixelOffset(R.dimen.dh) : view.getContext().getResources().getDimensionPixelOffset(R.dimen.d7));
        ViewGroup viewGroup = this.f3734d;
        if (viewGroup.getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) layoutParams;
            layoutParams2.setMargins(layoutParams2.leftMargin, dimensionPixelOffset, layoutParams2.rightMargin, layoutParams2.bottomMargin);
            if (v0()) {
                layoutParams2.width = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).y;
            }
            viewGroup.setLayoutParams(layoutParams2);
        }
    }

    public final void y1(List msgList) {
        kotlin.jvm.internal.o.g(msgList, "msgList");
        Message messageObtainMessage = v1().obtainMessage();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(msgList);
        messageObtainMessage.obj = arrayList;
        messageObtainMessage.what = this.f107820w;
        v1().sendMessage(messageObtainMessage);
    }
}
