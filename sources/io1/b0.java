package io1;

import com.tencent.mm.vfs.b2;
import com.tencent.mm.vfs.k6;
import com.tencent.mm.vfs.l6;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class b0 implements Runnable {

    /* renamed from: i */
    public static final a0 f271490i = new a0(null);

    /* renamed from: d */
    public final x f271491d;

    /* renamed from: e */
    public final boolean f271492e;

    /* renamed from: f */
    public final l6 f271493f;

    /* renamed from: g */
    public final CancellationSignal f271494g;

    /* renamed from: h */
    public final Runnable f271495h;

    public b0(x callback, boolean z16, l6 l6Var, CancellationSignal cancellationSignal, Runnable runnable) {
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f271491d = callback;
        this.f271492e = z16;
        this.f271493f = l6Var;
        this.f271494g = cancellationSignal;
        this.f271495h = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        x xVar = this.f271491d;
        CancellationSignal cancellationSignal = this.f271494g;
        if (cancellationSignal != null) {
            try {
                cancellationSignal.throwIfCanceled();
            } catch (OperationCanceledException unused) {
                xVar.a(true);
                return;
            }
        }
        Runnable runnable = this.f271495h;
        if (runnable != null) {
            runnable.run();
        }
        if (cancellationSignal != null) {
            cancellationSignal.throwIfCanceled();
        }
        f271490i.b();
        Iterator it = ((j65.b) b2.e(this.f271492e, this.f271493f)).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            xVar.b((k6) it.next());
            i16++;
            if ((i16 & 15) == 0 && cancellationSignal != null) {
                cancellationSignal.throwIfCanceled();
            }
        }
        xVar.a(false);
    }
}
