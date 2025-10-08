package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.mv.ui.view.FrameListView2;

/* loaded from: classes7.dex */
public final class y4 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final FrameListView2 f142740d;

    /* JADX WARN: Illegal instructions before constructor call */
    public y4(ViewGroup parent) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        super(new FrameListView2(context, null));
        View view = this.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type com.tencent.mm.plugin.mv.ui.view.FrameListView2");
        this.f142740d = (FrameListView2) view;
    }
}
