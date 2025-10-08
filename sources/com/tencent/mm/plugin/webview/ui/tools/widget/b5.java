package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.neattextview.textview.view.NeatTextView;

/* loaded from: classes13.dex */
public final class b5 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f176947a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f176948b;

    /* renamed from: c, reason: collision with root package name */
    public final NeatTextView f176949c;

    /* renamed from: d, reason: collision with root package name */
    public final WeImageView f176950d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f176951e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f176952f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f176953g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f176954h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f176955i;

    /* renamed from: j, reason: collision with root package name */
    public final ImageView f176956j;

    public b5(k5 k5Var, View itemView) {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f176947a = (TextView) itemView.findViewById(R.id.ase);
        this.f176948b = (TextView) itemView.findViewById(R.id.asd);
        NeatTextView neatTextView = (NeatTextView) itemView.findViewById(R.id.asb);
        this.f176949c = neatTextView;
        this.f176950d = (WeImageView) itemView.findViewById(R.id.asc);
        this.f176951e = (ImageView) itemView.findViewById(R.id.ajj);
        this.f176952f = (ImageView) itemView.findViewById(R.id.ajl);
        this.f176953g = (TextView) itemView.findViewById(R.id.ajo);
        this.f176954h = (TextView) itemView.findViewById(R.id.ajm);
        this.f176955i = (ImageView) itemView.findViewById(R.id.aot);
        this.f176956j = (ImageView) itemView.findViewById(R.id.aou);
        Context context = itemView.getContext();
        kotlin.jvm.internal.o.d(context);
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.f35038d8, typedValue, true);
        int i16 = typedValue.resourceId;
        Object obj = u3.j.f369215a;
        neatTextView.setTextColor(u3.f.a(context, i16));
    }
}
