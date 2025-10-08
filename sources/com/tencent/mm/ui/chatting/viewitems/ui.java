package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class ui extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public TextView f192802b;

    /* renamed from: c, reason: collision with root package name */
    public ImageView f192803c;

    /* renamed from: d, reason: collision with root package name */
    public View f192804d;

    public ui a(View view) {
        super.create(view);
        this.f192802b = (TextView) view.findViewById(R.id.rdy);
        this.f192803c = (ImageView) view.findViewById(R.id.rdx);
        this.historyMsgTip = view.findViewById(R.id.bm7);
        this.f192804d = view.findViewById(R.id.bkn);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return null;
    }
}
