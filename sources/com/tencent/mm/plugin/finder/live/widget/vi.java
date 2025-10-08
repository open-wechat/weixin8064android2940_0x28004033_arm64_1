package com.tencent.mm.plugin.finder.live.widget;

import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;

/* loaded from: classes3.dex */
public final class vi {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f113439a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f113440b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f113441c;

    /* renamed from: d, reason: collision with root package name */
    public final LiveBottomSheetPanel f113442d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f113443e;

    /* renamed from: f, reason: collision with root package name */
    public final View f113444f;

    /* renamed from: g, reason: collision with root package name */
    public final View f113445g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f113446h;

    public vi(MMActivity activity, ViewGroup licenseContainer, di5.a aVar) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(licenseContainer, "licenseContainer");
        this.f113439a = activity;
        this.f113440b = licenseContainer;
        this.f113441c = aVar;
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) licenseContainer.findViewById(R.id.fgg);
        this.f113442d = liveBottomSheetPanel;
        TextView tipTv = (TextView) licenseContainer.findViewById(R.id.fgi);
        this.f113443e = tipTv;
        TextView textView = (TextView) licenseContainer.findViewById(R.id.fgf);
        TextView textView2 = (TextView) licenseContainer.findViewById(R.id.fgk);
        View viewFindViewById = licenseContainer.findViewById(R.id.fgd);
        this.f113444f = viewFindViewById;
        View viewFindViewById2 = licenseContainer.findViewById(R.id.fge);
        this.f113445g = viewFindViewById2;
        liveBottomSheetPanel.setTranslationY(com.tencent.mm.ui.nk.b(activity).y);
        liveBottomSheetPanel.setOnVisibilityListener(new ri(this));
        ViewGroup.LayoutParams layoutParams = viewFindViewById2.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin += com.tencent.mm.ui.nk.c(licenseContainer.getContext());
        kotlin.jvm.internal.o.f(tipTv, "tipTv");
        b(tipTv);
        textView2.setOnClickListener(new si(this));
        textView.setOnClickListener(new ti(this));
        com.tencent.mm.ui.sj.a(textView2);
        com.tencent.mm.ui.sj.a(textView);
        viewFindViewById.setOnClickListener(new ui(this));
    }

    public final void a() {
        LiveBottomSheetPanel contentGroup = this.f113442d;
        kotlin.jvm.internal.o.f(contentGroup, "contentGroup");
        LiveBottomSheetPanel.b(contentGroup, null, 1, null);
    }

    public final void b(TextView textView) {
        SpannableString spannableStringH = com.tencent.mm.plugin.finder.assist.b3.f96532a.h(this.f113439a, R.string.dgj, this.f113446h);
        textView.setHighlightColor(textView.getContext().getResources().getColor(android.R.color.transparent));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableStringH);
    }
}
