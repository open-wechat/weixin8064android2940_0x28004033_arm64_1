package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;

/* loaded from: classes.dex */
public final class fu implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ku f111832a;

    public fu(ku kuVar) {
        this.f111832a = kuVar;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) {
        this.f111832a.w(i16, i17, intent);
    }
}
