package com.tencent.mm.ui.chatting.adapter;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public abstract class e0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f186757d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f186758e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f186759f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f186760g;

    /* renamed from: h, reason: collision with root package name */
    public final View f186761h;

    public e0(View view) {
        super(view);
        this.f186761h = view;
        this.f186757d = (ImageView) view.findViewById(R.id.dte);
        this.f186758e = (TextView) view.findViewById(R.id.dvd);
        this.f186759f = (TextView) view.findViewById(R.id.dwo);
        TextView textView = (TextView) view.findViewById(R.id.dwp);
        this.f186760g = textView;
        textView.setSingleLine(false);
        textView.setMaxLines(2);
        view.setOnClickListener(new c0(this));
        view.setOnLongClickListener(new d0(this));
    }

    public void h(TextView textView, String str) {
        if (x8.K0(str)) {
            return;
        }
        textView.setText(es2.q.c(textView.getContext(), textView.getText(), str));
    }
}
