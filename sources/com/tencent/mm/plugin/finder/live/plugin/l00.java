package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;

/* loaded from: classes3.dex */
public final class l00 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ x00 f107249d;

    /* renamed from: e */
    public final /* synthetic */ View f107250e;

    public l00(x00 x00Var, View view) {
        this.f107249d = x00Var;
        this.f107250e = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        x00.s1(this.f107249d, this.f107250e);
    }
}
