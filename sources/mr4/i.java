package mr4;

import bv4.n0;
import com.tencent.mm.autogen.events.RedDotExposureEventEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.mq;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import lq1.v;

/* loaded from: classes9.dex */
public final class i extends d {

    /* renamed from: d, reason: collision with root package name */
    public final Set f306427d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f306428e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f306429f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i() {
        super(2);
        jr4.e[] eVarArr = jr4.e.f283253d;
        this.f306427d = new LinkedHashSet();
        this.f306429f = true;
    }

    @Override // mr4.d
    public void a(long j16, String redDotKey, Map map) {
        kotlin.jvm.internal.o.g(redDotKey, "redDotKey");
        kr4.e eVar = (kr4.e) ((LinkedHashMap) this.f306417b).get(redDotKey);
        if (eVar != null && eVar.f293781l) {
            eVar.f(j16, map);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(j16);
            sb6.append(' ');
            sb6.append(redDotKey);
            sb6.append(" on unexp  uuid ");
            Object obj = eVar.d().get("tips_uuid");
            if (obj == null) {
                obj = "";
            }
            sb6.append(obj);
            m2.j("MicroMsg.BaseRedDotLogic", sb6.toString(), null);
            c(b("red_dot_unexp"), eVar);
        }
        String strA = ir4.e.f272221a.a(redDotKey);
        if (strA != null) {
            m2.j("MicroMsg.FindMoreFriendTabRedDotLogic", "onRedDotUnExposure cur entry key = ".concat(strA), null);
            this.f306427d.remove(strA);
        }
    }

    public String b(String eventId) {
        kotlin.jvm.internal.o.g(eventId, "eventId");
        StringBuilder sb6 = new StringBuilder();
        String lowerCase = "FindMoreFriendsUI".toLowerCase(Locale.ROOT);
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        sb6.append(lowerCase);
        sb6.append('_');
        sb6.append(eventId);
        return sb6.toString();
    }

    public void c(String event, kr4.e eVar) {
        kotlin.jvm.internal.o.g(event, "event");
        Objects.toString(eVar);
        Map mapA = eVar != null ? eVar.a() : new LinkedHashMap();
        ir4.e eVar2 = ir4.e.f272221a;
        mapA.putAll(eVar2.j());
        StringBuilder sb6 = new StringBuilder();
        int i16 = this.f306416a;
        sb6.append(i16);
        sb6.append(" callRedDotEvent ");
        sb6.append(event);
        sb6.append(' ');
        m2.j("MicroMsg.FindMoreFriendTabRedDotLogic", sb6.toString(), null);
        RedDotExposureEventEvent redDotExposureEventEvent = new RedDotExposureEventEvent();
        mq mqVar = redDotExposureEventEvent.f52017g;
        mqVar.f213602a = i16;
        mqVar.f213603b = event;
        if (eVar != null) {
            String str = eVar.f293770a;
            mqVar.f213605d = str;
            mqVar.f213604c = eVar2.a(str);
            mqVar.f213606e = mapA;
        }
        redDotExposureEventEvent.e();
        ((kq1.a) ((v) n0.c(v.class))).lc(event, mapA, 32024);
    }
}
