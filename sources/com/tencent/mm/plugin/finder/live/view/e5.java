package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.ui.lk;

/* loaded from: classes13.dex */
public final class e5 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public final int f109906d = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 32);

    /* renamed from: e */
    public final int f109907e = lk.a(com.tencent.mm.sdk.platformtools.a3.f181960a, 10);

    /* renamed from: f */
    public final /* synthetic */ FinderLiveCameraOptMakeupSubDetailsView f109908f;

    public e5(FinderLiveCameraOptMakeupSubDetailsView finderLiveCameraOptMakeupSubDetailsView) {
        this.f109908f = finderLiveCameraOptMakeupSubDetailsView;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f109908f.getSubMakeupItems().size();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x00b2  */
    @Override // androidx.recyclerview.widget.c2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onBindViewHolder(androidx.recyclerview.widget.h3 r29, int r30) {
        /*
            Method dump skipped, instructions count: 389
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.view.e5.onBindViewHolder(androidx.recyclerview.widget.h3, int):void");
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = View.inflate(parent.getContext(), R.layout.aod, null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new f5(viewInflate);
    }
}
