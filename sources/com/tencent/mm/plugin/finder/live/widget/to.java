package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class to extends c75.s0 {

    /* renamed from: n */
    public final ImageView f113223n;

    /* renamed from: o */
    public final TextView f113224o;

    /* renamed from: p */
    public final WeImageView f113225p;

    /* renamed from: q */
    public final View f113226q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public to(wo woVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.gln);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f113223n = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.gpb);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f113224o = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.qt4);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f113225p = (WeImageView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.qt5);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f113226q = viewFindViewById4;
    }
}
