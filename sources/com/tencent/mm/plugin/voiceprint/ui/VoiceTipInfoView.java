package com.tencent.mm.plugin.voiceprint.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class VoiceTipInfoView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public TextView f166167d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f166168e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f166169f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f166170g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f166171h;

    public VoiceTipInfoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f166168e = false;
        this.f166171h = false;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.db6, (ViewGroup) this, true);
        this.f166167d = (TextView) viewInflate.findViewById(R.id.p6i);
        this.f166169f = (TextView) viewInflate.findViewById(R.id.p6k);
        this.f166170g = (TextView) viewInflate.findViewById(R.id.p6j);
        b();
    }

    public void a() throws Resources.NotFoundException {
        if (this.f166170g.getVisibility() != 0 || this.f166171h) {
            this.f166170g.clearAnimation();
            this.f166170g.setVisibility(4);
        } else {
            this.f166170g.clearAnimation();
            this.f166171h = true;
            g1.a(this.f166170g, getContext(), new y0(this));
        }
    }

    public void b() {
        this.f166169f.setTextSize(0, getContext().getResources().getDimension(R.dimen.f37441ae1));
        this.f166169f.getTextSize();
        this.f166169f.clearAnimation();
    }

    public void c() {
        this.f166170g.animate().alpha(1.0f).setDuration(200L).withStartAction(new x0(this)).start();
    }

    public void d() throws Resources.NotFoundException {
        this.f166167d.getVisibility();
        if ((this.f166167d.getVisibility() != 4 && this.f166167d.getVisibility() != 8) || this.f166168e) {
            this.f166167d.clearAnimation();
            this.f166167d.setVisibility(0);
            this.f166167d.invalidate();
            return;
        }
        this.f166167d.clearAnimation();
        this.f166168e = true;
        TextView textView = this.f166167d;
        Context context = getContext();
        v0 v0Var = new v0(this);
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34630bc);
        animationLoadAnimation.setDuration(300L);
        animationLoadAnimation.setFillAfter(true);
        animationLoadAnimation.setRepeatCount(0);
        animationLoadAnimation.setAnimationListener(new d1(v0Var));
        textView.startAnimation(animationLoadAnimation);
    }

    public void setErr(String str) {
        this.f166170g.setText(str);
    }

    public void setTipText(String str) {
        this.f166169f.setText(str);
        this.f166169f.setVisibility(0);
    }

    public void setTitleText(String str) {
        this.f166167d.setText(str);
        this.f166167d.setVisibility(0);
    }

    public void setErr(int i16) {
        this.f166170g.setText(i16);
    }

    public void setTipText(int i16) {
        this.f166169f.setText(i16);
        this.f166169f.setVisibility(0);
    }

    public void setTitleText(int i16) {
        this.f166167d.setText(i16);
        this.f166167d.setVisibility(0);
    }
}
