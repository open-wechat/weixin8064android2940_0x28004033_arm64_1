package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class d3 extends com.tencent.mm.ui.chatting.adapter.e0 {

    /* renamed from: i */
    public final ImageView f189884i;

    /* renamed from: m */
    public final TextView f189885m;

    /* renamed from: n */
    public final TextView f189886n;

    public d3(e3 e3Var, View view) {
        super(view);
        this.f189884i = (ImageView) view.findViewById(R.id.dum);
        this.f189885m = (TextView) view.findViewById(R.id.du0);
        TextView textView = (TextView) view.findViewById(R.id.dvy);
        this.f189886n = textView;
        textView.setVisibility(0);
    }
}
