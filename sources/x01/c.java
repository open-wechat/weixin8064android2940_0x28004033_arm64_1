package x01;

import com.tencent.mm.autogen.events.FindMoreFriendEntryRedDotEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.na;
import java.util.HashMap;
import nt0.kc;

/* loaded from: classes9.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ FindMoreFriendEntryRedDotEvent f419118d;

    /* renamed from: e */
    public final /* synthetic */ f f419119e;

    public c(f fVar, FindMoreFriendEntryRedDotEvent findMoreFriendEntryRedDotEvent) {
        this.f419119e = fVar;
        this.f419118d = findMoreFriendEntryRedDotEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVarValueOf;
        FindMoreFriendEntryRedDotEvent findMoreFriendEntryRedDotEvent = this.f419118d;
        if (findMoreFriendEntryRedDotEvent != null) {
            na naVar = findMoreFriendEntryRedDotEvent.f51603g;
            m2.j("MicroMsg.AiRedDotData", "note entry red dot [%s] entry [%b]", naVar.f213655a, Boolean.valueOf(naVar.f213656b));
            synchronized (this.f419119e.f419125e) {
                HashMap map = this.f419119e.f419125e;
                na naVar2 = this.f419118d.f51603g;
                map.put(naVar2.f213655a, Integer.valueOf(naVar2.f213656b ? 1 : 0));
            }
        }
        na naVar3 = this.f419118d.f51603g;
        if (naVar3.f213656b) {
            try {
                eVarValueOf = e.valueOf(naVar3.f213655a);
            } catch (IllegalArgumentException unused) {
            }
            if (eVarValueOf == null) {
                eVarValueOf = null;
            }
            if (eVarValueOf != null) {
                int iOrdinal = eVarValueOf.ordinal();
                if (iOrdinal == 1) {
                    b.a().getClass();
                    a11.b bVarAa = a11.b.aa();
                    bVarAa.requireAccountInitialized();
                    bVarAa.f426d.c("last_expose_near_reddot_ms", kc.c());
                    return;
                }
                if (iOrdinal == 13) {
                    b.a().getClass();
                    a11.b bVarAa2 = a11.b.aa();
                    bVarAa2.requireAccountInitialized();
                    bVarAa2.f426d.c("last_expose_finder_reddot_ms", kc.c());
                    return;
                }
                if (iOrdinal != 14) {
                    return;
                }
                b.a().getClass();
                a11.b bVarAa3 = a11.b.aa();
                bVarAa3.requireAccountInitialized();
                bVarAa3.f426d.c("last_expose_finder_live_reddot_ms", kc.c());
            }
        }
    }
}
