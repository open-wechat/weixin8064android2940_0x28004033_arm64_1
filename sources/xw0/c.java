package xw0;

import android.media.AudioManager;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.AudioPlayerEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.o;
import ph5.n0;
import v93.h;
import xw0.c;

/* loaded from: classes8.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f427949a = new c();

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedHashMap f427950b = new LinkedHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f427951c = new LinkedHashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final byte[] f427952d = new byte[0];

    /* renamed from: e, reason: collision with root package name */
    public static int f427953e = -1;

    /* renamed from: f, reason: collision with root package name */
    public static final AudioManager f427954f;

    static {
        Object systemService = a3.f181960a.getSystemService("audio");
        o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        f427954f = (AudioManager) systemService;
        final b0 b0Var = b0.f50648d;
        new IListener<AudioPlayerEvent>(b0Var) { // from class: com.tencent.mm.msgsubscription.voice.MsgSubscriptionVoicePlayHelperMM$mAudioPlayerEventListener$1
            {
                this.__eventId = 1218151603;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                AudioPlayerEvent event = (AudioPlayerEvent) iEvent;
                o.g(event, "event");
                int i16 = event.f51336g.f212877a;
                if (i16 != 2 && i16 != 4 && i16 != 5) {
                    return false;
                }
                synchronized (c.f427952d) {
                    Long l16 = (Long) ((LinkedHashMap) c.f427951c).get(event.f51336g.f212879c);
                    yt0.c.b(event.f51336g.f212879c);
                    if (l16 != null) {
                        c.f427950b.remove(l16);
                    }
                    m2.j("MicroMsg.MsgSubscriptionVoicePlayer", "[player event] action[" + event.f51336g.f212877a + "]  id[" + l16 + ']', null);
                    LinkedHashMap linkedHashMap = c.f427950b;
                    if (linkedHashMap.entrySet().size() > 0) {
                        m2.j("MicroMsg.MsgSubscriptionVoicePlayer", "[player event] play next audio, waiting to play size[" + linkedHashMap.size() + ']', null);
                        Set setEntrySet = linkedHashMap.entrySet();
                        o.f(setEntrySet, "<get-entries>(...)");
                        Object objU = n0.U(setEntrySet);
                        o.f(objU, "first(...)");
                        Map.Entry entry = (Map.Entry) objU;
                        c cVar = c.f427949a;
                        Object value = entry.getValue();
                        o.f(value, "<get-value>(...)");
                        Object key = entry.getKey();
                        o.f(key, "<get-key>(...)");
                        cVar.a((String) value, ((Number) key).longValue());
                    } else {
                        int i17 = c.f427953e;
                        if (i17 != -1) {
                            c.f427954f.setStreamVolume(3, i17, 4);
                            c.f427953e = -1;
                        }
                    }
                }
                return false;
            }
        }.alive();
    }

    public final void a(String str, long j16) {
        m2.j("MicroMsg.MsgSubscriptionVoicePlayer", "[innerPlay] id[" + j16 + "]  url[" + str + ']', null);
        yt0.b bVar = new yt0.b();
        StringBuilder sb6 = new StringBuilder("");
        sb6.append(f427949a.hashCode());
        String strA = yt0.c.a(sb6.toString(), h.a());
        Long lValueOf = Long.valueOf(j16);
        Map map = f427951c;
        o.d(strA);
        map.put(strA, lValueOf);
        bVar.f439313a = strA;
        bVar.f439314b = str;
        bVar.f439319g = true;
        AudioManager audioManager = f427954f;
        int streamMaxVolume = audioManager.getStreamMaxVolume(3);
        int streamVolume = audioManager.getStreamVolume(3);
        if ((streamVolume * 1.0f) / streamMaxVolume < 0.4d) {
            if (f427953e == -1) {
                f427953e = streamVolume;
            }
            audioManager.setStreamVolume(3, (int) (streamMaxVolume * 0.4d), 5);
        }
        yt0.c.g(bVar);
    }
}
