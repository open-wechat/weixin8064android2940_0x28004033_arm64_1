package w85;

import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.ShortcutVoipControllerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.voipmp.v2.extension.VoIPMPQuickAcceptExtension$mShortcutVoipControllerListener$1;
import de4.n;
import de4.t;
import dl.mu;
import fd4.f;
import kotlin.jvm.internal.o;
import w85.c;

/* loaded from: classes13.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public t f389859a = t.MP_ROOM_TYPE_VOICE;

    /* renamed from: b, reason: collision with root package name */
    public n f389860b;

    /* renamed from: c, reason: collision with root package name */
    public final VoIPMPQuickAcceptExtension$mShortcutVoipControllerListener$1 f389861c;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.voipmp.v2.extension.VoIPMPQuickAcceptExtension$mShortcutVoipControllerListener$1] */
    public c() {
        final b0 b0Var = b0.f50648d;
        this.f389861c = new IListener<ShortcutVoipControllerEvent>(b0Var) { // from class: com.tencent.mm.voipmp.v2.extension.VoIPMPQuickAcceptExtension$mShortcutVoipControllerListener$1
            {
                this.__eventId = 635809864;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ShortcutVoipControllerEvent event = (ShortcutVoipControllerEvent) iEvent;
                o.g(event, "event");
                StringBuilder sb6 = new StringBuilder("shortcutVoipControllerListener callback ");
                mu muVar = event.f52120g;
                sb6.append(muVar.f213615a);
                m2.j("MicroMsg.VoIPMPQuickAccept", sb6.toString(), null);
                int i16 = muVar.f213615a;
                c cVar = this.f200429d;
                if (i16 == 1) {
                    if (cVar.f389859a == t.MP_ROOM_TYPE_VIDEO) {
                        m2.j("MicroMsg.VoIPMPQuickAccept", "video mode not allow ti response accept", null);
                        return false;
                    }
                    if (f.f227962f) {
                        ((s95.o) n0.c(s95.o.class)).Lg();
                        return false;
                    }
                    m2.j("MicroMsg.VoIPMPQuickAccept", "current has not broadcast coming message,not allow to response accept", null);
                    return false;
                }
                if (i16 != 2) {
                    return false;
                }
                m2.j("MicroMsg.VoIPMPQuickAccept", "shortcutVoipControllerListener callback " + muVar.f213615a, null);
                if (cVar.f389860b != n.MAIN_UI_INVITED) {
                    ((s95.o) n0.c(s95.o.class)).U9();
                    return false;
                }
                if (f.f227962f) {
                    ((s95.o) n0.c(s95.o.class)).U9();
                    return false;
                }
                m2.j("MicroMsg.VoIPMPQuickAccept", "current has not broadcast coming message,not allow to response reject", null);
                return false;
            }
        };
    }

    public final void a(n state) {
        o.g(state, "state");
        this.f389860b = state;
        n nVar = n.MAIN_UI_INVITING;
        VoIPMPQuickAcceptExtension$mShortcutVoipControllerListener$1 voIPMPQuickAcceptExtension$mShortcutVoipControllerListener$1 = this.f389861c;
        if (state == nVar || state == n.MAIN_UI_INVITED) {
            voIPMPQuickAcceptExtension$mShortcutVoipControllerListener$1.alive();
        } else if (state == n.MAIN_UI_CALL_END) {
            voIPMPQuickAcceptExtension$mShortcutVoipControllerListener$1.dead();
        }
    }
}
