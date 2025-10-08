package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class z5 extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f193165b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f193166c;

    /* renamed from: d, reason: collision with root package name */
    public ImageView f193167d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f193168e;

    /* renamed from: f, reason: collision with root package name */
    public int f193169f;

    /* renamed from: g, reason: collision with root package name */
    public int f193170g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f193171h;

    /* renamed from: i, reason: collision with root package name */
    public ImageView f193172i;

    /* renamed from: j, reason: collision with root package name */
    public ImageView f193173j;

    /* renamed from: k, reason: collision with root package name */
    public TextView f193174k;

    /* renamed from: l, reason: collision with root package name */
    public ImageView f193175l;

    public final z5 a(View view, boolean z16) {
        kotlin.jvm.internal.o.g(view, "view");
        super.create(view);
        this.clickArea = this.convertView.findViewById(R.id.bkg);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f193165b = (TextView) view.findViewById(R.id.sdx);
        this.f193166c = (TextView) view.findViewById(R.id.sds);
        this.f193167d = (ImageView) view.findViewById(R.id.sdu);
        this.f193168e = (TextView) view.findViewById(R.id.f39993se0);
        this.f193171h = (ImageView) view.findViewById(R.id.f40352sk0);
        this.f193172i = (ImageView) view.findViewById(R.id.f40353sk1);
        this.f193173j = (ImageView) view.findViewById(R.id.sjz);
        this.f193174k = (TextView) view.findViewById(R.id.sdz);
        this.f193175l = (ImageView) view.findViewById(R.id.f40354sk2);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f193170g = is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36410a7);
        this.f193169f = (int) (is4.a.f(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36410a7) * 1.45f);
        return this;
    }
}
