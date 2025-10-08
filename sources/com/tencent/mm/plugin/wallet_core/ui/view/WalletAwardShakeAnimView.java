package com.tencent.mm.plugin.wallet_core.ui.view;

import android.animation.ValueAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.LinearInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import wp4.d;
import xf4.t;
import xf4.w;
import xf4.x;

/* loaded from: classes10.dex */
public class WalletAwardShakeAnimView extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f170668d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f170669e;

    /* renamed from: f, reason: collision with root package name */
    public d f170670f;

    /* renamed from: g, reason: collision with root package name */
    public long f170671g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f170672h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f170673i;

    /* renamed from: m, reason: collision with root package name */
    public String f170674m;

    /* renamed from: n, reason: collision with root package name */
    public int f170675n;

    /* renamed from: o, reason: collision with root package name */
    public String f170676o;

    /* renamed from: p, reason: collision with root package name */
    public int f170677p;

    /* renamed from: q, reason: collision with root package name */
    public ValueAnimator f170678q;

    /* renamed from: r, reason: collision with root package name */
    public x f170679r;

    /* renamed from: s, reason: collision with root package name */
    public final Runnable f170680s;

    public WalletAwardShakeAnimView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f170672h = false;
        this.f170673i = false;
        this.f170675n = 0;
        this.f170677p = 0;
        this.f170680s = new t(this);
        c();
    }

    public void a() {
        d dVar = this.f170670f;
        if (dVar != null) {
            dVar.c();
            this.f170670f = null;
        }
        this.f170673i = false;
        this.f170672h = false;
        ValueAnimator valueAnimator = this.f170678q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.f170668d.setRotation(0.0f);
        if (x8.K0(this.f170674m)) {
            this.f170669e.setText(getResources().getText(R.string.kzw));
        } else {
            this.f170669e.setText(this.f170674m);
        }
        int i16 = this.f170675n;
        if (i16 != 0) {
            this.f170669e.setTextColor(i16);
        } else {
            this.f170669e.setTextColor(getResources().getColor(R.color.f36314a31));
        }
        x3.l(this.f170680s);
    }

    public final void b() {
        ValueAnimator valueAnimator = this.f170678q;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(-30.0f, 30.0f);
        this.f170678q = valueAnimatorOfFloat;
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        this.f170678q.setRepeatMode(2);
        this.f170678q.setRepeatCount(-1);
        this.f170678q.setDuration(300L);
        this.f170678q.addUpdateListener(new w(this));
        this.f170678q.start();
    }

    public final void c() {
        ad.b(getContext()).inflate(R.layout.f45594d55, this);
        findViewById(R.id.aai).setBackground(getResources().getDrawable(R.raw.wallet_new_shakea_anim_view_bg));
        this.f170668d = findViewById(R.id.mqq);
        this.f170669e = (TextView) findViewById(R.id.mqp);
    }

    public void setAfterHintWording(String str) {
        this.f170676o = str;
    }

    public void setAfterHintWordingColor(int i16) {
        this.f170677p = i16;
    }

    public void setShakeHintWording(String str) {
        this.f170674m = str;
        this.f170669e.setText(str);
    }

    public void setShakeHintWordingColor(int i16) {
        this.f170675n = i16;
        this.f170669e.setTextColor(i16);
    }

    public void setShakeOrClickCallback(x xVar) {
        this.f170679r = xVar;
    }

    public WalletAwardShakeAnimView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f170672h = false;
        this.f170673i = false;
        this.f170675n = 0;
        this.f170677p = 0;
        this.f170680s = new t(this);
        c();
    }
}
