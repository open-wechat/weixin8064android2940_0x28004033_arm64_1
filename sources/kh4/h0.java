package kh4;

/* loaded from: classes6.dex */
public final class h0 {

    /* renamed from: a */
    public final long f289524a;

    /* renamed from: b */
    public final g0 f289525b;

    /* renamed from: c */
    public final long f289526c;

    public h0(long j16, g0 type) {
        kotlin.jvm.internal.o.g(type, "type");
        this.f289524a = j16;
        this.f289525b = type;
        this.f289526c = 1478L;
    }

    public final void a(f0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        long j16 = this.f289526c;
        long j17 = item.f289511a;
        g0Var.z(j16, j17);
        long j18 = this.f289524a;
        if (j18 > 0) {
            g0Var.z(j18, j17);
        }
    }
}
