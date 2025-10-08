package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class u9 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d */
    public final ImageView f104780d;

    /* renamed from: e */
    public final TextView f104781e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u9(v9 v9Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f104780d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f104781e = (TextView) viewFindViewById2;
    }
}
