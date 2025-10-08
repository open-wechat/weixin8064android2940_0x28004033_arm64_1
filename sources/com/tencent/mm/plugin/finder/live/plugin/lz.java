package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class lz implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oz f107374d;

    public lz(oz ozVar) {
        this.f107374d = ozVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Integer num = (Integer) obj;
        oz ozVar = this.f107374d;
        String str = ozVar.f107761q;
        StringBuilder sb6 = new StringBuilder("currentWidth = ");
        View view = ozVar.f107762r;
        sb6.append(view.getLayoutParams().width);
        sb6.append(", targetWidth:");
        sb6.append(num);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        kotlin.jvm.internal.o.d(num);
        int iIntValue = num.intValue();
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
        layoutParams.width = iIntValue;
        view.setLayoutParams(layoutParams);
        view.invalidate();
    }
}
