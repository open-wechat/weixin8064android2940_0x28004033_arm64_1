package com.tencent.mm.plugin.appbrand.media.record;

import com.tencent.mm.plugin.appbrand.media.record.record_imp.RecordParam;

/* loaded from: classes15.dex */
public class u implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecordParam f80905d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a0 f80906e;

    public u(a0 a0Var, RecordParam recordParam) {
        this.f80906e = a0Var;
        this.f80905d = recordParam;
    }

    @Override // java.lang.Runnable
    public void run() {
        synchronized (this.f80906e.f80845c) {
            a0 a0Var = this.f80906e;
            a0Var.f80846d = this.f80905d;
            a0.c(a0Var);
        }
    }
}
