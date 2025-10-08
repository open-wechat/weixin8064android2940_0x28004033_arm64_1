package j14;

import android.os.Process;
import com.tencent.mm.autogen.events.OnSoterInitializedEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.cn;
import e65.q;
import e65.u;
import i14.n;
import i14.z;

/* loaded from: classes10.dex */
public abstract class h {

    /* renamed from: a */
    public static boolean f276068a;

    /* renamed from: b */
    public static int f276069b;

    /* renamed from: c */
    public static final hd5.k f276070c = new e();

    public static void a(boolean z16, boolean z17, z zVar) {
        m2.j("MicroMsg.SoterInitManager", "isNeedPrepareAsk: %b, isNeedSaveDeviceInfo: %b", Boolean.valueOf(z16), Boolean.valueOf(z17));
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            hd5.j.f260721r = Process.myUid();
            hd5.k kVar = f276070c;
            dd5.a.f210294b = kVar;
            hd5.b bVar = dd5.a.f210295c;
            if (bVar == null) {
                gd5.h.b("Soter.SoterCore", "soter: setTrebleServiceListener IMPL is null, not support soter", new Object[0]);
            } else {
                bVar.r(kVar);
            }
            q qVar = (q) ((q) u.f(Boolean.valueOf(z16), Boolean.valueOf(z17))).l(new b()).l(new k()).l(new j()).l(new l());
            qVar.p(new g(zVar));
            qVar.b(new f(jCurrentTimeMillis, zVar));
        } catch (Exception e16) {
            m2.n("MicroMsg.SoterInitManager", e16, "exception when init soter: %s", e16.getMessage());
            n.c(4, 1001, 1L);
            if (zVar != null) {
                zVar.e(-1, "system error");
            }
            b(-1, "system error");
        }
    }

    public static void b(int i16, String str) {
        OnSoterInitializedEvent onSoterInitializedEvent = new OnSoterInitializedEvent();
        cn cnVar = onSoterInitializedEvent.f51929g;
        cnVar.f212504a = i16;
        cnVar.f212505b = str;
        onSoterInitializedEvent.e();
    }
}
