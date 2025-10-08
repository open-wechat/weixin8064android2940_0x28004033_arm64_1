package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class b0 extends com.tencent.mm.ui.chatting.adapter.e0 {

    /* renamed from: i */
    public final ImageView f189864i;

    /* renamed from: m */
    public final TextView f189865m;

    public b0(c0 c0Var, View view) {
        super(view);
        this.f189864i = (ImageView) view.findViewById(R.id.dum);
        this.f186760g.setSingleLine(false);
        this.f186760g.setMaxLines(2);
        this.f189865m = (TextView) view.findViewById(R.id.du3);
    }
}
