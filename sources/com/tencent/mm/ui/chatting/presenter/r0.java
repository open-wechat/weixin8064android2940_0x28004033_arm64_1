package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class r0 extends com.tencent.mm.ui.chatting.adapter.e0 {

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f189987i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f189988m;

    /* renamed from: n, reason: collision with root package name */
    public final TextView f189989n;

    public r0(s0 s0Var, View view) {
        super(view);
        this.f189987i = (ImageView) view.findViewById(R.id.dum);
        TextView textView = (TextView) view.findViewById(R.id.f40899du0);
        this.f189988m = textView;
        textView.setVisibility(0);
        TextView textView2 = (TextView) view.findViewById(R.id.dvy);
        this.f189989n = textView2;
        textView2.setVisibility(0);
    }
}
