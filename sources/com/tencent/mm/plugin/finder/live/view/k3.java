package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class k3 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f110064d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f110065e;

    /* renamed from: f, reason: collision with root package name */
    public final View f110066f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k3(View mItemView) {
        super(mItemView);
        kotlin.jvm.internal.o.g(mItemView, "mItemView");
        this.f110064d = mItemView;
        View viewFindViewById = this.itemView.findViewById(R.id.eph);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f110065e = (TextView) viewFindViewById;
        View viewFindViewById2 = this.itemView.findViewById(R.id.epi);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f110066f = viewFindViewById2;
    }
}
