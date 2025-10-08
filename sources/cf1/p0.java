package cf1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.h6;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z5;

@cv4.b
/* loaded from: classes6.dex */
public class p0 extends bv4.w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        long jBa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_playsound_rate_control_time, -1L);
        long jBa2 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_playsound_evict_rate_control_time, -1L);
        boolean zNa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_playsound_rate_control_enable, true);
        h6 h6Var = h6.f182120a;
        m2.j("MicroMsg.PlaySoundNew", "setRateControlParam enable:" + zNa + ", rateControl:" + jBa + ", evictRateControl:" + jBa2, null);
        h6.f182124e = zNa;
        if (jBa > 0 && jBa2 > 0) {
            h6.f182122c = jBa;
            h6.f182123d = jBa2;
            m2.j("MicroMsg.PlaySoundNew", "setRateControlParam " + jBa + ' ' + jBa2, null);
        }
        z5.f182646a = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_playsound_notification_mute_check_enable, true);
    }
}
