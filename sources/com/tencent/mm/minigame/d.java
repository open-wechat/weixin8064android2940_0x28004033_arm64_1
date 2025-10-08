package com.tencent.mm.minigame;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class d implements l45.c {
    @Override // l45.c
    public boolean a(String str) {
        return false;
    }

    @Override // l45.c
    public void b() {
    }

    @Override // l45.c
    public void c(boolean z16) {
    }

    @Override // l45.c
    public boolean d(String str) {
        boolean z16 = false;
        if (str != null && wk5.n0.y(str, "com.tencent.wva.hostsdk.container", false)) {
            z16 = true;
        }
        m2.j("AppBrandVASHandle", "WVA.Activity.isSupportVAS " + str + " -> " + z16, null);
        return z16;
    }

    @Override // l45.c
    public boolean e() {
        return true;
    }

    @Override // l45.c
    public void f() {
    }
}
