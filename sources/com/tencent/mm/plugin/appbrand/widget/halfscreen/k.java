package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class k {

    /* renamed from: e */
    public static final j f85935e = new j(null);

    /* renamed from: f */
    public static final oh5.g f85936f = oh5.h.a(i.f85920d);

    /* renamed from: g */
    public static final oh5.g f85937g = oh5.h.a(h.f85916d);

    /* renamed from: h */
    public static final oh5.g f85938h = oh5.h.a(g.f85914d);

    /* renamed from: a */
    public final View f85939a;

    /* renamed from: b */
    public final View f85940b;

    /* renamed from: c */
    public final View f85941c;

    /* renamed from: d */
    public final int f85942d;

    public k(View panelIndicator) {
        kotlin.jvm.internal.o.g(panelIndicator, "panelIndicator");
        this.f85939a = panelIndicator;
        View viewFindViewById = panelIndicator.findViewById(R.id.gxz);
        this.f85941c = viewFindViewById;
        View viewFindViewById2 = panelIndicator.findViewById(R.id.gy1);
        this.f85940b = viewFindViewById2;
        this.f85942d = panelIndicator.getLayoutParams().height;
        m2.j("AppBrandHalfScreenPanelHeadIndicatorHolder", "init headerLine:" + viewFindViewById2 + ",headerArrow:" + viewFindViewById, null);
    }
}
