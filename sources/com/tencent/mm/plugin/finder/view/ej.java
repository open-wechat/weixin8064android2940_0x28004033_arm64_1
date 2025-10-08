package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class ej extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final TextView f124128d;

    /* renamed from: e */
    public final WeImageView f124129e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ej(gj gjVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.t52);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f124128d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.t54);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f124129e = (WeImageView) viewFindViewById2;
    }
}
