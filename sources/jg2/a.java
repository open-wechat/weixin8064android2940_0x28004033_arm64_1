package jg2;

import bv4.n0;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import wq4.nk2;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a */
    public static final a f279819a = new a();

    public final int a(int i16, int i17) {
        ra raVarI0 = ((w6) n0.c(w6.class)).ke().I0("FinderLiveEntrance");
        if (raVarI0 != null && raVarI0.P0("FinderLiveEntrance") != null && raVarI0.field_ctrInfo.f404135e == 16) {
            nk2 nk2VarS = ((w6) n0.c(w6.class)).ke().S("NearbyLiveTab");
            i17 = nk2VarS != null ? nk2VarS.getInteger(12) : 0;
        }
        if (i17 == 0) {
            i17 = vf2.n0.f381356a.c(i16);
            m2.j("FinderLiveSquareConfig", "getTargetLiveTabId use last cache targetTabId=" + i17 + " commentScene=" + i16, null);
        }
        if (i17 != 0) {
            return i17;
        }
        m2.j("FinderLiveSquareConfig", "getTargetLiveTabId use default targetTabId=88890", null);
        return 88890;
    }
}
