package com.tencent.mm.plugin.game.commlib;

import bv4.w;
import rg0.j1;

@cv4.b
/* loaded from: classes6.dex */
public class l extends w implements qu2.e {

    /* renamed from: d, reason: collision with root package name */
    public volatile su2.c f130983d;

    public final su2.c aa() {
        if (this.f130983d == null && j1.a()) {
            synchronized (this) {
                if (this.f130983d == null) {
                    this.f130983d = new su2.c(j1.u().f345459f);
                }
            }
        }
        return this.f130983d;
    }
}
