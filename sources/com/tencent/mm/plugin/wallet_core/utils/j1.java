package com.tencent.mm.plugin.wallet_core.utils;

import android.view.View;

/* loaded from: classes4.dex */
public class j1 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ View f170874a;

    public j1(View view) {
        this.f170874a = view;
    }

    @Override // y45.u1
    public void onStatusChange(boolean z16) {
        View view = this.f170874a;
        if (view != null) {
            view.setEnabled(z16);
        }
    }
}
