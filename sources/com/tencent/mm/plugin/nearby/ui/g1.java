package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import tw4.f6;

/* loaded from: classes4.dex */
public class g1 implements f6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143314a;

    public g1(NearbySayHiListUI nearbySayHiListUI) {
        this.f143314a = nearbySayHiListUI;
    }

    @Override // tw4.f6
    public void a(View view, int i16, int i17) {
        this.f143314a.f143285g.performItemClick(view, i16, i17);
    }
}
