package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class s2 extends com.tencent.mm.ui.chatting.adapter.e0 {

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f190007i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f190008m;

    public s2(t2 t2Var, View view) {
        super(view);
        this.f190007i = (ImageView) view.findViewById(R.id.dum);
        TextView textView = (TextView) view.findViewById(R.id.f40899du0);
        this.f190008m = textView;
        textView.setVisibility(0);
    }
}
