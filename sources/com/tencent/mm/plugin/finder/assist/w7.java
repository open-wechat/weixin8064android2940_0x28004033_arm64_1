package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import com.tencent.mm.plugin.finder.storage.a20;

/* loaded from: classes6.dex */
public final class w7 {

    /* renamed from: a */
    public static final w7 f97164a = new w7();

    public boolean a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        q12.b bVarT = k12.a.T(k12.b.f285577e, np2.c.e(context), false, 2, null);
        return ((bVarT != null ? bVarT.field_extFlag : 0) & 262144) != 0;
    }

    public boolean b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        bv4.m mVarC = bv4.n0.c(l00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        int iW4 = l00.e.W4((l00.e) mVarC, context, null, 2, null);
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        a20 a20Var = a20.f118939a;
        int iIntValue = ((Number) ((o32.g) ((oh5.n) a20.F0).getValue()).p()).intValue();
        if (iIntValue == 1) {
            zIsTeenMode = true;
        } else if (iIntValue == 2) {
            iW4 = 1;
        } else if (iIntValue == 3) {
            iW4 = 4;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSwitchApi", "showFinderEntryAtWxMe teenMode:" + zIsTeenMode + ", state:" + iW4, null);
        if (zIsTeenMode) {
            return false;
        }
        ((kz.a) ((lz.h) bv4.n0.c(lz.h.class))).da("finder");
        boolean z16 = np2.c.e(context).length() > 0;
        if (((Number) ((o32.g) ((oh5.n) a20.G0).getValue()).p()).intValue() == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSwitchApi", "ME_FINDER_ENTRY_INDEPENDENCE_SWITCH hasCreatedIdentity:" + z16, null);
            return z16;
        }
        if (iW4 == 1 || iW4 == 4 || iW4 == 5) {
            return false;
        }
        int iIntValue2 = ((Number) ((o32.g) ((oh5.n) a20.M0).getValue()).p()).intValue();
        boolean z17 = ((Number) ((o32.g) ((oh5.n) a20.H0).getValue()).p()).intValue() == 1;
        boolean z18 = ((Number) ((o32.g) ((oh5.n) a20.I0).getValue()).p()).intValue() == 1;
        boolean z19 = ((Number) ((o32.g) ((oh5.n) a20.J0).getValue()).p()).intValue() == 1;
        boolean zA = a(context);
        boolean z26 = (nt0.w1.k() & 34359738368L) != 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSwitchApi", "[showFinderEntryAtWxMe] enable:" + iIntValue2 + ", switchA:" + z17 + ", switchB:" + z18 + ", switchC:" + z19 + ", showFinderAtWxProfile:" + zA + " hasCreatedIdentity:" + z16 + " isCloseInFindMorePage:" + z26, null);
        if (iIntValue2 != 0) {
            return iIntValue2 == 1 && z16 && !z26;
        }
        if (z17) {
            return true;
        }
        return z18 && z19 && zA;
    }

    public boolean c() {
        boolean zIe = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie();
        a20 a20Var = a20.f118939a;
        boolean z16 = ((Number) ((o32.g) ((oh5.n) a20.J0).getValue()).p()).intValue() == 1;
        q12.b bVarV2 = k12.a.v2(k12.b.f285577e, false, 1, null);
        boolean zE0 = bVarV2 != null ? bVarV2.E0() : false;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderSwitchApi", "showFinderEntrySetting hasFinderAccount" + zIe + ", switch:" + z16 + ", accountLimited: " + zE0, null);
        return zIe && z16 && !zE0;
    }
}
