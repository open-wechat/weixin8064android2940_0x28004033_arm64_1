package si2;

import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import eo4.e;
import o32.g;
import oh5.n;
import rg0.j1;
import xp2.d;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a */
    public static final a f356514a = new a();

    public final boolean a() {
        if (!j1.a()) {
            StringBuilder sb6 = new StringBuilder("account not Ready!");
            boolean z16 = x8.f182599a;
            sb6.append(new c4());
            m2.s("Finder.EntrancePermission", sb6.toString(), null);
            return false;
        }
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((g) ((n) a20.D0).getValue()).p()).intValue();
        if (iIntValue != 0) {
            m2.j("Finder.EntrancePermission", "[hasFinderEntrancePermission] debugConfig=" + iIntValue, null);
            return iIntValue == 1;
        }
        int iB = ((com.tencent.mm.plugin.zero.a) ((e) j1.s(e.class))).b().b("FinderTimelineEntry", 100);
        boolean z17 = iB != 0;
        m2.j("Finder.EntrancePermission", "[hasFinderEntrancePermission] hasPermission=" + z17 + " serverConfig=" + iB + " isSpam=" + (d.f425846a.b("entrance") == 2), null);
        return z17;
    }
}
