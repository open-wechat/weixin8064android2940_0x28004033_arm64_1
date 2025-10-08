package com.tencent.mm.plugin.lite;

import java.util.HashSet;

/* loaded from: classes12.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i40.a0 f134954d;

    public c0(i40.a0 a0Var) {
        this.f134954d = a0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((HashSet) w.f135848p).add(this.f134954d);
    }
}
