package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes7.dex */
public class c5 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public RelativeLayout f190688b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f190689c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f190690d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f190691e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f190692f;

    /* renamed from: g, reason: collision with root package name */
    public RelativeLayout f190693g;

    /* renamed from: h, reason: collision with root package name */
    public LinearLayout f190694h;

    /* renamed from: i, reason: collision with root package name */
    public WeImageView f190695i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f190696j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f190697k;

    /* renamed from: l, reason: collision with root package name */
    public FrameLayout f190698l;

    /* renamed from: m, reason: collision with root package name */
    public int f190699m = 0;

    /* renamed from: n, reason: collision with root package name */
    public int f190700n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f190701o = 0;

    /* renamed from: p, reason: collision with root package name */
    public int f190702p = 0;

    public void a(int i16, a0 a0Var) {
        if (this.f190699m == i16) {
            return;
        }
        this.f190699m = i16;
        if (i16 == 1) {
            this.f190693g.setVisibility(0);
            this.f190689c.setVisibility(8);
            this.f190692f.setVisibility(8);
            this.f190691e.setClickable(true);
            ImageView imageView = this.f190691e;
            this.clickArea = imageView;
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.height = this.f190701o;
            this.f190691e.setLayoutParams(layoutParams);
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.f190698l.getLayoutParams();
            layoutParams2.topMargin = this.f190702p;
            this.f190698l.setLayoutParams(layoutParams2);
            return;
        }
        if (i16 == 2) {
            this.f190693g.setVisibility(8);
            this.f190692f.setVisibility(0);
            this.f190691e.setClickable(false);
            this.clickArea = this.f190692f;
            ViewGroup.LayoutParams layoutParams3 = this.f190691e.getLayoutParams();
            layoutParams3.height = this.f190700n;
            this.f190691e.setLayoutParams(layoutParams3);
            LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) this.f190698l.getLayoutParams();
            layoutParams4.topMargin = 0;
            this.f190698l.setLayoutParams(layoutParams4);
        }
    }

    public c5 b(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) this.convertView.findViewById(R.id.f40375br1);
        this.checkBox = (CheckBox) this.convertView.findViewById(R.id.bkf);
        this.maskView = this.convertView.findViewById(R.id.bpa);
        this.userTV = (TextView) this.convertView.findViewById(R.id.brc);
        this.f190692f = (ImageView) this.convertView.findViewById(R.id.a3t);
        this.f190688b = (RelativeLayout) this.convertView.findViewById(R.id.a3s);
        this.f190689c = (TextView) this.convertView.findViewById(R.id.a3p);
        this.f190690d = (ImageView) this.convertView.findViewById(R.id.a3q);
        this.f190691e = (ImageView) this.convertView.findViewById(R.id.a3r);
        this.f190693g = (RelativeLayout) this.convertView.findViewById(R.id.f39985r22);
        this.f190694h = (LinearLayout) this.convertView.findViewById(R.id.r26);
        this.f190695i = (WeImageView) this.convertView.findViewById(R.id.r27);
        this.f190696j = (TextView) this.convertView.findViewById(R.id.f39988r25);
        this.f190697k = (TextView) this.convertView.findViewById(R.id.f39986r23);
        this.f190698l = (FrameLayout) this.convertView.findViewById(R.id.f39984r21);
        this.f190701o = view.getContext().getResources().getDimensionPixelSize(R.dimen.f37056ak1);
        this.f190700n = view.getContext().getResources().getDimensionPixelSize(R.dimen.f37057ak2);
        this.f190702p = view.getContext().getResources().getDimensionPixelSize(R.dimen.f37055ak0);
        return this;
    }

    public void c(int i16) {
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f190697k.getLayoutParams();
        layoutParams.bottomMargin = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, i16);
        this.f190697k.setLayoutParams(layoutParams);
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f190688b;
    }
}
