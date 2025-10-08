package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public final class f5 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f109927d;

    /* renamed from: e, reason: collision with root package name */
    public final View f109928e;

    /* renamed from: f, reason: collision with root package name */
    public final View f109929f;

    /* renamed from: g, reason: collision with root package name */
    public final View f109930g;

    /* renamed from: h, reason: collision with root package name */
    public final View f109931h;

    /* renamed from: i, reason: collision with root package name */
    public final ImageView f109932i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f5(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.er8);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f109927d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.er7);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f109928e = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.er5);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f109929f = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.er6);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f109930g = viewFindViewById4;
        View viewFindViewById5 = itemView.findViewById(R.id.f41137er4);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f109931h = viewFindViewById5;
        View viewFindViewById6 = itemView.findViewById(R.id.syx);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.f109932i = (ImageView) viewFindViewById6;
    }
}
