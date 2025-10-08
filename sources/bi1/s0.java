package bi1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import nt0.w1;
import pa0.z2;
import rg0.j1;
import vj.q8;

/* loaded from: classes9.dex */
public final class s0 {

    /* renamed from: a */
    public static final s0 f16295a;

    /* renamed from: b */
    public static r4 f16296b;

    /* renamed from: c */
    public static boolean f16297c;

    /* renamed from: d */
    public static boolean f16298d;

    static {
        s0 s0Var = new s0();
        f16295a = s0Var;
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            boolean zA = j1.a();
            if (zA && f16296b == null) {
                f16296b = r4.H(w1.s() + "_audio_panel_mmkv");
            }
            s0Var.a();
            m2.j("MicroMsg.AudioPanelTaskBarLogicHelper", "initMMKV %s, mmkv: %s, cost: %s", Boolean.valueOf(zA), f16296b, Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        } catch (Exception e16) {
            m2.n("MicroMsg.AudioPanelTaskBarLogicHelper", e16, "checkInitMMKV exception", new Object[0]);
        }
    }

    public final void a() {
        r4 r4Var = f16296b;
        f16297c = r4Var != null ? r4Var.getBoolean("key_clear_data_flag", false) : false;
        b();
        m2.j("MicroMsg.AudioPanelTaskBarLogicHelper", "initDataFromLocal clearDataFlag: " + f16297c + ", showAudioTaskBar: " + f16298d, null);
    }

    public final void b() {
        if (f0.f16256a.a() && kotlin.jvm.internal.o.b(((z2) ((q8) bv4.n0.c(q8.class))).Ia(), Boolean.FALSE)) {
            m2.j("MicroMsg.AudioPanelTaskBarConfig", "canShowAudioPanel enableRecommend but user close, then not show", null);
        } else {
            int iIntValue = ((Number) ((oh5.n) f0.f16257b).getValue()).intValue();
            z = iIntValue == 0 || iIntValue == 1;
            m2.j("MicroMsg.AudioPanelTaskBarConfig", "canShowAudioPanel config: " + iIntValue + ", ret: " + z, null);
        }
        f16298d = z;
        m2.j("MicroMsg.AudioPanelTaskBarLogicHelper", "updateShowAudioTaskBarConfig expt: " + z, null);
    }
}
