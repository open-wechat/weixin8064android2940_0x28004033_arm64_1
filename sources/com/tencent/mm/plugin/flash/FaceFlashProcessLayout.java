package com.tencent.mm.plugin.flash;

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
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes13.dex */
public class FaceFlashProcessLayout extends RelativeLayout {

    /* renamed from: q */
    public static final /* synthetic */ int f128844q = 0;

    /* renamed from: d */
    public final FaceFlashUI f128845d;

    /* renamed from: e */
    public TextView f128846e;

    /* renamed from: f */
    public TextView f128847f;

    /* renamed from: g */
    public WeImageView f128848g;

    /* renamed from: h */
    public ImageView f128849h;

    /* renamed from: i */
    public Button f128850i;

    /* renamed from: m */
    public TextView f128851m;

    /* renamed from: n */
    public final Animation f128852n;

    /* renamed from: o */
    public final Animation f128853o;

    /* renamed from: p */
    public final Animation f128854p;

    public FaceFlashProcessLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a() {
        m2.j("MicroMsg.FaceFlashManager", "showSuccessAnimation", null);
        findViewById(R.id.lqx).setPadding(0, nk.a(getContext()), 0, 0);
        this.f128846e.setText(is4.a.r(getContext(), R.string.c82));
        this.f128849h.setImageResource(R.drawable.t8);
        this.f128848g.setImageDrawable(is4.a.i(getContext(), R.raw.icons_filled_done3));
        this.f128848g.startAnimation(this.f128853o);
        this.f128849h.startAnimation(this.f128852n);
        this.f128850i.setVisibility(4);
        this.f128847f.setVisibility(4);
        this.f128851m.setVisibility(4);
    }

    public FaceFlashProcessLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16, 0);
        this.f128845d = (FaceFlashUI) getContext();
        this.f128852n = AnimationUtils.loadAnimation(getContext(), R.anim.az);
        this.f128853o = AnimationUtils.loadAnimation(getContext(), R.anim.b1);
        this.f128854p = AnimationUtils.loadAnimation(getContext(), R.anim.b0);
        LayoutInflater.from(getContext()).inflate(R.layout.aa_, (ViewGroup) this, true);
        this.f128846e = (TextView) findViewById(R.id.dnt);
        this.f128847f = (TextView) findViewById(R.id.dnq);
        this.f128848g = (WeImageView) findViewById(R.id.dnr);
        this.f128850i = (Button) findViewById(R.id.dnm);
        this.f128851m = (TextView) findViewById(R.id.dnl);
        this.f128849h = (ImageView) findViewById(R.id.dnp);
    }
}
