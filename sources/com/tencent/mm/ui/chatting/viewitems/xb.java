package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class xb extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public ImageView f193029b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f193030c;

    /* renamed from: d, reason: collision with root package name */
    public TextView f193031d;

    /* renamed from: e, reason: collision with root package name */
    public View f193032e;

    /* renamed from: f, reason: collision with root package name */
    public TextView f193033f;

    /* renamed from: g, reason: collision with root package name */
    public ImageView f193034g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f193035h;

    public xb a(View view, boolean z16) {
        super.create(view);
        this.f193029b = (ImageView) view.findViewById(R.id.bjs);
        this.f193030c = (TextView) view.findViewById(R.id.bjp);
        this.f193031d = (TextView) view.findViewById(R.id.bjh);
        this.f193032e = view.findViewById(R.id.bji);
        this.f193033f = (TextView) view.findViewById(R.id.bix);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f193034g = (ImageView) view.findViewById(R.id.bjk);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.f193035h = (ImageView) view.findViewById(R.id.bko);
        return this;
    }
}
