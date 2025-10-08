package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class tt extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f192747b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f192748c;

    public tt a(View view, boolean z16) {
        super.create(view);
        this.f192747b = (TextView) view.findViewById(R.id.f40323bj2);
        this.f192748c = (ImageView) view.findViewById(R.id.bjs);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return null;
    }
}
