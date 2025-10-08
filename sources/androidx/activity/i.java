package androidx.activity;

import androidx.lifecycle.n;
import androidx.lifecycle.o;
import androidx.lifecycle.y;
import java.util.ArrayDeque;
import java.util.Iterator;

/* loaded from: classes12.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Runnable f4892a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayDeque f4893b = new ArrayDeque();

    public i(Runnable runnable) {
        this.f4892a = runnable;
    }

    public void a(y yVar, g gVar) {
        o lifecycle = yVar.getLifecycle();
        if (lifecycle.b() == n.DESTROYED) {
            return;
        }
        gVar.addCancellable(new OnBackPressedDispatcher$LifecycleOnBackPressedCancellable(this, lifecycle, gVar));
    }

    public a b(g gVar) {
        this.f4893b.add(gVar);
        h hVar = new h(this, gVar);
        gVar.addCancellable(hVar);
        return hVar;
    }

    public void c() {
        Iterator itDescendingIterator = this.f4893b.descendingIterator();
        while (itDescendingIterator.hasNext()) {
            g gVar = (g) itDescendingIterator.next();
            if (gVar.isEnabled()) {
                gVar.handleOnBackPressed();
                return;
            }
        }
        Runnable runnable = this.f4892a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
