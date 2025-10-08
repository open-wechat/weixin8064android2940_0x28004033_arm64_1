package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class kh extends g0 {

    /* renamed from: t, reason: collision with root package name */
    public static final wu0.g f191650t;

    /* renamed from: b, reason: collision with root package name */
    public ImageView f191651b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f191652c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f191653d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f191654e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f191655f;

    /* renamed from: g, reason: collision with root package name */
    public LinearLayout f191656g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f191657h;

    /* renamed from: i, reason: collision with root package name */
    public LinearLayout f191658i;

    /* renamed from: j, reason: collision with root package name */
    public TextView f191659j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f191660k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f191661l;

    /* renamed from: m, reason: collision with root package name */
    public TextView f191662m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f191663n;

    /* renamed from: o, reason: collision with root package name */
    public LinearLayout f191664o;

    /* renamed from: p, reason: collision with root package name */
    public ImageView f191665p;

    /* renamed from: q, reason: collision with root package name */
    public ImageView f191666q;

    /* renamed from: r, reason: collision with root package name */
    public TextView f191667r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f191668s;

    static {
        is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 240);
        is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 192);
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.raw.app_brand_app_default_icon_for_tail;
        int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 20);
        int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 20);
        fVar.f417289j = iB;
        fVar.f417290k = iB2;
        fVar.f417299t = true;
        fVar.f417280a = true;
        f191650t = fVar.a();
    }

    public kh a(View view, boolean z16) {
        super.create(view);
        this.f191651b = (ImageView) view.findViewById(R.id.bjq);
        this.f191652c = (ImageView) this.convertView.findViewById(R.id.bkq);
        this.f191653d = (ImageView) this.convertView.findViewById(R.id.f40374br0);
        this.f191654e = (TextView) view.findViewById(R.id.bix);
        this.f191655f = (ImageView) view.findViewById(R.id.bjk);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f191656g = (LinearLayout) view.findViewById(R.id.a1l);
        this.f191657h = (ViewGroup) view.findViewById(R.id.inu);
        this.f191658i = (LinearLayout) view.findViewById(R.id.bjy);
        this.clickArea = view.findViewById(R.id.bkg);
        if (!z16) {
            this.uploadingPB = (ProgressBar) this.convertView.findViewById(R.id.ott);
        }
        this.f191664o = (LinearLayout) view.findViewById(R.id.bif);
        this.f191665p = (ImageView) view.findViewById(R.id.big);
        this.f191666q = (ImageView) view.findViewById(R.id.dhg);
        this.f191667r = (TextView) view.findViewById(R.id.biq);
        this.f191659j = (TextView) view.findViewById(R.id.bih);
        this.f191660k = (TextView) view.findViewById(R.id.biw);
        this.f191661l = (ImageView) view.findViewById(R.id.bis);
        this.f191662m = (TextView) view.findViewById(R.id.biu);
        this.f191663n = (TextView) view.findViewById(R.id.bit);
        this.f191668s = (TextView) view.findViewById(R.id.biv);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return this.f191658i;
    }
}
