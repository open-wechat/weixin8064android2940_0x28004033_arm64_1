package sx0;

import bv4.n0;
import com.tencent.mm.storage.d3;
import mx0.b0;
import nt0.b2;
import nx0.g0;
import ox0.i2;

/* loaded from: classes7.dex */
public final class d implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f359468d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g0 f359469e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ long f359470f;

    public d(String str, g0 g0Var, long j16) {
        this.f359468d = str;
        this.f359469e = g0Var;
        this.f359470f = j16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f359468d;
        if (str == null) {
            str = "";
        }
        int i16 = 1;
        if (str.length() == 0) {
            i16 = 0;
        } else if (d3.d4(str)) {
            i16 = 3;
        } else if (d3.g4(str)) {
            i16 = 6;
        } else if (b2.C(str)) {
            i16 = 4;
        } else if (d3.h4(str)) {
            i16 = 5;
        } else if (d3.E4(str)) {
            i16 = 2;
        }
        b0 b0Var = (b0) n0.c(b0.class);
        g0 g0Var = this.f359469e;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(23393, g0Var.field_username, g0Var.field_nickname, g0Var.field_openImAppId, ((i2) b0Var).Na(g0Var.field_openImAppId, g0Var.field_openImDescWordingId), 13, 0, Integer.valueOf(i16), this.f359468d, g0Var.field_finderUsername, Long.valueOf(this.f359470f), Integer.valueOf(g0Var.field_kefuType));
    }
}
