package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes.dex */
public final class k4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final RelativeLayout f110733d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f110734e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f110735f;

    /* renamed from: g, reason: collision with root package name */
    public final View f110736g;

    /* renamed from: h, reason: collision with root package name */
    public final View f110737h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k4(w4 w4Var, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f110733d = (RelativeLayout) itemView.findViewById(R.id.ntl);
        this.f110734e = (WeImageView) itemView.findViewById(R.id.eqe);
        this.f110735f = (TextView) itemView.findViewById(R.id.eqf);
        this.f110736g = itemView.findViewById(R.id.lqe);
        this.f110737h = itemView.findViewById(R.id.dsf);
    }
}
