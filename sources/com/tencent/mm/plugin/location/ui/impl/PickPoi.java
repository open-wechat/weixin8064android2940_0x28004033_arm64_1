package com.tencent.mm.plugin.location.ui.impl;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class PickPoi extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f136032d;

    /* renamed from: e, reason: collision with root package name */
    public Animation f136033e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f136034f;

    /* renamed from: g, reason: collision with root package name */
    public o20.f f136035g;

    /* renamed from: h, reason: collision with root package name */
    public d0 f136036h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f136037i;

    /* renamed from: m, reason: collision with root package name */
    public c0 f136038m;

    /* renamed from: n, reason: collision with root package name */
    public final o20.e f136039n;

    /* renamed from: o, reason: collision with root package name */
    public u1 f136040o;

    public PickPoi(Context context) {
        super(context);
        this.f136036h = new d0();
        this.f136037i = true;
        this.f136038m = null;
        this.f136039n = new a0(this);
        a(context);
    }

    public final void a(Context context) {
        this.f136032d = context;
        this.f136035g = ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).aa();
        this.f136033e = AnimationUtils.loadAnimation(context, R.anim.f34757ey);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bsp, (ViewGroup) this, true);
        this.f136034f = (ImageView) viewInflate.findViewById(R.id.in6);
        if (js4.d.b()) {
            this.f136034f.setImageResource(R.drawable.c8k);
        }
        post(new z(this, viewInflate, context));
    }

    public void b(double d16, double d17, boolean z16, int i16, String str, String str2) {
        d0 d0Var = new d0();
        this.f136036h = d0Var;
        d0Var.f136116m = 3;
        d0Var.f136104a = this.f136032d.getResources().getString(R.string.ggf);
        d0 d0Var2 = this.f136036h;
        d0Var2.f136107d = d16;
        d0Var2.f136106c = d17;
        d0Var2.f136105b = "";
        d0Var2.f136118o = str;
        d0Var2.f136119p = str2;
        o20.f fVar = this.f136035g;
        o20.e eVar = this.f136039n;
        ((ru0.g) fVar).c(eVar);
        o20.h hVar = new o20.h(d16, d17);
        hVar.f316078d = i16;
        hVar.f316079e = str2;
        hVar.f316077c = 2;
        hVar.f316081g = z16;
        ((ru0.g) this.f136035g).b(hVar, eVar);
        this.f136037i = true;
    }

    public d0 getPoi() {
        return this.f136036h;
    }

    public void setAdapter(c0 c0Var) {
        this.f136038m = c0Var;
    }

    public void setLocationArrow(int i16) {
        this.f136034f.setImageResource(i16);
    }

    public void setOnCurPoiGet(u1 u1Var) {
        this.f136040o = u1Var;
    }

    public PickPoi(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f136036h = new d0();
        this.f136037i = true;
        this.f136038m = null;
        this.f136039n = new a0(this);
        a(context);
    }

    public PickPoi(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f136036h = new d0();
        this.f136037i = true;
        this.f136038m = null;
        this.f136039n = new a0(this);
        a(context);
    }
}
