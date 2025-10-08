package com.tencent.mm.plugin.fav.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s7 extends t7 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f95756d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f95757e;

    /* renamed from: f, reason: collision with root package name */
    public final View f95758f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s7(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.dws);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f95756d = (ImageView) viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.dwt);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f95757e = (TextView) viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.f40901du4);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f95758f = viewFindViewById3;
    }
}
