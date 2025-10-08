package com.tencent.mm.plugin.multitalk.ilinkservice;

import java.io.IOException;

/* loaded from: classes13.dex */
public class k2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f140872d;

    /* renamed from: e */
    public final /* synthetic */ l2 f140873e;

    public k2(l2 l2Var, int i16) {
        this.f140873e = l2Var;
        this.f140872d = i16;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IOException, IllegalArgumentException {
        this.f140873e.f140887a.n(this.f140872d, false);
    }
}
