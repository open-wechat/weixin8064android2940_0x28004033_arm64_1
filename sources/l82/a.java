package l82;

import b32.h;
import b32.s1;
import bv4.m;
import bv4.n0;
import com.tencent.mm.modelsimple.t;
import com.tencent.mm.plugin.appbrand.service.p5;
import com.tencent.mm.plugin.appbrand.service.v4;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffFinderLive;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import nt0.n8;
import q53.i;
import tb2.e;
import zd2.v0;
import zd2.x0;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a */
    public static final a f296591a = new a();

    /* renamed from: b */
    public static HandOff f296592b;

    public final boolean a() {
        v4 v4Var = (v4) n0.c(v4.class);
        if (v4Var == null) {
            return false;
        }
        t tVar = (t) v4Var;
        if (!n8.b().G()) {
            m2.j("MicroMsg.FinderLiveHandOffUtil", "not wxOnline", null);
            return false;
        }
        if (tVar.fa()) {
            return true;
        }
        Iterator it = ((ArrayList) tVar.da()).iterator();
        while (it.hasNext()) {
            p5 p5Var = (p5) it.next();
            int i16 = p5Var.f83563c;
            if (i16 == 15 || i16 == 14) {
                m2.j("MicroMsg.FinderLiveHandOffUtil", "online type:" + p5Var.f83561a + " version:" + p5Var.f83562b, null);
                if (i.f333335q >= (p5Var.f83563c == 15 ? 1661142272 : 318898176)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final void b(HandOff handOff) {
        String key = handOff != null ? handOff.getKey() : null;
        HandOff handOff2 = f296592b;
        if (o.b(key, handOff2 != null ? handOff2.getKey() : null)) {
            return;
        }
        HandOff handOff3 = f296592b;
        if (handOff3 != null) {
            m2.j("MicroMsg.FinderLiveHandOffUtil", "delete previous handoff: " + handOff3, null);
            ((mx2.i) n0.c(mx2.i.class)).O7(handOff3.getKey());
        }
        f296592b = null;
        m2.j("MicroMsg.FinderLiveHandOffUtil", "save currentHandOffKey " + ((String) null), null);
        r4.G().remove("FinderLiveHandOffUtil_current");
    }

    public final HandOff c(e eVar) {
        if (eVar == null) {
            m2.e("MicroMsg.FinderLiveHandOffUtil", "liveContext is null", null);
            return null;
        }
        s1 s1VarB = h.f11556a.b(((v0) eVar.a(v0.class)).f444185n);
        if (s1VarB == null) {
            m2.e("MicroMsg.FinderLiveHandOffUtil", "contact is null username: " + ((v0) eVar.a(v0.class)).f444185n, null);
            return null;
        }
        x0 x0Var = (x0) eVar.a(x0.class);
        m mVarC = n0.c(v20.e.class);
        o.f(mVarC, "getService(...)");
        String strG0 = s1VarB.G0();
        String avatarUrl = s1VarB.getAvatarUrl();
        String objectId = String.valueOf(x0Var.f444313m);
        String nonceId = x0Var.f444321u;
        String key = String.valueOf(x0Var.f444317q.getLong(0));
        o.g(objectId, "objectId");
        o.g(nonceId, "nonceId");
        o.g(key, "liveId");
        o.g(key, "key");
        return new HandOffFinderLive(strG0, avatarUrl, objectId, nonceId, key, 1, "", "", key);
    }
}
