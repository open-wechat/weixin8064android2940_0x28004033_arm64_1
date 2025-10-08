package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes2.dex */
public final class x6 {

    /* renamed from: a */
    public final WxRecyclerView f113621a;

    public x6(ViewGroup root, di5.l callback) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(callback, "callback");
        View viewFindViewById = root.findViewById(R.id.my2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) viewFindViewById;
        this.f113621a = wxRecyclerView;
        wxRecyclerView.f(new w6(this));
    }
}
