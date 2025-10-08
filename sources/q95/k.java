package q95;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.plugin.voipmp.platform.f0;
import com.tencent.mm.plugin.voipmp.platform.m0;
import com.tencent.mm.sdk.platformtools.m2;
import de4.v;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import q95.f;
import q95.g;
import q95.h;
import q95.i;
import q95.j;

/* loaded from: classes13.dex */
public final class k extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final k f334021d = new k();

    public k() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        return new BroadcastReceiver() { // from class: com.tencent.mm.voipmp.v2.sensor.VoIPMPSystemStatusController$screenStateReceiver$2$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                o.g(intent, "intent");
                String action = intent.getAction();
                if (action != null) {
                    int iHashCode = action.hashCode();
                    if (iHashCode != -2128145023) {
                        if (iHashCode != -1454123155) {
                            if (iHashCode == 823795052 && action.equals("android.intent.action.USER_PRESENT")) {
                                m0.f167281b.a(v.SCREEN_STATE_USER_PRESENT, j.f334020a);
                                return;
                            }
                        } else if (action.equals("android.intent.action.SCREEN_ON")) {
                            f0.f167272b.v(true, f.f334016a);
                            m0.f167281b.a(v.SCREEN_STATE_SCREEN_ON, g.f334017a);
                            return;
                        }
                    } else if (action.equals("android.intent.action.SCREEN_OFF")) {
                        f0.f167272b.v(false, h.f334018a);
                        m0.f167281b.a(v.SCREEN_STATE_SCREEN_OFF, i.f334019a);
                        return;
                    }
                }
                m2.j("MicroMsg.VoIPMPSystemStatusController", "onReceive: " + intent.getAction(), null);
            }
        };
    }
}
