package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class i1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f106943d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f106944e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f106945f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f106946g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f106943d = (TextView) itemView.findViewById(R.id.t_);
        this.f106944e = (TextView) itemView.findViewById(R.id.f39714ta);
        this.f106945f = (TextView) itemView.findViewById(R.id.r9f);
        this.f106946g = (TextView) itemView.findViewById(R.id.f39709t5);
    }
}
