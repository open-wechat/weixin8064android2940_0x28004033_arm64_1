package com.tencent.mm.plugin.game.ui.chat_tab;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class b1 {

    /* renamed from: a */
    public final TextView f132801a;

    /* renamed from: b */
    public final ImageView f132802b;

    /* renamed from: c */
    public final ImageView f132803c;

    /* renamed from: d */
    public final TextView f132804d;

    /* renamed from: e */
    public final View f132805e;

    public b1(c1 c1Var, View view) {
        this.f132805e = view;
        this.f132801a = (TextView) view.findViewById(R.id.avt);
        ImageView imageView = (ImageView) view.findViewById(R.id.avq);
        this.f132802b = imageView;
        this.f132803c = (ImageView) view.findViewById(R.id.m49);
        this.f132804d = (TextView) view.findViewById(R.id.avs);
        if (c1Var.f132811e.f132716h == null) {
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            Context context = c1Var.f132810d;
            layoutParams.width = context.getResources().getDimensionPixelSize(R.dimen.gm);
            layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.gm);
            imageView.setLayoutParams(layoutParams);
        }
    }
}
