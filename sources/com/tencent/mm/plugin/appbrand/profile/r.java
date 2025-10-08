package com.tencent.mm.plugin.appbrand.profile;

import android.os.Debug;
import com.tencent.mm.plugin.appbrand.t8;
import fd.b0;

/* loaded from: classes8.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f82608d;

    public r(v vVar) {
        this.f82608d = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Debug.MemoryInfo memoryInfo = new Debug.MemoryInfo();
        Debug.getMemoryInfo(memoryInfo);
        int i16 = b0.a(memoryInfo).f227805a * 1024 * 1024;
        t8 t8Var = this.f82608d.f82600e;
        jc1.b bVarC = jc1.l.c(String.valueOf(t8Var != null ? Integer.valueOf(t8Var.hashCode()) : null));
        if (bVarC != null) {
            bVarC.a(0L, i16, jc1.l.a());
        }
    }
}
