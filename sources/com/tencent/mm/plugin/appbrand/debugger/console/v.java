package com.tencent.mm.plugin.appbrand.debugger.console;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class v extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final di5.a f73289d;

    /* renamed from: e, reason: collision with root package name */
    public final di5.a f73290e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f73291f;

    /* renamed from: g, reason: collision with root package name */
    public final f0 f73292g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(Context context, di5.a aVar, di5.a aVar2) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.f73289d = aVar;
        this.f73290e = aVar2;
        setOrientation(1);
        Object obj = u3.j.f369215a;
        setBackgroundColor(u3.f.a(context, R.color.f35330a));
        setVisibility(4);
        post(new q(this));
        f0 f0Var = new f0(context);
        addView(f0Var, new LinearLayout.LayoutParams(-1, 0, 1.0f));
        this.f73292g = f0Var;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setBackgroundColor(u3.f.a(context, R.color.f35333d));
        TextView textView = new TextView(context);
        textView.setGravity(17);
        int iF = is4.a.f(context, R.dimen.f36490c9);
        textView.setPadding(0, iF, 0, iF);
        textView.setTextColor(u3.f.a(context, R.color.FG_0));
        textView.setTextSize(0, is4.a.f(context, R.dimen.f36730iy));
        textView.setText("Clear");
        textView.setOnClickListener(new r(this));
        linearLayout.addView(textView, new LinearLayout.LayoutParams(0, -2, 1.0f));
        View view = new View(context);
        int iF2 = is4.a.f(context, R.dimen.f36462bl);
        view.setPadding(0, iF2, 0, iF2);
        view.setBackgroundColor(u3.f.a(context, R.color.FG_3));
        linearLayout.addView(view, new LinearLayout.LayoutParams(is4.a.f(context, R.dimen.f36457bh), -1));
        TextView textView2 = new TextView(context);
        textView2.setGravity(17);
        int iF3 = is4.a.f(context, R.dimen.f36490c9);
        textView2.setPadding(0, iF3, 0, iF3);
        textView2.setTextColor(u3.f.a(context, R.color.FG_0));
        textView2.setTextSize(0, is4.a.f(context, R.dimen.f36730iy));
        textView2.setText("Hide");
        textView2.setOnClickListener(new s(this));
        linearLayout.addView(textView2, new LinearLayout.LayoutParams(0, -2, 1.0f));
        addView(linearLayout, -1, -2);
    }

    public final void a() {
        float translationY = getTranslationY();
        boolean z16 = this.f73291f;
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "hide, curTranslationY: " + translationY + ", curIsAnimating: " + z16, null);
        if ((((float) getMeasuredHeight()) == translationY) || z16) {
            return;
        }
        this.f73291f = true;
        animate().translationY(getMeasuredHeight()).setDuration(300L).setInterpolator(new DecelerateInterpolator()).setListener(new t(this));
    }

    public final void b() {
        float translationY = getTranslationY();
        boolean z16 = this.f73291f;
        m2.j("MicroMsg.AppBrand.ConsolePrintPanel", "show, curTranslationY: " + translationY + ", curIsAnimating: " + z16, null);
        if ((0.0f == translationY) || z16) {
            return;
        }
        this.f73291f = true;
        animate().translationY(0.0f).setDuration(300L).setInterpolator(new DecelerateInterpolator()).setListener(new u(this));
    }

    public final f0 getPrinter() {
        return this.f73292g;
    }
}
