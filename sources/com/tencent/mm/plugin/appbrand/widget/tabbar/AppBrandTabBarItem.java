package com.tencent.mm.plugin.appbrand.widget.tabbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import is4.a;

/* loaded from: classes3.dex */
public class AppBrandTabBarItem extends RelativeLayout {
    public AppBrandTabBarItem(Context context) {
        super(context);
        a();
    }

    public final void a() {
        Context context = getContext();
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(0, 0);
        layoutParams.gravity = 16;
        layoutParams.weight = 1.0f;
        setLayoutParams(layoutParams);
        setId(R.id.a0b);
        boolean zE = a.E(getContext());
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setId(R.id.a0d);
        linearLayout.setOrientation(1);
        linearLayout.setGravity(1);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams2.addRule(13, -1);
        linearLayout.setLayoutParams(layoutParams2);
        ImageView imageView = new ImageView(context);
        imageView.setId(R.id.a0c);
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        int iB = zE ? a.b(getContext(), 34) : a.b(getContext(), 28);
        imageView.setLayoutParams(new ViewGroup.LayoutParams(iB, iB));
        linearLayout.addView(imageView);
        TextView textView = new TextView(context);
        textView.setId(R.id.a0g);
        textView.setTextSize(0, a.f(context, R.dimen.f36742ja) * a.m(getContext()));
        textView.setPadding(a.f(context, R.dimen.f36462bl), 0, a.f(context, R.dimen.f36462bl), 0);
        textView.setLayoutParams(new ViewGroup.LayoutParams(-2, -2));
        linearLayout.addView(textView);
        addView(linearLayout);
        TextView textView2 = new TextView(context);
        textView2.setId(R.id.a0a);
        textView2.setTextSize(0, a.f(context, R.dimen.f36741j9) * a.m(getContext()));
        textView2.setBackground(a.i(context, R.drawable.f37636dp));
        textView2.setTextAppearance(context, R.style.f50148rv);
        textView2.setGravity(17);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.addRule(6, R.id.a0d);
        layoutParams3.addRule(17, R.id.a0d);
        layoutParams3.setMarginStart(zE ? a.b(getContext(), -12) : a.b(getContext(), -8));
        textView2.setLayoutParams(layoutParams3);
        addView(textView2);
        View imageView2 = new ImageView(context);
        imageView2.setId(R.id.a0f);
        imageView2.setBackground(a.i(context, R.drawable.b8i));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(a.f(context, R.dimen.f36490c9), a.f(context, R.dimen.f36490c9));
        layoutParams4.addRule(6, R.id.a0d);
        layoutParams4.addRule(19, R.id.a0d);
        layoutParams4.setMarginEnd(zE ? a.b(getContext(), -1) : a.b(getContext(), -3));
        layoutParams4.topMargin = a.b(context, 1);
        imageView2.setLayoutParams(layoutParams4);
        addView(imageView2);
        View view = new View(context);
        view.setId(R.id.a0e);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-1, a.f(context, R.dimen.f36462bl));
        layoutParams5.addRule(18, R.id.a0d);
        layoutParams5.addRule(19, R.id.a0d);
        layoutParams5.addRule(12, -1);
        view.setLayoutParams(layoutParams5);
        addView(view);
    }

    public AppBrandTabBarItem(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        a();
    }
}
