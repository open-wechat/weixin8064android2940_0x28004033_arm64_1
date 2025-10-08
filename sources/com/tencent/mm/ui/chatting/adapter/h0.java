package com.tencent.mm.ui.chatting.adapter;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class h0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f186775d;

    public h0(View view) {
        super(view);
        TextView textView = (TextView) view.findViewById(R.id.cqn);
        this.f186775d = textView;
        textView.setTextColor(view.getContext().getResources().getColor(R.color.f35794m2));
        view.findViewById(R.id.cgi).setBackgroundColor(view.getContext().getResources().getColor(R.color.f35791lz));
    }
}
