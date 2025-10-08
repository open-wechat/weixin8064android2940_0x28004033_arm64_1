package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.chatting.component.ListScrollPAGView;

/* loaded from: classes10.dex */
public class f4 extends g0 {
    public String A;
    public String B;
    public int C;
    public s65.v1 D;
    public String G;
    public ViewGroup H;
    public ViewGroup I;

    /* renamed from: J */
    public ListScrollPAGView f190980J;
    public s65.v1 K;

    /* renamed from: b */
    public ImageView f190981b;

    /* renamed from: c */
    public TextView f190982c;

    /* renamed from: d */
    public TextView f190983d;

    /* renamed from: e */
    public TextView f190984e;

    /* renamed from: f */
    public TextView f190985f;

    /* renamed from: g */
    public ImageView f190986g;

    /* renamed from: h */
    public TextView f190987h;

    /* renamed from: i */
    public ImageView f190988i;

    /* renamed from: j */
    public ImageView f190989j;

    /* renamed from: k */
    public ImageView f190990k;

    /* renamed from: l */
    public View f190991l;

    /* renamed from: m */
    public View f190992m;

    /* renamed from: n */
    public View f190993n;

    /* renamed from: o */
    public View f190994o;

    /* renamed from: s */
    public int f190998s;

    /* renamed from: t */
    public long f190999t;

    /* renamed from: u */
    public boolean f191000u;

    /* renamed from: v */
    public int f191001v;

    /* renamed from: w */
    public int f191002w;

    /* renamed from: x */
    public ListScrollPAGView f191003x;

    /* renamed from: y */
    public View f191004y;

    /* renamed from: z */
    public ImageView f191005z;

    /* renamed from: p */
    public int f190995p = 0;

    /* renamed from: q */
    public int f190996q = 0;

    /* renamed from: r */
    public int f190997r = 0;
    public boolean E = true;
    public boolean F = true;
    public boolean L = true;

    public f4 a(View view, boolean z16) {
        super.create(view);
        this.f190991l = this.convertView.findViewById(R.id.bk4);
        this.timeTV = (TextView) this.convertView.findViewById(R.id.br1);
        this.checkBox = (CheckBox) this.convertView.findViewById(R.id.bkf);
        this.maskView = this.convertView.findViewById(R.id.bpa);
        this.userTV = (TextView) this.convertView.findViewById(R.id.brc);
        this.f190992m = this.convertView.findViewById(R.id.gbh);
        this.f190993n = (ImageView) this.convertView.findViewById(R.id.d0v);
        this.f190981b = (ImageView) this.convertView.findViewById(R.id.a3o);
        this.f190982c = (TextView) this.convertView.findViewById(R.id.a3u);
        this.f190983d = (TextView) this.convertView.findViewById(R.id.a3m);
        this.f190984e = (TextView) this.convertView.findViewById(R.id.a3y);
        this.clickArea = this.convertView.findViewById(R.id.bkg);
        this.f190994o = this.convertView.findViewById(R.id.bkj);
        this.f190986g = (ImageView) this.convertView.findViewById(R.id.bn_);
        this.f191005z = (ImageView) this.convertView.findViewById(R.id.bnb);
        this.f191004y = this.convertView.findViewById(R.id.bnd);
        this.f191003x = (ListScrollPAGView) this.convertView.findViewById(R.id.bnc);
        this.H = (ViewGroup) this.convertView.findViewById(R.id.jla);
        this.I = (ViewGroup) this.convertView.findViewById(R.id.i3r);
        this.f190980J = (ListScrollPAGView) this.convertView.findViewById(R.id.hxt);
        this.f190987h = (TextView) this.convertView.findViewById(R.id.a3x);
        this.f190985f = (TextView) this.convertView.findViewById(R.id.a3v);
        this.f190988i = (ImageView) this.convertView.findViewById(R.id.bna);
        this.f190989j = (ImageView) this.convertView.findViewById(R.id.a3w);
        this.f190990k = (ImageView) this.convertView.findViewById(R.id.bs4);
        this.f190993n = this.convertView.findViewById(R.id.a3n);
        this.f190995p = com.tencent.mm.ui.chatting.l5.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.f190996q = (int) (is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.a7) * is4.a.m(com.tencent.mm.sdk.platformtools.a3.f181960a));
        this.f190997r = (int) (is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.am1) * is4.a.m(com.tencent.mm.sdk.platformtools.a3.f181960a));
        this.f190998s = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 20);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f190994o;
    }
}
