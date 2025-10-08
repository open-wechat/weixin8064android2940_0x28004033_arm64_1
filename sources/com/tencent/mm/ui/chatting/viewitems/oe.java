package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class oe extends g0 {

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f191984b;

    /* renamed from: c, reason: collision with root package name */
    public TextView f191985c;

    public oe a(View view) {
        super.create(view);
        this.f191984b = (LinearLayout) view.findViewById(R.id.kpw);
        this.f191985c = (TextView) view.findViewById(R.id.g_t);
        this.maskView = view.findViewById(R.id.bpa);
        return this;
    }

    @Override // com.tencent.mm.ui.chatting.viewitems.g0
    public View getMainContainerView() {
        return null;
    }
}
