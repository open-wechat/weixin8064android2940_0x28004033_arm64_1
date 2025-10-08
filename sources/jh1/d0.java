package jh1;

import org.json.JSONException;

/* loaded from: classes7.dex */
public final class d0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f279927d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.wechat.aff.affroam.q0 f279928e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i0 f279929f;

    public d0(f0 f0Var, com.tencent.wechat.aff.affroam.q0 q0Var, i0 i0Var) {
        this.f279927d = f0Var;
        this.f279928e = q0Var;
        this.f279929f = i0Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        f0 f0Var = this.f279927d;
        Object obj = f0Var.f279951j;
        com.tencent.wechat.aff.affroam.q0 q0Var = this.f279928e;
        i0 i0Var = this.f279929f;
        synchronized (obj) {
            f0Var.g(q0Var, i0Var);
            kotlin.jvm.internal.o.g(i0Var, "<set-?>");
            f0Var.f279953l = i0Var;
            f0Var.r(q0Var);
        }
        com.tencent.mm.plugin.backup.roambackup.q0.f87256a.o(this.f279927d, this.f279928e, this.f279929f);
    }
}
