package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes10.dex */
public class k7 implements x2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f199721a;

    public k7(AtomicBoolean atomicBoolean) {
        this.f199721a = atomicBoolean;
    }

    @Override // com.tencent.mm.vfs.x2
    public void a(CancellationSignal cancellationSignal) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.VFSApplier", "onMaintenanceBegin", null);
        this.f199721a.set(true);
    }

    @Override // com.tencent.mm.vfs.x2
    public boolean b(String str, q2 q2Var, CancellationSignal cancellationSignal) {
        return true;
    }

    @Override // com.tencent.mm.vfs.x2
    public void c(boolean z16, boolean z17, CancellationSignal cancellationSignal) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.VFSApplier", "onMaintenanceEnd", null);
        this.f199721a.set(false);
    }
}
