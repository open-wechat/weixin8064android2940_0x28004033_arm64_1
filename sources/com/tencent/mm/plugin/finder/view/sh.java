package com.tencent.mm.plugin.finder.view;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class sh extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f125005d;

    /* renamed from: e, reason: collision with root package name */
    public final WeImageView f125006e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f125007f;

    /* renamed from: g, reason: collision with root package name */
    public final View f125008g;

    /* renamed from: h, reason: collision with root package name */
    public final View f125009h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sh(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f125005d = (TextView) itemView.findViewById(R.id.obc);
        this.f125006e = (WeImageView) itemView.findViewById(R.id.h5n);
        this.f125007f = (ImageView) itemView.findViewById(R.id.f41748h62);
        this.f125008g = itemView.findViewById(R.id.k_2);
        this.f125009h = itemView.findViewById(R.id.lqk);
    }
}
