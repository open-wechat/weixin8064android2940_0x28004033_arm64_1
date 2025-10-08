package com.tencent.mm.plugin.appbrand;

import com.tencent.luggage.sdk.processes.main.LuggageClearDuplicatedTask;

/* loaded from: classes8.dex */
public class w6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k6 f85687d;

    public w6(k6 k6Var) {
        this.f85687d = k6Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        k6 k6VarB = l.b(this.f85687d.f70470m);
        if (k6VarB != null && this.f85687d != k6VarB) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandRuntimeWC", "clearDuplicatedInstanceOnAppCreate duplicated[%d] this[%d]", Integer.valueOf(k6VarB.hashCode()), Integer.valueOf(hashCode()));
            k6VarB.e2();
        }
        new LuggageClearDuplicatedTask(this.f85687d).d();
    }
}
