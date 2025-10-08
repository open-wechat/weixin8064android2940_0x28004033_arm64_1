package gl0;

import java.util.Iterator;

/* loaded from: classes6.dex */
public final class o1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p1 f254153d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f254154e;

    public o1(p1 p1Var, boolean z16) {
        this.f254153d = p1Var;
        this.f254154e = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Iterator it = this.f254153d.f().iterator();
        while (it.hasNext()) {
            ((i1) it.next()).a(this.f254154e);
        }
    }
}
