package com.tencent.mm.vfs;

import android.os.CancellationSignal;
import java.util.Iterator;
import java.util.LinkedHashSet;

/* loaded from: classes10.dex */
public class p3 implements x2 {

    /* renamed from: b, reason: collision with root package name */
    public static final p3 f199810b = new p3();

    /* renamed from: a, reason: collision with root package name */
    public final LinkedHashSet f199811a = new LinkedHashSet();

    @Override // com.tencent.mm.vfs.x2
    public void a(CancellationSignal cancellationSignal) {
        synchronized (this) {
            Iterator it = this.f199811a.iterator();
            while (it.hasNext()) {
                ((x2) it.next()).a(cancellationSignal);
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
            }
        }
    }

    @Override // com.tencent.mm.vfs.x2
    public boolean b(String str, q2 q2Var, CancellationSignal cancellationSignal) {
        boolean zB;
        synchronized (this) {
            Iterator it = this.f199811a.iterator();
            zB = true;
            while (it.hasNext()) {
                zB &= ((x2) it.next()).b(str, q2Var, cancellationSignal);
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
            }
        }
        return zB;
    }

    @Override // com.tencent.mm.vfs.x2
    public void c(boolean z16, boolean z17, CancellationSignal cancellationSignal) {
        synchronized (this) {
            Iterator it = this.f199811a.iterator();
            while (it.hasNext()) {
                ((x2) it.next()).c(z16, z17, cancellationSignal);
                if (cancellationSignal != null) {
                    cancellationSignal.throwIfCanceled();
                }
            }
        }
    }
}
