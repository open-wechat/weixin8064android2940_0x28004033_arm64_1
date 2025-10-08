package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class lo extends g0 {

    /* renamed from: b */
    public ImageView f191740b;

    /* renamed from: c */
    public TextView f191741c;

    /* renamed from: d */
    public TextView f191742d;

    /* renamed from: e */
    public TextView f191743e;

    /* renamed from: f */
    public int f191744f;

    public final g0 a(View convertView, boolean z16) {
        kotlin.jvm.internal.o.g(convertView, "convertView");
        super.create(convertView);
        this.f191740b = (ImageView) convertView.findViewById(R.id.bk2);
        this.timeTV = (TextView) convertView.findViewById(R.id.br1);
        this.f191741c = (TextView) convertView.findViewById(R.id.br9);
        this.f191742d = (TextView) convertView.findViewById(R.id.brd);
        this.f191743e = (TextView) convertView.findViewById(R.id.bpv);
        this.userTV = (TextView) convertView.findViewById(R.id.brc);
        this.clickArea = convertView.findViewById(R.id.bkg);
        this.checkBox = (CheckBox) convertView.findViewById(R.id.bkf);
        this.maskView = convertView.findViewById(R.id.bpa);
        if (!z16) {
            this.stateIV = (ImageView) convertView.findViewById(R.id.bqx);
            this.uploadingPB = (ProgressBar) convertView.findViewById(R.id.ott);
        }
        this.f191744f = com.tencent.mm.ui.chatting.l5.f(com.tencent.mm.sdk.platformtools.a3.f181960a);
        return this;
    }
}
