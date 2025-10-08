package com.tencent.mm.ui.chatting.presenter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class b2 extends com.tencent.mm.ui.chatting.adapter.e0 {

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f189868i;

    /* renamed from: m, reason: collision with root package name */
    public final TextView f189869m;

    public b2(c2 c2Var, View view) {
        super(view);
        this.f189868i = (ImageView) view.findViewById(R.id.dum);
        ((TextView) view.findViewById(R.id.f40899du0)).setVisibility(8);
        TextView textView = (TextView) view.findViewById(R.id.dvy);
        this.f189869m = textView;
        textView.setVisibility(0);
        ImageView imageView = (ImageView) view.findViewById(R.id.dur);
        imageView.setImageResource(R.drawable.as8);
        imageView.setVisibility(0);
    }
}
