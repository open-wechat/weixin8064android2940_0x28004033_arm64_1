package v52;

import android.os.SystemClock;
import com.tencent.mm.storage.i8;
import java.util.HashSet;
import wq4.rc2;

/* loaded from: classes7.dex */
public final class a2 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ b2 f378399a;

    /* renamed from: b */
    public final /* synthetic */ long f378400b;

    /* renamed from: c */
    public final /* synthetic */ String f378401c;

    public a2(b2 b2Var, long j16, String str) {
        this.f378399a = b2Var;
        this.f378400b = j16;
        this.f378401c = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        i8 i8Var;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        b2 b2Var = this.f378399a;
        HashSet hashSet = b2Var.f378419o;
        long j16 = this.f378400b;
        hashSet.remove(Long.valueOf(j16));
        rc2 rc2Var = (rc2) fVar.f66523d;
        String str = this.f378401c;
        if (rc2Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderLiveNotifyGetMoreLiveService", "cgiGetMoreLive: resp is null, source=" + str + ", feedId=" + ah0.v.t(j16), null);
        } else if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            b2Var.f378418n.put(Long.valueOf(j16), new oh5.l(rc2Var, Long.valueOf(SystemClock.elapsedRealtime() + (rc2Var.getInteger(5) * 1000))));
            if (!rc2Var.getBoolean(12)) {
                b2Var.f378412e = 0;
            }
            if (b2Var.f378411d && (i8Var = (i8) b2Var.f378415h.get(Long.valueOf(j16))) != null) {
                ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().e0(new s53.d0(i8Var.V0(), "update", i8Var, 0));
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotifyGetMoreLiveService", "cgiGetMoreLive: cgi success, source=" + str + ", feedId=" + ah0.v.t(j16) + ", hasEnterServiceNotify=" + b2Var.f378411d + ", req_interval=" + rc2Var.getInteger(5) + ", is_enable=" + rc2Var.getBoolean(12), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("FinderLiveNotifyGetMoreLiveService", "cgiGetMoreLive: cgi fail, source=" + str + ", feedId=" + ah0.v.t(j16) + ", errType=" + fVar.f66520a + ", errCode=" + fVar.f66521b, null);
        }
        return oh5.f0.f319900a;
    }
}
