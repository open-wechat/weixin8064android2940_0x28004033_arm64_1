package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class pw extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f127449d;

    /* renamed from: e, reason: collision with root package name */
    public final ProgressBar f127450e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pw(qy qyVar, View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f127449d = (TextView) itemView.findViewById(R.id.g0j);
        this.f127450e = (ProgressBar) itemView.findViewById(R.id.g0i);
    }
}
