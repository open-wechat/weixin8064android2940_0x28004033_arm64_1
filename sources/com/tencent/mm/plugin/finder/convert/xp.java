package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;

/* loaded from: classes2.dex */
public final class xp extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f99267d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f99268e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xp(bq bqVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) itemView;
        roundCornerRelativeLayout.setRadius(roundCornerRelativeLayout.getContext().getResources().getDimension(R.dimen.f36550dv));
        this.f99267d = (ImageView) itemView.findViewById(R.id.kiu);
        this.f99268e = (TextView) itemView.findViewById(R.id.kiw);
    }
}
