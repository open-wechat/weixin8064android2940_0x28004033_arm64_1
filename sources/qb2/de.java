package qb2;

/* loaded from: classes3.dex */
public final class de {

    /* renamed from: a, reason: collision with root package name */
    public final String f334273a;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f334274b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.n3 f334275c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f334276d;

    public de(String str, String str2, Runnable runnable, int i16, kotlin.jvm.internal.i iVar) {
        str = (i16 & 1) != 0 ? null : str;
        str2 = (i16 & 2) != 0 ? null : str2;
        runnable = (i16 & 4) != 0 ? null : runnable;
        this.f334273a = str;
        this.f334274b = true;
        ce ceVar = new ce(this, runnable);
        this.f334275c = ceVar;
        this.f334276d = com.tencent.mm.sdk.platformtools.x8.K0(str2) ? new com.tencent.mm.sdk.platformtools.q3(ceVar) : new com.tencent.mm.sdk.platformtools.q3(str2, ceVar);
    }

    public final void a() {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f334273a);
        sb6.append(" finishTask isQuit:");
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f334276d;
        sb6.append(q3Var.isQuit());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleTaskLooper", sb6.toString(), null);
        q3Var.sendEmptyMessage(2);
    }

    public final void b() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleTaskLooper", this.f334273a + " removeTask", null);
        this.f334276d.removeCallbacksAndMessages(null);
        this.f334274b = true;
    }

    public final void c(Long l16) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(this.f334273a);
        sb6.append(" tryRunTask isQuit:");
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f334276d;
        sb6.append(q3Var.isQuit());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SingleTaskLooper", sb6.toString(), null);
        q3Var.obtainMessage(1, l16).sendToTarget();
    }
}
