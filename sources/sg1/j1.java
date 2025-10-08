package sg1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class j1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m1 f355851d;

    public j1(m1 m1Var) {
        this.f355851d = m1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        m1 m1Var = this.f355851d;
        synchronized (m1Var) {
            if (m1Var.f355886c) {
                m1Var.f355886c = false;
                m2.j(m1Var.f355884a, "endRecover", null);
                vg1.g.f381517a.d();
            }
        }
    }
}
