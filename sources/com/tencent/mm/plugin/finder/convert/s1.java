package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class s1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final TextView f98799d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f98800e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(View itemView) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f98799d = (TextView) itemView.findViewById(R.id.obc);
        this.f98800e = (ImageView) itemView.findViewById(R.id.h5n);
    }
}
