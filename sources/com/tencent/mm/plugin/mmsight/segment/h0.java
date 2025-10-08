package com.tencent.mm.plugin.mmsight.segment;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.h3;

/* loaded from: classes7.dex */
public final class h0 extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f140226d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtend, View itemView, int i16) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        if (i16 == recyclerThumbSeekBarExtend.A) {
            View childAt = ((LinearLayout) itemView).getChildAt(0);
            kotlin.jvm.internal.o.e(childAt, "null cannot be cast to non-null type android.widget.ImageView");
            this.f140226d = (ImageView) childAt;
        }
    }
}
