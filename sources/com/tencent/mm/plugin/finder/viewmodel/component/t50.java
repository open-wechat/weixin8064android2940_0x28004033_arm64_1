package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class t50 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSpeedControlUIC f127866d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t50(FinderSpeedControlUIC finderSpeedControlUIC) {
        super(0);
        this.f127866d = finderSpeedControlUIC;
    }

    @Override // di5.a
    public Object invoke() {
        View viewInflate = com.tencent.mm.ui.ad.b(this.f127866d.getContext()).inflate(R.layout.b9n, (ViewGroup) null);
        View viewFindViewById = viewInflate.findViewById(R.id.g3_);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        com.tencent.mm.ui.sj.a((TextView) viewFindViewById);
        return viewInflate;
    }
}
