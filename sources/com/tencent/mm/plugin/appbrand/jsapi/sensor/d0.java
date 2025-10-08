package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.utils.e4;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class d0 implements Runnable {

    /* renamed from: d */
    public final AtomicBoolean f78092d = new AtomicBoolean(false);

    /* renamed from: e */
    public final /* synthetic */ e4 f78093e;

    /* renamed from: f */
    public final /* synthetic */ b0 f78094f;

    public d0(b0 b0Var, e4 e4Var) {
        this.f78094f = b0Var;
        this.f78093e = e4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f78092d.getAndSet(true)) {
            return;
        }
        b0 b0Var = this.f78094f;
        String str = b0Var.f78080b;
        b0Var.c(this.f78093e);
    }
}
