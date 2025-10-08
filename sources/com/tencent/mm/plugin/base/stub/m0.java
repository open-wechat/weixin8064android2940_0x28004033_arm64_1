package com.tencent.mm.plugin.base.stub;

import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;
import nt0.z9;
import rg0.j1;

/* loaded from: classes9.dex */
public class m0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xo4.b f88354d;

    public m0(WXCommProvider wXCommProvider, xo4.b bVar) {
        this.f88354d = bVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (j1.a()) {
                n8.e().g(new z9(new l0(this), null));
            }
        } catch (Exception unused) {
            m2.e("MicroMsg.WXCommProvider", "exception in NetSceneLocalProxy", null);
            this.f88354d.a();
        }
    }
}
