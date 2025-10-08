package ti1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

@cv4.b
/* loaded from: classes6.dex */
public class m1 extends bv4.w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        boolean z16 = false;
        int i16 = v55.c1.f378898a.i(v55.y.RepairerConfig_Global_EnableNotificationSoundToolFix_Int, 0);
        boolean z17 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_notification_sound_pool_fix, 0) == 1;
        if (i16 == 0) {
            z16 = z17;
        } else if (i16 == 1) {
            z16 = true;
        }
        m2.j("MicroMsg.PluginBigBallOfMud", "enableNotificationSoundPoolFix:%s, repairerConfig:%s", Boolean.valueOf(z17), Integer.valueOf(i16));
        m2.j("MicroMsg.Notification.Tool.Sound", "setUseFixedSoundTool:%s", Boolean.valueOf(z16));
        ql.n.f337878c = z16;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        a3.q();
    }
}
