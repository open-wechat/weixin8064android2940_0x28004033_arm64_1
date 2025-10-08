package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;

/* loaded from: classes.dex */
public final class tt implements i40.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ku f113239a;

    public tt(ku kuVar) {
        this.f113239a = kuVar;
    }

    @Override // i40.x
    public final void onActivityResult(int i16, int i17, Intent intent) {
        this.f113239a.w(i16, i17, intent);
    }
}
