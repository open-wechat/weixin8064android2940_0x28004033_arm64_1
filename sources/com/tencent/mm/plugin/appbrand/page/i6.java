package com.tencent.mm.plugin.appbrand.page;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;

/* loaded from: classes8.dex */
public class i6 implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f81648d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p5 f81649e;

    public i6(p5 p5Var, Context context) {
        this.f81649e = p5Var;
        this.f81648d = context;
    }

    @Override // di5.a
    public Object invoke() {
        w6 w6VarY0 = this.f81649e.Y0();
        Context context = this.f81648d;
        View viewC = w6VarY0.c(LayoutInflater.from(context));
        if (viewC == null) {
            return new FrameLayout(context);
        }
        if (viewC instanceof FrameLayout) {
            return viewC;
        }
        FrameLayout frameLayout = new FrameLayout(context);
        frameLayout.addView(viewC, new ViewGroup.LayoutParams(-1, -1));
        return frameLayout;
    }
}
