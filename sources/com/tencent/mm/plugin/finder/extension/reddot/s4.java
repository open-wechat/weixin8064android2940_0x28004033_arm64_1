package com.tencent.mm.plugin.finder.extension.reddot;

import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public final class s4 implements Runnable {

    /* renamed from: d */
    public final WeakReference f100119d;

    /* renamed from: e */
    public final String f100120e;

    public s4(WeakReference rHelper, String key) {
        kotlin.jvm.internal.o.g(rHelper, "rHelper");
        kotlin.jvm.internal.o.g(key, "key");
        this.f100119d = rHelper;
        this.f100120e = key;
    }

    @Override // java.lang.Runnable
    public void run() {
        oh5.f0 f0Var;
        u4 u4Var = (u4) this.f100119d.get();
        if (u4Var != null) {
            u4Var.f100152c.invoke(this.f100120e, u4Var.f100155f, u4Var.f100157h);
            u4Var.f100154e = "";
            u4Var.f100155f = "";
            u4Var.f100157h = null;
            s4 s4Var = u4Var.f100156g;
            if (s4Var != null) {
                ((com.tencent.mm.sdk.platformtools.q3) ((oh5.n) u4Var.f100158i).getValue()).removeCallbacks(s4Var);
            }
            u4Var.f100156g = null;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("RedDotFreqCtrlClickHelper", "ClickWatchTask run but Helper is null!", null);
        }
    }
}
