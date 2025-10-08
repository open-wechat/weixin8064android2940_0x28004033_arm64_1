package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.Arrays;

/* loaded from: classes.dex */
public final class vk {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f113448a;

    /* renamed from: b, reason: collision with root package name */
    public final ViewGroup f113449b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.a f113450c;

    /* renamed from: d, reason: collision with root package name */
    public final LiveBottomSheetPanel f113451d;

    /* renamed from: e, reason: collision with root package name */
    public final View f113452e;

    /* renamed from: f, reason: collision with root package name */
    public final View f113453f;

    public vk(MMActivity activity, ViewGroup licenseContainer, di5.a aVar) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(licenseContainer, "licenseContainer");
        this.f113448a = activity;
        this.f113449b = licenseContainer;
        this.f113450c = aVar;
        LiveBottomSheetPanel liveBottomSheetPanel = (LiveBottomSheetPanel) licenseContainer.findViewById(R.id.fgg);
        this.f113451d = liveBottomSheetPanel;
        TextView tipTv = (TextView) licenseContainer.findViewById(R.id.fgi);
        TextView textView = (TextView) licenseContainer.findViewById(R.id.fgf);
        TextView textView2 = (TextView) licenseContainer.findViewById(R.id.fgk);
        View viewFindViewById = licenseContainer.findViewById(R.id.fgd);
        this.f113452e = viewFindViewById;
        View viewFindViewById2 = licenseContainer.findViewById(R.id.fge);
        this.f113453f = viewFindViewById2;
        liveBottomSheetPanel.setTranslationY(com.tencent.mm.ui.nk.b(activity).y);
        liveBottomSheetPanel.setOnVisibilityListener(new pk(this));
        if (md2.k4.f304092a.Z1(activity)) {
            ViewGroup.LayoutParams layoutParams = liveBottomSheetPanel.getLayoutParams();
            layoutParams.width = com.tencent.mm.ui.nk.b(activity).y;
            liveBottomSheetPanel.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = viewFindViewById2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin += com.tencent.mm.ui.nk.c(licenseContainer.getContext());
        }
        kotlin.jvm.internal.o.f(tipTv, "tipTv");
        String string = tipTv.getContext().getResources().getString(R.string.d4l);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = tipTv.getContext().getResources().getString(R.string.d5n);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String string3 = tipTv.getContext().getResources().getString(R.string.dlx);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String str = String.format(string3, Arrays.copyOf(new Object[]{string, string2}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        int I = wk5.n0.I(str, string, 0, false, 6, null);
        int length = string.length() + I;
        int I2 = wk5.n0.I(str, string2, 0, false, 6, null);
        int length2 = string2.length() + I2;
        SpannableString spannableString = new SpannableString(str);
        tk tkVar = new tk(this);
        uk ukVar = new uk(this);
        spannableString.setSpan(tkVar, I, length, 33);
        spannableString.setSpan(ukVar, I2, length2, 33);
        tipTv.setHighlightColor(tipTv.getContext().getResources().getColor(android.R.color.transparent));
        tipTv.setMovementMethod(LinkMovementMethod.getInstance());
        tipTv.setText(spannableString);
        textView2.setOnClickListener(new qk(this));
        textView.setOnClickListener(new rk(this));
        viewFindViewById.setOnClickListener(new sk(this));
    }

    public final void a() {
        LiveBottomSheetPanel contentGroup = this.f113451d;
        kotlin.jvm.internal.o.f(contentGroup, "contentGroup");
        LiveBottomSheetPanel.b(contentGroup, null, 1, null);
    }
}
