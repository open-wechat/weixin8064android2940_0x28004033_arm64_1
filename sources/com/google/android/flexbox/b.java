package com.google.android.flexbox;

import android.view.View;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes12.dex */
public class b {

    /* renamed from: e, reason: collision with root package name */
    public int f25863e;

    /* renamed from: f, reason: collision with root package name */
    public int f25864f;

    /* renamed from: g, reason: collision with root package name */
    public int f25865g;

    /* renamed from: h, reason: collision with root package name */
    public int f25866h;

    /* renamed from: i, reason: collision with root package name */
    public int f25867i;

    /* renamed from: j, reason: collision with root package name */
    public float f25868j;

    /* renamed from: k, reason: collision with root package name */
    public float f25869k;

    /* renamed from: l, reason: collision with root package name */
    public int f25870l;

    /* renamed from: m, reason: collision with root package name */
    public int f25871m;

    /* renamed from: o, reason: collision with root package name */
    public int f25873o;

    /* renamed from: p, reason: collision with root package name */
    public int f25874p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f25875q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f25876r;

    /* renamed from: a, reason: collision with root package name */
    public int f25859a = Integer.MAX_VALUE;

    /* renamed from: b, reason: collision with root package name */
    public int f25860b = Integer.MAX_VALUE;

    /* renamed from: c, reason: collision with root package name */
    public int f25861c = Integer.MIN_VALUE;

    /* renamed from: d, reason: collision with root package name */
    public int f25862d = Integer.MIN_VALUE;

    /* renamed from: n, reason: collision with root package name */
    public final List f25872n = new ArrayList();

    public void a(View view, int i16, int i17, int i18, int i19) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        this.f25859a = Math.min(this.f25859a, (view.getLeft() - flexItem.getMarginLeft()) - i16);
        this.f25860b = Math.min(this.f25860b, (view.getTop() - flexItem.getMarginTop()) - i17);
        this.f25861c = Math.max(this.f25861c, view.getRight() + flexItem.getMarginRight() + i18);
        this.f25862d = Math.max(this.f25862d, view.getBottom() + flexItem.getMarginBottom() + i19);
    }
}
