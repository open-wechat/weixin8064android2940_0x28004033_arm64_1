package com.tencent.mm.plugin.nearby.ui;

import android.view.View;
import tw4.b6;

/* loaded from: classes7.dex */
public class f1 implements b6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ NearbySayHiListUI f143311a;

    public f1(NearbySayHiListUI nearbySayHiListUI) {
        this.f143311a = nearbySayHiListUI;
    }

    @Override // tw4.b6
    public int a(View view) {
        return this.f143311a.f143285g.getPositionForView(view);
    }
}
