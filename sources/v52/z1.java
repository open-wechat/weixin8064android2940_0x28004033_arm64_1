package v52;

import android.os.SystemClock;
import com.tencent.mm.storage.i8;
import java.util.HashMap;
import wq4.sc2;

/* loaded from: classes7.dex */
public final class z1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f378766d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f378767e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f378768f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ sc2 f378769g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z1(b2 b2Var, long j16, int i16, sc2 sc2Var) {
        super(0);
        this.f378766d = b2Var;
        this.f378767e = j16;
        this.f378768f = i16;
        this.f378769g = sc2Var;
    }

    @Override // di5.a
    public Object invoke() {
        b2 b2Var = this.f378766d;
        HashMap map = b2Var.f378416i;
        long j16 = this.f378767e;
        map.put(Long.valueOf(j16), Long.valueOf(SystemClock.elapsedRealtime() + (this.f378768f * 1000)));
        sc2 sc2Var = this.f378769g;
        if (sc2Var != null) {
            b2Var.f378417m.put(Long.valueOf(j16), sc2Var);
            if (b2Var.f378413f != sc2Var.getInteger(2)) {
                if (b2Var.f378413f == 0) {
                    b2Var.f378412e = sc2Var.getInteger(2);
                }
                b2Var.f378413f = sc2Var.getInteger(2);
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveNotifyGetMoreLiveService", "addLiveInfoCache: update recommend max cnt = " + b2Var.f378413f, null);
            }
        }
        i8 i8Var = (i8) b2Var.f378415h.get(Long.valueOf(j16));
        if (i8Var != null) {
            ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).Ka().e0(new s53.d0(i8Var.V0(), "update", i8Var, 0));
        }
        b2Var.da("addLiveInfoCache");
        return oh5.f0.f319900a;
    }
}
