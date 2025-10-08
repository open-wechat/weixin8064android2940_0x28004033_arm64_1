package js4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.autogen.events.VoipCallEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;

/* loaded from: classes11.dex */
public class f extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f284039a;

    public f(e eVar) {
        this.f284039a = eVar;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean z16;
        if (intent.getAction().equalsIgnoreCase("android.intent.action.SCREEN_OFF")) {
            e eVar = this.f284039a;
            eVar.getClass();
            VoipCallEvent voipCallEvent = new VoipCallEvent();
            voipCallEvent.e();
            if (voipCallEvent.f52282g.f214138a) {
                return;
            }
            Boolean bool = Boolean.TRUE;
            Boolean bool2 = e.f284033l;
            m2.j("MicroMsg.MMDensityManager", "isOpenHuaWeiSpecial360 change killSelfAndCallUp now:%s, original:%s", bool, Boolean.valueOf(bool2.booleanValue()));
            Boolean bool3 = Boolean.FALSE;
            Boolean bool4 = e.f284032k;
            m2.j("MicroMsg.MMDensityManager", "nowisOpenHuaWeiSpecialAll change killSelfAndCallUp now:%s, original:%s", bool3, Boolean.valueOf(bool4.booleanValue()));
            boolean zBooleanValue = bool2.booleanValue();
            boolean z17 = false;
            if (true != zBooleanValue || bool4.booleanValue()) {
                e.a(eVar, "densityChange");
                return;
            }
            int i16 = r4.H(a3.e()).getInt("screenResolution_density_dpi_new", 0);
            oj.t();
            int i17 = oj.t().densityDpi;
            if (i16 == 0) {
                r4.H(a3.e()).putInt("screenResolution_density_dpi_new", i17);
            }
            m2.j("MicroMsg.MMDensityManager", "dancy densityChangeNew, mDensityDpi:%s,  mCurrentDensityDpi:%s", Integer.valueOf(i16), Integer.valueOf(i17));
            if (i16 == 0 || i16 == i17) {
                z16 = false;
            } else {
                r4.H(a3.e()).putInt("screenResolution_density_dpi_new", i17);
                z16 = true;
            }
            if (z16) {
                try {
                    if (x8.O(qy1.d.g().j("clicfg_android_density_check_kill_enable", "1", false, true), 1) > 0) {
                        z17 = true;
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.MMDensityManager", e16, "isOpenKillSelf", new Object[0]);
                }
                if (z17) {
                    m2.j("MicroMsg.MMDensityManager", "killSelfAndCallUp ", null);
                    e.a(eVar, "densityChange");
                }
            }
        }
    }
}
