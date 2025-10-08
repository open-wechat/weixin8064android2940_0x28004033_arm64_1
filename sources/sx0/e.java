package sx0;

import bv4.n0;
import mx0.b0;
import nx0.g0;
import ox0.i2;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g0 f359471d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f359472e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a f359473f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f359474g;

    public e(g0 g0Var, int i16, a aVar, String str) {
        this.f359471d = g0Var;
        this.f359472e = i16;
        this.f359473f = aVar;
        this.f359474g = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = (b0) n0.c(b0.class);
        g0 g0Var = this.f359471d;
        String strNa = ((i2) b0Var).Na(g0Var.field_openImAppId, g0Var.field_openImDescWordingId);
        com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        Object[] objArr = new Object[17];
        objArr[0] = g0Var.field_username;
        objArr[1] = g0Var.field_nickname;
        objArr[2] = g0Var.field_openImAppId;
        objArr[3] = strNa;
        objArr[4] = Integer.valueOf(this.f359472e);
        objArr[5] = 0;
        objArr[6] = 0;
        objArr[7] = "";
        objArr[8] = g0Var.field_finderUsername;
        objArr[9] = Long.valueOf(System.currentTimeMillis());
        objArr[10] = Integer.valueOf(g0Var.field_kefuType);
        a aVar = this.f359473f;
        String str = aVar.f359456b;
        if (str == null) {
            str = "";
        }
        objArr[11] = str;
        objArr[12] = Integer.valueOf(aVar.f359455a);
        String str2 = aVar.f359457c;
        if (str2 == null) {
            str2 = "";
        }
        objArr[13] = str2;
        objArr[14] = Integer.valueOf(aVar.f359458d ? 1 : 2);
        String str3 = this.f359474g;
        objArr[15] = str3 != null ? str3 : "";
        objArr[16] = Integer.valueOf(aVar.f359459e ? 1 : 2);
        g0Var2.c(23393, objArr);
    }
}
