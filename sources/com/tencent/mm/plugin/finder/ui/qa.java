package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class qa extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f122001d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f122002e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f122003f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f122004g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qa(FinderPostAtUI finderPostAtUI, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.a_4);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f122001d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.kbq);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f122002e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f40027a85);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f122003f = (ImageView) viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.a89);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f122004g = (TextView) viewFindViewById4;
    }
}
