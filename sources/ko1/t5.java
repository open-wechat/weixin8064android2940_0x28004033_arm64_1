package ko1;

import com.tencent.mm.plugin.clean.ui.fileindexui.CleanNewUI;
import org.json.JSONException;

/* loaded from: classes10.dex */
public class t5 implements io1.o {

    /* renamed from: a */
    public long f292463a;

    /* renamed from: b */
    public final /* synthetic */ s5 f292464b;

    /* renamed from: c */
    public final /* synthetic */ long f292465c;

    /* renamed from: d */
    public final /* synthetic */ CleanNewUI f292466d;

    public t5(CleanNewUI cleanNewUI, s5 s5Var, long j16) {
        this.f292466d = cleanNewUI;
        this.f292464b = s5Var;
        this.f292465c = j16;
    }

    @Override // io1.o
    public void a(final int i16, final long j16) {
        if (i16 == 1) {
            this.f292464b.f292446d = true;
            long j17 = this.f292466d.I.f263676c;
            long j18 = io1.g1.f271522h;
            if (j18 != 0) {
                long jAbs = Math.abs(j17 - j18) / j18;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ReportStorageDetailedTask", "setWechatSize, lastWeChatSize = " + j18 + ", newSize = " + j17 + ", ratio = " + jAbs, null);
                if (jAbs > 0.1d) {
                    com.tencent.mm.sdk.platformtools.r4.G().y("ReportStorageDetailedTask_Time", 0L);
                }
                io1.g1.f271522h = j17;
            }
        } else if (i16 == 4) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FIRST_TIME_LOADING_DONE_BOOLEAN, Boolean.TRUE);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanNewUI", "Load stage done [%d]: %d", Integer.valueOf(i16), Long.valueOf(j16));
        rd5.u0 u0Var = rd5.t0.f344539d;
        final long j19 = this.f292465c;
        ((rd5.t0) u0Var).B(new Runnable() { // from class: ko1.t5$$a
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                t5 t5Var = this.f292467d;
                CleanNewUI cleanNewUI = t5Var.f292466d;
                int i17 = i16;
                long j26 = j16;
                switch (i17) {
                    case 1:
                        String str = CleanNewUI.R;
                        cleanNewUI.R6(j26);
                        break;
                    case 2:
                        long j27 = t5Var.f292463a;
                        String str2 = CleanNewUI.R;
                        cleanNewUI.N6(j26, j27);
                        break;
                    case 3:
                        t5Var.f292463a = j26;
                        break;
                    case 4:
                        String str3 = CleanNewUI.R;
                        cleanNewUI.P6(j26);
                        break;
                    case 5:
                        String str4 = CleanNewUI.R;
                        cleanNewUI.Q6(j26);
                        break;
                    case 6:
                        String str5 = CleanNewUI.R;
                        cleanNewUI.O6(j19);
                        break;
                }
            }
        });
    }

    @Override // io1.o
    public void b(int i16, int i17, int i18) {
        this.f292466d.G.b(2, i17, i18);
    }

    @Override // io1.o
    public void onCancelled() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CleanNewUI", "Load cancelled", null);
    }
}
