package com.tencent.mm.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class j {

    /* renamed from: a, reason: collision with root package name */
    public final View f195783a;

    /* renamed from: b, reason: collision with root package name */
    public final WeImageView f195784b;

    /* renamed from: c, reason: collision with root package name */
    public final TextView f195785c;

    /* renamed from: d, reason: collision with root package name */
    public final TextView f195786d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f195787e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f195788f;

    /* renamed from: g, reason: collision with root package name */
    public final ViewGroup f195789g;

    /* renamed from: h, reason: collision with root package name */
    public final WeImageView f195790h;

    /* renamed from: i, reason: collision with root package name */
    public final TextView f195791i;

    /* renamed from: j, reason: collision with root package name */
    public final ViewGroup f195792j;

    /* renamed from: k, reason: collision with root package name */
    public final WeImageView f195793k;

    /* renamed from: l, reason: collision with root package name */
    public final ImageView f195794l;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f195795m;

    /* renamed from: n, reason: collision with root package name */
    public final ImageView f195796n;

    /* renamed from: o, reason: collision with root package name */
    public final ImageView f195797o;

    /* renamed from: p, reason: collision with root package name */
    public final ImageView f195798p;

    /* renamed from: q, reason: collision with root package name */
    public final ImageView f195799q;

    /* renamed from: r, reason: collision with root package name */
    public final View f195800r;

    /* renamed from: t, reason: collision with root package name */
    public final int f195802t;

    /* renamed from: s, reason: collision with root package name */
    public int f195801s = 0;

    /* renamed from: u, reason: collision with root package name */
    public boolean f195803u = true;

    public j(View view) {
        this.f195802t = 0;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(-1, -1);
        } else {
            layoutParams.width = -1;
            layoutParams.height = -1;
        }
        view.setLayoutParams(layoutParams);
        TextView textView = (TextView) view.findViewById(R.id.obn);
        this.f195786d = textView;
        TextView textView2 = (TextView) view.findViewById(R.id.osp);
        this.f195787e = textView2;
        TextView textView3 = (TextView) view.findViewById(R.id.obr);
        this.f195788f = textView3;
        this.f195789g = (ViewGroup) view.findViewById(R.id.obp);
        this.f195790h = (WeImageView) view.findViewById(R.id.obo);
        TextView textView4 = (TextView) view.findViewById(R.id.nqs);
        this.f195791i = textView4;
        this.f195792j = (ViewGroup) view.findViewById(R.id.nqu);
        this.f195793k = (WeImageView) view.findViewById(R.id.nqt);
        this.f195795m = (ImageView) view.findViewById(R.id.nxp);
        this.f195794l = (ImageView) view.findViewById(R.id.f42417k10);
        this.f195796n = (ImageView) view.findViewById(R.id.f42631ku4);
        this.f195797o = (ImageView) view.findViewById(R.id.ld9);
        View viewFindViewById = view.findViewById(R.id.actionbar_up_indicator);
        this.f195783a = viewFindViewById;
        this.f195784b = (WeImageView) view.findViewById(R.id.a4p);
        TextView textView5 = (TextView) view.findViewById(R.id.f39228fv);
        this.f195785c = textView5;
        this.f195798p = (ImageView) view.findViewById(R.id.lst);
        this.f195799q = (ImageView) view.findViewById(R.id.ova);
        this.f195802t = is4.a.f(viewFindViewById.getContext(), R.dimen.ajt);
        viewFindViewById.post(new g(this));
        this.f195800r = view;
        f.b(textView, R.dimen.f36376b);
        f.b(textView4, R.dimen.f36665h2);
        f.b(textView3, R.dimen.f36443b3);
        f.b(textView5, R.dimen.f36376b);
        if (textView2 != null) {
            f.b(textView2, R.dimen.f36443b3);
            oj.p0(textView2.getPaint());
        }
    }

    public void a(int i16) {
        if (i16 == 0) {
            i16 = R.raw.arrow_left_regular;
        }
        TextView textView = this.f195785c;
        WeImageView weImageView = this.f195784b;
        if (weImageView != null && i16 != 0) {
            weImageView.s(i16, R.color.FG_0);
            weImageView.setVisibility(0);
            if (textView != null) {
                textView.setVisibility(8);
            }
        }
        textView.setVisibility(8);
        weImageView.setVisibility(0);
    }

    public void b(int i16) {
        if (i16 == 0) {
            i16 = R.string.f46327so;
        }
        TextView textView = this.f195785c;
        if (textView != null) {
            textView.setText(i16);
            textView.setVisibility(0);
            WeImageView weImageView = this.f195784b;
            if (weImageView != null) {
                weImageView.setVisibility(8);
            }
        }
    }

    public void c(View.OnClickListener onClickListener) {
        this.f195783a.setOnClickListener(onClickListener);
    }

    public void d(boolean z16, boolean z17) {
        WeImageView weImageView = this.f195793k;
        WeImageView weImageView2 = this.f195790h;
        if (z16) {
            weImageView2.setVisibility(8);
            weImageView.setVisibility(z17 ? 0 : 8);
            weImageView.setIconColor(this.f195791i.getCurrentTextColor());
        } else {
            weImageView2.setVisibility(z17 ? 0 : 8);
            weImageView.setVisibility(8);
            weImageView2.setIconColor(this.f195786d.getCurrentTextColor());
        }
    }

    public void e(CharSequence charSequence) {
        TextView textView = this.f195791i;
        if (charSequence == null || com.tencent.mm.sdk.platformtools.x8.K0(charSequence.toString())) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        textView.setText(charSequence);
        if (is4.a.D(textView.getContext())) {
            textView.setTextSize(1, 14.0f);
            this.f195786d.setTextSize(1, 18.0f);
        }
    }

    public void f(int i16) {
        TextView textView = this.f195786d;
        textView.setText(i16);
        if (f.a()) {
            f.b(textView, R.dimen.f36376b);
        } else if (is4.a.D(textView.getContext())) {
            textView.setTextSize(0, is4.a.f(textView.getContext(), R.dimen.f36376b) * is4.a.m(textView.getContext()));
        }
    }

    public void g(CharSequence charSequence) {
        TextView textView = this.f195786d;
        textView.setText(charSequence);
        if (f.a()) {
            f.b(textView, R.dimen.f36376b);
        } else if (is4.a.D(textView.getContext())) {
            textView.setTextSize(0, is4.a.f(textView.getContext(), R.dimen.f36376b) * is4.a.m(textView.getContext()));
        }
    }

    public void h(int i16) {
        TextView textView = this.f195787e;
        if (textView != null) {
            if (i16 <= 0) {
                textView.setVisibility(8);
                return;
            }
            this.f195801s = i16;
            if (this.f195803u) {
                textView.setVisibility(0);
                textView.setText(Integer.toString(i16));
            }
        }
    }
}
