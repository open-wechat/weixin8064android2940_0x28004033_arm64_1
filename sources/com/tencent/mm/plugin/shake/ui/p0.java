package com.tencent.mm.plugin.shake.ui;

import android.view.View;
import tw4.b6;

/* loaded from: classes4.dex */
public class p0 implements b6 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ShakeSayHiListUI f152568a;

    public p0(ShakeSayHiListUI shakeSayHiListUI) {
        this.f152568a = shakeSayHiListUI;
    }

    @Override // tw4.b6
    public int a(View view) {
        return this.f152568a.f152462g.getPositionForView(view);
    }
}
