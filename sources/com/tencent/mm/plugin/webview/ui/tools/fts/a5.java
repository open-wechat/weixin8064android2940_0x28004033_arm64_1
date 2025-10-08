package com.tencent.mm.plugin.webview.ui.tools.fts;

import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import com.tencent.mm.ui.search.FTSEditTextView;
import java.lang.reflect.Array;

/* loaded from: classes3.dex */
public abstract class a5 {

    /* renamed from: a, reason: collision with root package name */
    public final int f174318a;

    /* renamed from: b, reason: collision with root package name */
    public final int f174319b;

    /* renamed from: c, reason: collision with root package name */
    public int f174320c;

    /* renamed from: d, reason: collision with root package name */
    public final int f174321d;

    /* renamed from: e, reason: collision with root package name */
    public final View f174322e;

    /* renamed from: f, reason: collision with root package name */
    public final View f174323f;

    /* renamed from: g, reason: collision with root package name */
    public final View f174324g;

    /* renamed from: h, reason: collision with root package name */
    public final View f174325h;

    /* renamed from: i, reason: collision with root package name */
    public final View f174326i;

    /* renamed from: j, reason: collision with root package name */
    public final View f174327j;

    /* renamed from: k, reason: collision with root package name */
    public final View f174328k;

    /* renamed from: l, reason: collision with root package name */
    public final View f174329l;

    /* renamed from: m, reason: collision with root package name */
    public final View f174330m;

    /* renamed from: n, reason: collision with root package name */
    public final View f174331n;

    /* renamed from: o, reason: collision with root package name */
    public final float[][] f174332o;

    /* renamed from: p, reason: collision with root package name */
    public final float[] f174333p;

    /* renamed from: r, reason: collision with root package name */
    public boolean f174335r;

    /* renamed from: s, reason: collision with root package name */
    public y4 f174336s;

    /* renamed from: t, reason: collision with root package name */
    public final int f174337t;

    /* renamed from: q, reason: collision with root package name */
    public z4 f174334q = z4.Init;

    /* renamed from: u, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f174338u = new u4(this);

    /* renamed from: v, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f174339v = new v4(this);

    /* renamed from: w, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f174340w = new w4(this);

    /* renamed from: x, reason: collision with root package name */
    public final ValueAnimator.AnimatorUpdateListener f174341x = new x4(this);

    public a5(Context context, View view, View view2, View view3, View view4, View view5, View view6, View view7, View view8, View view9, View view10) {
        this.f174337t = 0;
        int iB = is4.a.b(context, 20);
        this.f174318a = iB;
        is4.a.b(context, 14);
        this.f174319b = is4.a.b(context, 16);
        this.f174332o = (float[][]) Array.newInstance((Class<?>) Float.TYPE, 3, 2);
        this.f174333p = new float[2];
        this.f174322e = view;
        this.f174323f = view2;
        this.f174324g = view3;
        this.f174325h = view4;
        this.f174326i = view5;
        this.f174327j = view6;
        this.f174328k = view7;
        this.f174329l = view8;
        this.f174330m = view9;
        this.f174331n = view10;
        this.f174321d = iB * 2;
        view.postDelayed(new r4(this, view), 100L);
        view2.postDelayed(new s4(this, view2, view), 150L);
        view7.post(new t4(this, view7));
        this.f174337t = FTSEditTextView.getSearchInputType();
    }
}
