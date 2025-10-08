package com.tencent.mm.plugin.finder.profile;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class x extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f117966d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f117967e;

    /* renamed from: f, reason: collision with root package name */
    public final View f117968f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f117969g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.kys);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f117966d = (TextView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.kyi);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f117967e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.d0v);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f117968f = viewFindViewById3;
        View viewFindViewById4 = itemView.findViewById(R.id.kyg);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f117969g = (TextView) viewFindViewById4;
    }
}
