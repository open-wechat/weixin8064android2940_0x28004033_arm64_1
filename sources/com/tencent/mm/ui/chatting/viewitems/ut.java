package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class ut extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f192838b;

    public g0 a(View view, boolean z16) {
        super.create(view);
        this.timeTV = (TextView) view.findViewById(R.id.f40375br1);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f192838b = (TextView) view.findViewById(R.id.bkl);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return null;
    }
}
