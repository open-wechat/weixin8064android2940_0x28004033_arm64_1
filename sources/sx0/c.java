package sx0;

import bv4.n0;
import mx0.b0;
import nx0.g0;
import ox0.i2;

/* loaded from: classes7.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f359464d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f359465e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f359466f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ long f359467g;

    public c(g0 g0Var, int i16, int i17, long j16) {
        this.f359464d = g0Var;
        this.f359465e = i16;
        this.f359466f = i17;
        this.f359467g = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = (b0) n0.c(b0.class);
        g0 g0Var = this.f359464d;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23393, g0Var.field_username, g0Var.field_nickname, g0Var.field_openImAppId, ((i2) b0Var).Na(g0Var.field_openImAppId, g0Var.field_openImDescWordingId), Integer.valueOf(this.f359465e), Integer.valueOf(this.f359466f), 0, "", g0Var.field_finderUsername, Long.valueOf(this.f359467g), Integer.valueOf(g0Var.field_kefuType));
    }
}
