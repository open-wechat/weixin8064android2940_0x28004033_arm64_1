package com.tencent.mm.plugin.exdevice.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes13.dex */
public class ExdeviceRankListHeaderView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public Context f93808d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f93809e;

    /* renamed from: f, reason: collision with root package name */
    public View.OnClickListener f93810f;

    /* renamed from: g, reason: collision with root package name */
    public Animation f93811g;

    /* renamed from: h, reason: collision with root package name */
    public Animation f93812h;

    /* renamed from: i, reason: collision with root package name */
    public Runnable f93813i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f93814m;

    public ExdeviceRankListHeaderView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f93814m = true;
        a(context);
    }

    public final void a(Context context) {
        this.f93808d = context;
        TextView textView = (TextView) LayoutInflater.from(context).inflate(R.layout.a_e, (ViewGroup) this, true).findViewById(R.id.beh);
        this.f93809e = textView;
        textView.setVisibility(4);
        this.f93811g = AnimationUtils.loadAnimation(this.f93808d, R.anim.f34558a);
        this.f93812h = AnimationUtils.loadAnimation(this.f93808d, R.anim.f34559b);
        this.f93813i = new v6(this);
        this.f93811g.setAnimationListener(new w6(this));
        this.f93812h.setAnimationListener(new x6(this));
        this.f93811g.setFillAfter(true);
        this.f93811g.setFillEnabled(true);
        this.f93812h.setFillAfter(true);
        this.f93812h.setFillAfter(true);
        setOnClickListener(new u6(this));
        View viewInflate = LayoutInflater.from(this.f93808d).inflate(R.layout.dqa, (ViewGroup) null);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams.addRule(11);
        layoutParams.addRule(12);
        addView(viewInflate, layoutParams);
    }

    public String getMotto() {
        String string = this.f93809e.getText().toString();
        boolean z16 = x8.f182599a;
        return string == null ? "" : string;
    }

    public void setIsShowTip(boolean z16) {
        this.f93814m = z16;
    }

    public void setMotto(String str) {
        this.f93809e.setText(str);
    }

    public void setOnViewClickListener(View.OnClickListener onClickListener) {
        this.f93810f = onClickListener;
    }

    public ExdeviceRankListHeaderView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }

    public ExdeviceRankListHeaderView(Context context) {
        super(context);
        this.f93814m = true;
        a(context);
    }
}
