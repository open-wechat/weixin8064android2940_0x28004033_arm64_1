package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class l3 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f110083d;

    /* renamed from: e, reason: collision with root package name */
    public final View f110084e;

    /* renamed from: f, reason: collision with root package name */
    public final View f110085f;

    /* renamed from: g, reason: collision with root package name */
    public final View f110086g;

    /* renamed from: h, reason: collision with root package name */
    public final View f110087h;

    /* renamed from: i, reason: collision with root package name */
    public final View f110088i;

    /* renamed from: m, reason: collision with root package name */
    public final ImageView f110089m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.er8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110083d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.er7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f110084e = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.er5);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f110085f = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.er6);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f110086g = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.f41137er4);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f110087h = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.opm);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f110088i = viewFindViewById6;
        View viewFindViewById7 = itemView.findViewById(R.id.syx);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        this.f110089m = (ImageView) viewFindViewById7;
    }
}
