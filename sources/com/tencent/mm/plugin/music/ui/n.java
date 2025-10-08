package com.tencent.mm.plugin.music.ui;

import b94.r2;
import gf5.hc0;
import gf5.ic0;
import gf5.jc0;
import gf5.kc0;
import rd5.t0;

/* loaded from: classes9.dex */
public class n extends r2 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ j f141951d;

    public n(j jVar) {
        this.f141951d = jVar;
    }

    @Override // do5.o
    public void F0(hc0 hc0Var, kc0 kc0Var, ic0 ic0Var, jc0 jc0Var) {
        if (ic0Var == ic0.PlayStart || ic0Var == ic0.Resume || ic0Var == ic0.Pause || ic0Var == ic0.Stop || ic0Var == ic0.Error || ic0Var == ic0.PlayEnd) {
            ((t0) t0.f344539d).B(new m(this));
        }
    }
}
