package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f140880d;

    /* renamed from: e */
    public final /* synthetic */ Object f140881e;

    /* renamed from: f */
    public final /* synthetic */ c f140882f;

    public l(c cVar, int i16, Object obj) {
        this.f140882f = cVar;
        this.f140880d = i16;
        this.f140881e = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.multitalk.model.v0 v0Var = this.f140882f.f140713a;
        if (v0Var != null) {
            v0Var.F(this.f140880d, this.f140881e);
        }
    }
}
