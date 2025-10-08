package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class jw {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f112235a;

    /* renamed from: b, reason: collision with root package name */
    public final WeImageView f112236b;

    /* renamed from: c, reason: collision with root package name */
    public String f112237c;

    public jw(Context context, ViewGroup rootView) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(rootView, "rootView");
        TextView textView = new TextView(context);
        this.f112235a = textView;
        WeImageView weImageView = new WeImageView(context);
        this.f112236b = weImageView;
        this.f112237c = "";
        com.tencent.mm.ui.oj.o0(textView.getPaint(), 0.8f);
        textView.setTextColor(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_5));
        textView.setTextSize(0, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimension(R.dimen.f36410a7));
        textView.setBackgroundResource(R.drawable.a8x);
        textView.setPadding(s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 10.0f), textView.getPaddingTop(), s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 10.0f), textView.getPaddingBottom());
        Resources resources = context.getResources();
        weImageView.setImageDrawable(com.tencent.mm.ui.gk.e(context, R.raw.icons_filled_close, resources != null ? resources.getColor(R.color.BW_100_Alpha_0_5) : -1));
        if (rootView instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
            layoutParams.topMargin = s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 150.0f);
            rootView.addView(textView, layoutParams);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) context.getResources().getDimension(R.dimen.f36511cs), (int) context.getResources().getDimension(R.dimen.f36511cs));
            layoutParams2.topMargin = s65.x.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 150.0f);
            rootView.addView(weImageView, layoutParams2);
        } else {
            rootView.addView(textView);
            rootView.addView(weImageView);
        }
        ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
        int dimensionPixelOffset = (int) (com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a).x - com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f37285ys));
        if (dimensionPixelOffset > 0) {
            layoutParams3.width = dimensionPixelOffset;
        }
        if (layoutParams3 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams3).setMarginStart(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.f36506cn));
        }
        textView.setOnLongClickListener(new iw(this, context));
    }
}
