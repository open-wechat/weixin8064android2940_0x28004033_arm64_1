package com.tencent.mm.plugin.flash.action;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes13.dex */
public class FaceFlashActionProcessLayout extends RelativeLayout {

    /* renamed from: t */
    public static final /* synthetic */ int f128891t = 0;

    /* renamed from: d */
    public final FaceFlashActionUI f128892d;

    /* renamed from: e */
    public TextView f128893e;

    /* renamed from: f */
    public WeImageView f128894f;

    /* renamed from: g */
    public ImageView f128895g;

    /* renamed from: h */
    public Button f128896h;

    /* renamed from: i */
    public Button f128897i;

    /* renamed from: m */
    public TextView f128898m;

    /* renamed from: n */
    public RelativeLayout f128899n;

    /* renamed from: o */
    public float f128900o;

    /* renamed from: p */
    public boolean f128901p;

    /* renamed from: q */
    public final Animation f128902q;

    /* renamed from: r */
    public final Animation f128903r;

    /* renamed from: s */
    public final Animation f128904s;

    public FaceFlashActionProcessLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(int i16) {
        m2.j("MicroMsg.FaceFlashActionProcessLayout", "showSuccessAnimation", null);
        if (this.f128901p) {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f128899n.getLayoutParams();
            layoutParams.removeRule(3);
            int iP = i16 - oj.p(getContext());
            float f16 = this.f128900o;
            double d16 = iP * 0.5d;
            if (((int) f16) > d16) {
                layoutParams.topMargin = ((int) d16) - is4.a.b(a3.f181960a, 100);
            } else {
                layoutParams.topMargin = ((int) f16) - is4.a.b(a3.f181960a, 100);
            }
            this.f128899n.setLayoutParams(layoutParams);
        } else {
            RelativeLayout.LayoutParams layoutParams2 = (RelativeLayout.LayoutParams) this.f128899n.getLayoutParams();
            layoutParams2.addRule(3, R.id.dnt);
            layoutParams2.topMargin = is4.a.b(a3.f181960a, 48);
            this.f128899n.setLayoutParams(layoutParams2);
        }
        this.f128893e.setText(is4.a.r(getContext(), R.string.c82));
        this.f128895g.setImageResource(R.drawable.t8);
        this.f128894f.setImageDrawable(is4.a.i(getContext(), R.raw.icons_filled_done3));
        this.f128894f.startAnimation(this.f128903r);
        this.f128895g.startAnimation(this.f128902q);
        this.f128896h.setVisibility(4);
        this.f128897i.setVisibility(4);
        this.f128898m.setVisibility(4);
    }

    public void setCircleY(float f16) {
        this.f128900o = f16;
    }

    public FaceFlashActionProcessLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f128892d = (FaceFlashActionUI) getContext();
        this.f128902q = AnimationUtils.loadAnimation(getContext(), R.anim.az);
        this.f128903r = AnimationUtils.loadAnimation(getContext(), R.anim.b1);
        this.f128904s = AnimationUtils.loadAnimation(getContext(), R.anim.b0);
        LayoutInflater.from(getContext()).inflate(R.layout.aa5, (ViewGroup) this, true);
        TextView textView = (TextView) findViewById(R.id.dnt);
        this.f128893e = textView;
        oj.o0(textView.getPaint(), 0.8f);
        this.f128894f = (WeImageView) findViewById(R.id.dnr);
        this.f128896h = (Button) findViewById(R.id.dnm);
        this.f128898m = (TextView) findViewById(R.id.dnl);
        this.f128895g = (ImageView) findViewById(R.id.dnp);
        this.f128897i = (Button) findViewById(R.id.dnk);
        this.f128899n = (RelativeLayout) findViewById(R.id.dns);
    }
}
