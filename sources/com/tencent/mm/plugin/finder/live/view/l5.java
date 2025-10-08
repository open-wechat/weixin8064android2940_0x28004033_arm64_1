package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class l5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveCameraOptMakeupView f110091d;

    public l5(FinderLiveCameraOptMakeupView finderLiveCameraOptMakeupView) {
        this.f110091d = finderLiveCameraOptMakeupView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f110091d.getEffectItems().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0137  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r20, int r21) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.l5.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.au9, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new m5(viewInflate);
    }
}
