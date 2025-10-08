package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI;

/* loaded from: classes6.dex */
public class r5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f292425d;

    public r5(CleanNewUI cleanNewUI, long j16) {
        this.f292425d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        long jP;
        int i16;
        int i17;
        String strM = rg0.j1.u().m();
        if (strM == null) {
            strM = "null";
        }
        String str = strM;
        try {
            jP = com.tencent.mm.sdk.platformtools.r4.G().p("other_storage_other_account_" + rg0.j1.b().j(), -1L);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CleanNewUI", "get other_storage_other_account failed : " + th6.getMessage(), null);
            jP = 0L;
        }
        long j16 = com.tencent.mm.sdk.platformtools.r4.G().getLong("extreme_storage_wechat_total", -1L);
        long j17 = this.f292425d;
        long j18 = jP >= 0 ? j17 - jP : j17;
        if (j16 != -1) {
            float f16 = j16;
            i16 = (int) ((j17 / f16) * 100.0f);
            i17 = (int) ((j18 / f16) * 100.0f);
        } else {
            i16 = -1;
            i17 = -1;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(25984, 50, "updateOtherRoot", "", "", Long.valueOf(j18), Long.valueOf(j17), str, 0, 0, 0, Long.valueOf(jP), Long.valueOf(j16), Integer.valueOf(i16), Integer.valueOf(i17));
    }
}
