package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class j2 extends com.tencent.mm.ui.chatting.adapter.e0 {

    /* renamed from: i */
    public final ImageView f189939i;

    /* renamed from: m */
    public final TextView f189940m;

    public j2(k2 k2Var, View view) {
        super(view);
        this.f189939i = (ImageView) view.findViewById(R.id.dum);
        this.f186760g.setSingleLine(false);
        this.f186760g.setMaxLines(2);
        this.f189940m = (TextView) view.findViewById(R.id.du3);
    }
}
