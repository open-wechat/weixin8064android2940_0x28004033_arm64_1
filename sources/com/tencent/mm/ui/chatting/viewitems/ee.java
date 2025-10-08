package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.chatting.view.ServiceNotifyHeaderView;

/* loaded from: classes7.dex */
public final class ee extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f190924b;

    /* renamed from: c, reason: collision with root package name */
    public RelativeLayout f190925c;

    /* renamed from: d, reason: collision with root package name */
    public ServiceNotifyHeaderView f190926d;

    public ee(fe feVar) {
    }

    public ee a(View view) {
        super.create(view);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.clickArea = view.findViewById(R.id.bkg);
        this.f190924b = (TextView) view.findViewById(R.id.khj);
        this.f190925c = (RelativeLayout) view.findViewById(R.id.khi);
        this.f190926d = (ServiceNotifyHeaderView) view.findViewById(R.id.f43713u52);
        return this;
    }
}
