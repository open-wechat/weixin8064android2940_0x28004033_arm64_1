package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.RoundCornerRelativeLayout;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class p extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f127331d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f127332e;

    /* renamed from: f, reason: collision with root package name */
    public final WeImageView f127333f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(w wVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        RoundCornerRelativeLayout roundCornerRelativeLayout = (RoundCornerRelativeLayout) itemView;
        roundCornerRelativeLayout.setRadius(roundCornerRelativeLayout.getContext().getResources().getDimension(R.dimen.f36462bl));
        this.f127331d = (ImageView) itemView.findViewById(R.id.f43475o70);
        this.f127332e = (TextView) itemView.findViewById(R.id.i1g);
        this.f127333f = (WeImageView) itemView.findViewById(R.id.hi9);
    }
}
