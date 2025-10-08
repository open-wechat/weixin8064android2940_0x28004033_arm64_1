package com.google.android.material.textfield;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.TextView;

/* loaded from: classes12.dex */
public class b extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ int f26230d;

    /* renamed from: e */
    public final /* synthetic */ TextView f26231e;

    /* renamed from: f */
    public final /* synthetic */ int f26232f;

    /* renamed from: g */
    public final /* synthetic */ TextView f26233g;

    /* renamed from: h */
    public final /* synthetic */ c f26234h;

    public b(c cVar, int i16, TextView textView, int i17, TextView textView2) {
        this.f26234h = cVar;
        this.f26230d = i16;
        this.f26231e = textView;
        this.f26232f = i17;
        this.f26233g = textView2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        TextView textView;
        c cVar = this.f26234h;
        cVar.f26243i = this.f26230d;
        cVar.f26241g = null;
        TextView textView2 = this.f26231e;
        if (textView2 != null) {
            textView2.setVisibility(4);
            if (this.f26232f != 1 || (textView = cVar.f26247m) == null) {
                return;
            }
            textView.setText((CharSequence) null);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        TextView textView = this.f26233g;
        if (textView != null) {
            textView.setVisibility(0);
        }
    }
}
