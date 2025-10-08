package r82;

import android.os.Bundle;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import java.util.List;
import md2.k4;
import qb2.w6;
import wq4.sq1;
import wq4.th1;
import yc2.q3;
import zd2.d4;

/* loaded from: classes3.dex */
public final class r extends d72.b {

    /* renamed from: m, reason: collision with root package name */
    public String f343297m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
    }

    public final void N3(ld2.g1 g1Var) {
        th1 th1Var;
        th1 th1Var2;
        FinderContact finderContact;
        int i16;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVGiftController", "performKTVGiftAnim", null);
        if (g1Var != null && ((zd2.x0) business(zd2.x0.class)).N3() && kotlin.jvm.internal.o.b(g1Var.f297640r, this.f343297m) && (th1Var = (th1) g1Var.f297629d.getCustom(13)) != null) {
            int i17 = 0;
            FinderContact finderContact2 = (FinderContact) th1Var.getCustom(0);
            if (finderContact2 == null) {
                return;
            }
            z52.h hVarE = w6.f335063a.e(g1Var.f297640r);
            String strV0 = hVarE != null ? hVarE.V0() : null;
            if (k4.f304092a.k2(finderContact2.getUsername())) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveKTVGiftController", "performKTVGiftAnim: myself", null);
                return;
            }
            String str = g1Var.f297641s;
            sq1 sq1VarD3 = ((ae2.g) business(ae2.g.class)).D3();
            if (sq1VarD3 == null || (th1Var2 = sq1VarD3.f410097i) == null || (finderContact = (FinderContact) th1Var2.getCustom(0)) == null || !kotlin.jvm.internal.o.b(finderContact.getUsername(), str)) {
                return;
            }
            if (!kotlin.jvm.internal.o.b(((d4) business(d4.class)).M3().f422721c, finderContact2.getUsername())) {
                List listL3 = ((d4) business(d4.class)).L3();
                kotlin.jvm.internal.o.f(listL3, "<get-allLinkMicUserList>(...)");
                synchronized (listL3) {
                    Iterator it = listL3.iterator();
                    i16 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i16 = -1;
                            break;
                        } else if (kotlin.jvm.internal.o.b(((xd2.p) it.next()).f422721c, finderContact2.getUsername())) {
                            break;
                        } else {
                            i16++;
                        }
                    }
                }
                if (i16 >= 0 && i16 < 4) {
                    i17 = 1;
                }
                i17 = i17 != 0 ? i16 + 1 : i16;
            }
            Bundle bundle = new Bundle();
            bundle.putString("to_user_contact", str);
            bundle.putInt("from_user_index", i17);
            bundle.putString("gift_thumb_url", strV0);
            L3(aj0.b.U, bundle);
        }
    }

    public final void O3(int i16, int i17, String giftId) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        q3 q3Var = q3.I2;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.o("condition_id", i17);
        gVar.h("gift_id", giftId);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void P3(int i16, String giftId, int i17) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        q3 q3Var = q3.K2;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.h("gift_id", giftId);
        if (i16 == 2) {
            gVar.o("gift_count", i17);
        }
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }

    public final void Q3(int i16, String giftId) {
        kotlin.jvm.internal.o.g(giftId, "giftId");
        bv4.m mVarC = bv4.n0.c(yc2.p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        yc2.p0 p0Var = (yc2.p0) mVarC;
        q3 q3Var = q3.J2;
        lf0.g gVar = new lf0.g();
        gVar.o("type", i16);
        gVar.h("gift_id", giftId);
        yc2.p0.Ma(p0Var, q3Var, gVar.toString(), 0L, null, null, null, null, null, 252, null);
    }
}
