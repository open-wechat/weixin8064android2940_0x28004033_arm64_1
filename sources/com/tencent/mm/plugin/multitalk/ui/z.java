package com.tencent.mm.plugin.multitalk.ui;

import com.tencent.mm.plugin.multitalk.model.e3;

/* loaded from: classes13.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f141591d;

    public z(int i16) {
        this.f141591d = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        e3.Ca().m(this.f141591d);
    }
}
