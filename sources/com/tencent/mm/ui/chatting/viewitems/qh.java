package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget;

/* loaded from: classes7.dex */
public class qh extends oh {

    /* renamed from: d, reason: collision with root package name */
    public View f192167d;

    /* renamed from: e, reason: collision with root package name */
    public ImageView f192168e;

    /* renamed from: f, reason: collision with root package name */
    public ImageView f192169f;

    /* renamed from: g, reason: collision with root package name */
    public TextView f192170g;

    /* renamed from: h, reason: collision with root package name */
    public TextView f192171h;

    /* renamed from: i, reason: collision with root package name */
    public TextView f192172i;

    /* renamed from: j, reason: collision with root package name */
    public FinderLiveOnliveWidget f192173j;

    /* renamed from: k, reason: collision with root package name */
    public FinderLiveOnliveWidget f192174k;

    /* renamed from: l, reason: collision with root package name */
    public View f192175l;

    /* renamed from: m, reason: collision with root package name */
    public View f192176m;

    /* renamed from: n, reason: collision with root package name */
    public ImageView f192177n;

    /* renamed from: o, reason: collision with root package name */
    public View f192178o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f192179p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f192180q;

    /* renamed from: r, reason: collision with root package name */
    public View f192181r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f192182s;

    /* renamed from: t, reason: collision with root package name */
    public TextView f192183t;

    /* renamed from: u, reason: collision with root package name */
    public FinderLiveOnliveWidget f192184u;

    /* renamed from: v, reason: collision with root package name */
    public FinderLiveOnliveWidget f192185v;

    @Override // com.tencent.mm.ui.chatting.viewitems.oh
    public void a(View view) {
        ViewStub viewStub;
        if (this.f191989a == null && (viewStub = (ViewStub) view.findViewById(R.id.p36)) != null) {
            viewStub.inflate();
            this.f191989a = view.findViewById(R.id.bmc);
            View viewFindViewById = view.findViewById(R.id.bmu);
            this.f192167d = viewFindViewById;
            this.f192168e = (ImageView) viewFindViewById.findViewById(R.id.boo);
            this.f192169f = (ImageView) this.f192167d.findViewById(R.id.bos);
            this.f192170g = (TextView) this.f192167d.findViewById(R.id.bot);
            this.f192171h = (TextView) this.f192167d.findViewById(R.id.bou);
            this.f192172i = (TextView) this.f192167d.findViewById(R.id.bor);
            this.f192173j = (FinderLiveOnliveWidget) this.f192167d.findViewById(R.id.f4x);
            this.f192174k = (FinderLiveOnliveWidget) this.f192167d.findViewById(R.id.exa);
            this.f192175l = view.findViewById(R.id.bmt);
            this.f192176m = view.findViewById(R.id.bmm);
            this.f192177n = (ImageView) this.f192175l.findViewById(R.id.bml);
            this.f192178o = this.f192175l.findViewById(R.id.bmq);
            this.f192179p = (TextView) this.f192175l.findViewById(R.id.bmr);
            this.f192180q = (TextView) this.f192175l.findViewById(R.id.bms);
            this.f192181r = this.f192175l.findViewById(R.id.bmn);
            this.f192182s = (TextView) this.f192175l.findViewById(R.id.bmo);
            this.f192183t = (TextView) this.f192175l.findViewById(R.id.bmp);
            this.f192184u = (FinderLiveOnliveWidget) this.f192175l.findViewById(R.id.f4x);
            this.f192185v = (FinderLiveOnliveWidget) this.f192175l.findViewById(R.id.exa);
        }
    }
}
