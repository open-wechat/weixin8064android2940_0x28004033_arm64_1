package com.tencent.mm.plugin.label.ui.searchContact;

import android.content.Context;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.gk;

/* loaded from: classes.dex */
public final class a extends s0 {

    /* renamed from: n, reason: collision with root package name */
    public final View f134847n;

    /* renamed from: o, reason: collision with root package name */
    public final ImageView f134848o;

    /* renamed from: p, reason: collision with root package name */
    public final TextView f134849p;

    /* renamed from: q, reason: collision with root package name */
    public final TextView f134850q;

    /* renamed from: r, reason: collision with root package name */
    public final CheckBox f134851r;

    /* renamed from: s, reason: collision with root package name */
    public final View f134852s;

    /* renamed from: t, reason: collision with root package name */
    public final TextView f134853t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(View convertView) {
        super(convertView);
        kotlin.jvm.internal.o.g(convertView, "convertView");
        Context context = convertView.getContext();
        View viewFindViewById = convertView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.e(viewFindViewById, "null cannot be cast to non-null type android.widget.ImageView");
        this.f134848o = (ImageView) viewFindViewById;
        View viewFindViewById2 = convertView.findViewById(R.id.odf);
        kotlin.jvm.internal.o.e(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.f134849p = (TextView) viewFindViewById2;
        View viewFindViewById3 = convertView.findViewById(R.id.cut);
        kotlin.jvm.internal.o.e(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.f134850q = (TextView) viewFindViewById3;
        this.f134847n = convertView.findViewById(R.id.che);
        View viewFindViewById4 = convertView.findViewById(R.id.mie);
        kotlin.jvm.internal.o.e(viewFindViewById4, "null cannot be cast to non-null type android.widget.CheckBox");
        this.f134851r = (CheckBox) viewFindViewById4;
        ImageView imageView = (ImageView) convertView.findViewById(R.id.c8h);
        View viewFindViewById5 = convertView.findViewById(R.id.kjo);
        kotlin.jvm.internal.o.e(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.f134853t = (TextView) viewFindViewById5;
        this.f134852s = convertView.findViewById(R.id.c8i);
        if (imageView != null) {
            imageView.setImageDrawable(gk.e(context, R.raw.sns_label_more_btn, context.getResources().getColor(R.color.FG_4)));
        }
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        convertView.setTag(this);
    }
}
