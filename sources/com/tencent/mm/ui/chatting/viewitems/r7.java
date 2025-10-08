package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMPinProgressBtn;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class r7 extends g0 {
    public LinearLayout A;
    public LinearLayout B;
    public ImageView C;
    public final oh5.g D = oh5.h.a(q7.f192151d);

    /* renamed from: b, reason: collision with root package name */
    public View f192234b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f192235c;

    /* renamed from: d, reason: collision with root package name */
    public MMImageView f192236d;

    /* renamed from: e, reason: collision with root package name */
    public MMNeat7extView f192237e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f192238f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f192239g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f192240h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f192241i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f192242j;

    /* renamed from: k, reason: collision with root package name */
    public LinearLayout f192243k;

    /* renamed from: l, reason: collision with root package name */
    public TextView f192244l;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f192245m;

    /* renamed from: n, reason: collision with root package name */
    public MMPinProgressBtn f192246n;

    /* renamed from: o, reason: collision with root package name */
    public ImageView f192247o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f192248p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f192249q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f192250r;

    /* renamed from: s, reason: collision with root package name */
    public ImageView f192251s;

    /* renamed from: t, reason: collision with root package name */
    public LinearLayout f192252t;

    /* renamed from: u, reason: collision with root package name */
    public ViewGroup f192253u;

    /* renamed from: v, reason: collision with root package name */
    public LinearLayout f192254v;

    /* renamed from: w, reason: collision with root package name */
    public RelativeLayout f192255w;

    /* renamed from: x, reason: collision with root package name */
    public View f192256x;

    /* renamed from: y, reason: collision with root package name */
    public ViewStub f192257y;

    /* renamed from: z, reason: collision with root package name */
    public ImageView f192258z;

    public final r7 a(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        super.create(view);
        this.f192234b = view.findViewById(R.id.bjy);
        View viewFindViewById = view.findViewById(R.id.brc);
        TextView textView = viewFindViewById instanceof TextView ? (TextView) viewFindViewById : null;
        if (textView != null) {
            this.userTV = textView;
        }
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        ProgressBar progressBar = (ProgressBar) view.findViewById(R.id.ott);
        this.uploadingPB = progressBar;
        if (z16) {
            this.f192235c = (ImageView) view.findViewById(R.id.bqz);
        } else if (progressBar != null) {
            progressBar.setVisibility(8);
        }
        View viewFindViewById2 = view.findViewById(R.id.bjs);
        this.f192236d = viewFindViewById2 instanceof MMImageView ? (MMImageView) viewFindViewById2 : null;
        View viewFindViewById3 = view.findViewById(R.id.bju);
        this.f192237e = viewFindViewById3 instanceof MMNeat7extView ? (MMNeat7extView) viewFindViewById3 : null;
        View viewFindViewById4 = view.findViewById(R.id.bjx);
        this.f192244l = viewFindViewById4 instanceof TextView ? (TextView) viewFindViewById4 : null;
        View viewFindViewById5 = view.findViewById(R.id.f40323bj2);
        this.f192238f = viewFindViewById5 instanceof TextView ? (TextView) viewFindViewById5 : null;
        View viewFindViewById6 = view.findViewById(R.id.bjp);
        this.f192239g = viewFindViewById6 instanceof TextView ? (TextView) viewFindViewById6 : null;
        View viewFindViewById7 = view.findViewById(R.id.bjm);
        this.f192240h = viewFindViewById7 instanceof ImageView ? (ImageView) viewFindViewById7 : null;
        View viewFindViewById8 = view.findViewById(R.id.bjo);
        this.f192242j = viewFindViewById8 instanceof TextView ? (TextView) viewFindViewById8 : null;
        View viewFindViewById9 = view.findViewById(R.id.bjn);
        this.f192241i = viewFindViewById9 instanceof ImageView ? (ImageView) viewFindViewById9 : null;
        View viewFindViewById10 = view.findViewById(R.id.bjl);
        this.f192243k = viewFindViewById10 instanceof LinearLayout ? (LinearLayout) viewFindViewById10 : null;
        View viewFindViewById11 = view.findViewById(R.id.bjq);
        this.f192245m = viewFindViewById11 instanceof ImageView ? (ImageView) viewFindViewById11 : null;
        View viewFindViewById12 = view.findViewById(R.id.bl6);
        this.f192246n = viewFindViewById12 instanceof MMPinProgressBtn ? (MMPinProgressBtn) viewFindViewById12 : null;
        View viewFindViewById13 = this.convertView.findViewById(R.id.bkq);
        this.f192247o = viewFindViewById13 instanceof ImageView ? (ImageView) viewFindViewById13 : null;
        View viewFindViewById14 = this.convertView.findViewById(R.id.f40374br0);
        this.f192248p = viewFindViewById14 instanceof ImageView ? (ImageView) viewFindViewById14 : null;
        View viewFindViewById15 = view.findViewById(R.id.bj_);
        this.f192249q = viewFindViewById15 instanceof ImageView ? (ImageView) viewFindViewById15 : null;
        View viewFindViewById16 = view.findViewById(R.id.bix);
        this.f192250r = viewFindViewById16 instanceof TextView ? (TextView) viewFindViewById16 : null;
        View viewFindViewById17 = view.findViewById(R.id.bjk);
        this.f192251s = viewFindViewById17 instanceof ImageView ? (ImageView) viewFindViewById17 : null;
        View viewFindViewById18 = view.findViewById(R.id.bkf);
        this.checkBox = viewFindViewById18 instanceof CheckBox ? (CheckBox) viewFindViewById18 : null;
        this.maskView = view.findViewById(R.id.bpa);
        View viewFindViewById19 = view.findViewById(R.id.brc);
        this.userTV = viewFindViewById19 instanceof TextView ? (TextView) viewFindViewById19 : null;
        View viewFindViewById20 = view.findViewById(R.id.a1l);
        this.f192252t = viewFindViewById20 instanceof LinearLayout ? (LinearLayout) viewFindViewById20 : null;
        View viewFindViewById21 = view.findViewById(R.id.inu);
        this.f192253u = viewFindViewById21 instanceof ViewGroup ? (ViewGroup) viewFindViewById21 : null;
        View viewFindViewById22 = view.findViewById(R.id.bjy);
        this.f192254v = viewFindViewById22 instanceof LinearLayout ? (LinearLayout) viewFindViewById22 : null;
        View viewFindViewById23 = view.findViewById(R.id.bkg);
        this.clickArea = viewFindViewById23 instanceof ViewGroup ? (ViewGroup) viewFindViewById23 : null;
        this.f192256x = view.findViewById(R.id.biy);
        View viewFindViewById24 = view.findViewById(R.id.bjr);
        this.f192255w = viewFindViewById24 instanceof RelativeLayout ? (RelativeLayout) viewFindViewById24 : null;
        View viewFindViewById25 = view.findViewById(R.id.ken);
        this.f192257y = viewFindViewById25 instanceof ViewStub ? (ViewStub) viewFindViewById25 : null;
        View viewFindViewById26 = view.findViewById(R.id.bkt);
        this.f192258z = viewFindViewById26 instanceof ImageView ? (ImageView) viewFindViewById26 : null;
        this.A = (LinearLayout) view.findViewById(R.id.bjb);
        this.C = (ImageView) view.findViewById(R.id.js9);
        this.B = (LinearLayout) view.findViewById(R.id.js8);
        return this;
    }

    public final void b(View view) {
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderLiveTheme$AppMsgFinderLiveThemeHolder", "safeSetGone", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgFinderLiveTheme$AppMsgFinderLiveThemeHolder", "safeSetGone", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f192234b;
    }
}
