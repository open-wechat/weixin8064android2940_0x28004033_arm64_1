package com.tencent.mm.plugin.multitalk.model;

/* loaded from: classes13.dex */
public final class r3 implements q3 {

    /* renamed from: a, reason: collision with root package name */
    public g0 f141306a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f141307b;

    public r3() {
        System.currentTimeMillis();
        this.f141307b = true;
    }

    public void a(boolean z16) {
        if (!z16 && this.f141306a == null) {
            this.f141306a = new g0(1920, 1080, 5, 3000, 0, "video/avc");
        }
        if (z16) {
            this.f141306a = null;
        }
    }
}
