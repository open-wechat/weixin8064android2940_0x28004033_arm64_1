package com.tencent.mm.ui;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;

/* loaded from: classes12.dex */
public class t0 {

    /* renamed from: a */
    public final Context f196648a;

    /* renamed from: b */
    public final boolean f196649b;

    /* renamed from: c */
    public final s0 f196650c;

    /* renamed from: d */
    public final View f196651d;

    /* renamed from: e */
    public int f196652e;

    /* renamed from: f */
    public final ViewGroup.LayoutParams f196653f;

    /* renamed from: g */
    public int f196654g;

    /* renamed from: h */
    public int f196655h;

    /* renamed from: i */
    public final ViewTreeObserver.OnGlobalLayoutListener f196656i;

    public t0(Activity activity, boolean z16) {
        this.f196649b = false;
        r0 r0Var = new r0(this);
        this.f196656i = r0Var;
        this.f196648a = activity;
        this.f196649b = z16;
        FrameLayout frameLayout = (FrameLayout) activity.findViewById(R.id.content);
        if (frameLayout == null) {
            return;
        }
        View childAt = frameLayout.getChildAt(0);
        this.f196651d = childAt;
        childAt.getViewTreeObserver().addOnGlobalLayoutListener(r0Var);
        this.f196653f = childAt.getLayoutParams();
    }

    public static void a(Activity activity, boolean z16) {
        new t0(activity, z16);
    }

    public t0(Activity activity, boolean z16, View view, s0 s0Var) {
        this.f196649b = false;
        r0 r0Var = new r0(this);
        this.f196656i = r0Var;
        this.f196648a = activity;
        this.f196649b = z16;
        this.f196651d = view;
        this.f196650c = s0Var;
        view.getViewTreeObserver().addOnGlobalLayoutListener(r0Var);
        this.f196653f = view.getLayoutParams();
    }
}
