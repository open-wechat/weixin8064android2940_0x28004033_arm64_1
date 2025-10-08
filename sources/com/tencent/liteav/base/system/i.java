package com.tencent.liteav.base.system;

import com.tencent.liteav.base.util.i;

/* loaded from: classes14.dex */
final /* synthetic */ class i implements i.a {

    /* renamed from: a, reason: collision with root package name */
    private static final i f27939a = new i();

    private i() {
    }

    public static i.a a() {
        return f27939a;
    }

    @Override // com.tencent.liteav.base.util.i.a
    public final void a(boolean z16) {
        LiteavSystemInfo.onAppBackgroundStateChanged(z16);
    }
}
