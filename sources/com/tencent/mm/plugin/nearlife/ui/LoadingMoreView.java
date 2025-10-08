package com.tencent.mm.plugin.nearlife.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class LoadingMoreView extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f143434d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f143435e;

    public LoadingMoreView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f143434d = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bpu, (ViewGroup) this, true);
        this.f143435e = (ImageView) findViewById(R.id.i17);
        ((LinearLayout) viewInflate.findViewById(R.id.im9)).setVisibility(0);
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 359.0f, 1, 0.5f, 1, 0.5f);
        rotateAnimation.setDuration(1000L);
        rotateAnimation.setRepeatCount(-1);
        rotateAnimation.setInterpolator(new LinearInterpolator());
        this.f143435e.startAnimation(rotateAnimation);
    }
}
