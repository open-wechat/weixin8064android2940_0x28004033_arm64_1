package x01;

import android.content.Intent;
import android.content.IntentFilter;
import android.media.AudioManager;
import bv4.n0;
import com.tencent.mm.pointers.PFloat;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import jt.o0;
import rd5.t0;

/* loaded from: classes13.dex */
public abstract class a {
    public static boolean a(PFloat pFloat) {
        Intent intentRegisterReceiver = a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            m2.s("MicroMsg.AiDeviceData", "get battery charge intent is null", null);
            return false;
        }
        int intExtra = intentRegisterReceiver.getIntExtra("status", -1);
        boolean z16 = intExtra == 2 || intExtra == 5;
        int intExtra2 = intentRegisterReceiver.getIntExtra(oa.b.LEVEL, -1);
        int intExtra3 = intentRegisterReceiver.getIntExtra("scale", -1);
        if (intExtra2 >= 0 && intExtra3 > 0) {
            pFloat.value = (intExtra2 * 1.0f) / (intExtra3 * 1.0f);
        }
        m2.j("MicroMsg.AiDeviceData", "get battery charge and level charging[%b] level[%f]", Boolean.valueOf(z16), Float.valueOf(pFloat.value));
        return z16;
    }

    public static int b() {
        Intent intentRegisterReceiver = a3.f181960a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver == null) {
            m2.s("MicroMsg.AiDeviceData", "get battery charge intent is null", null);
            return -1;
        }
        int intExtra = intentRegisterReceiver.getIntExtra(oa.b.LEVEL, -1);
        int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
        if (intExtra < 0 || intExtra2 <= 0) {
            return -1;
        }
        return (int) (((intExtra * 1.0f) / (intExtra2 * 1.0f)) * 100.0f);
    }

    public static int c() {
        boolean zIsWiredHeadsetOn;
        mf1.h hVar = (mf1.h) ((ht.a) ((o0) n0.c(o0.class))).aa();
        if (hVar.d()) {
            ef1.o oVar = ef1.e.f220820e.a().f220822a;
            Boolean bool = oVar.f220839e;
            if (bool != null) {
                bool.booleanValue();
                ((t0) t0.f344539d).h(new ef1.k(oVar), oVar.f220835a);
                zIsWiredHeadsetOn = bool.booleanValue();
            } else {
                AudioManager audioManager = oVar.f220841g;
                kotlin.jvm.internal.o.g(audioManager, "audioManager");
                boolean zIsWiredHeadsetOn2 = audioManager.isWiredHeadsetOn();
                oVar.f220839e = Boolean.valueOf(zIsWiredHeadsetOn2);
                zIsWiredHeadsetOn = zIsWiredHeadsetOn2;
            }
        } else {
            zIsWiredHeadsetOn = hVar.c().isWiredHeadsetOn();
        }
        int i16 = zIsWiredHeadsetOn ? 3 : hVar.i() ? 4 : hVar.m() ? 1 : 2;
        m2.j("MicroMsg.AiDeviceData", "get current audio mode [%d]", Integer.valueOf(i16));
        return i16;
    }
}
