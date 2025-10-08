package ux;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.repairer.config.ecs.RepairerConfigEcsHardcodeChattingGiftJump;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.o3;
import gf5.l6;
import gf5.m6;
import gf5.x5;
import java.util.LinkedList;
import r53.i3;

@cv4.b
/* loaded from: classes7.dex */
public final class d1 extends bv4.w implements ox.x1 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f376532d = oh5.h.a(a1.f376510d);

    /* renamed from: e, reason: collision with root package name */
    public di5.l f376533e;

    public final x5 aa(boolean z16) {
        l6 l6VarB = z16 ? wx.g.f417809a.b().b() : wx.g.f417809a.b().c();
        if (l6VarB == null) {
            return null;
        }
        if (l6VarB.b() != null) {
            v55.c1 c1Var = v55.c1.f378898a;
            if (c1Var.g(new RepairerConfigEcsHardcodeChattingGiftJump()) == 1) {
                x5 x5VarB = l6VarB.b();
                x5VarB.f246012h = new LinkedList(ph5.b0.c("native"));
                x5VarB.f246018q[5] = true;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "mango: hard code jump native", null);
            } else {
                if (c1Var.g(new RepairerConfigEcsHardcodeChattingGiftJump()) == 2) {
                    x5 x5VarB2 = l6VarB.b();
                    x5VarB2.f246012h = new LinkedList(ph5.b0.c("wxa"));
                    x5VarB2.f246018q[5] = true;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "mango: hard code jump wxa", null);
                }
            }
        }
        x5 x5VarB3 = l6VarB.b();
        if (x5VarB3 == null) {
            return null;
        }
        if (l6VarB.f241868d == 2) {
            return x5VarB3;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x0124  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public gf5.x5 da(long r10, int r12) {
        /*
            Method dump skipped, instructions count: 331
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ux.d1.da(long, int):gf5.x5");
    }

    public boolean fa(boolean z16, d3 d3Var) {
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        o3 o3VarFa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa();
        String strH1 = d3Var != null ? d3Var.h1() : null;
        boolean z17 = x8.f182599a;
        if (strH1 == null) {
            strH1 = "";
        }
        d3 d3VarN = o3VarFa.n(strH1, true);
        boolean zR2 = d3VarN != null ? d3VarN.r2() : true;
        StringBuilder sb6 = new StringBuilder("hy: check send gift start. talkerUsername: ");
        sb6.append(d3Var != null ? d3Var.h1() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", sb6.toString(), null);
        if (zIsTeenMode || zR2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: is teen mode? " + zIsTeenMode + " isBlacklistContact " + zR2, null);
            return false;
        }
        if (d3Var != null && !d3Var.u2() && !d3.E4(d3Var.h1())) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: is open im chatroom", null);
            return false;
        }
        if (d3.E3(d3Var != null ? d3Var.h1() : null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isBottleContact", null);
            return false;
        }
        if (d3.j4(d3Var != null ? d3Var.h1() : null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isQQContact", null);
            return false;
        }
        if (d3.w4(d3Var != null ? d3Var.h1() : null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isTContact", null);
            return false;
        }
        if (d3.x4(d3Var != null ? d3Var.h1() : null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isTextStatusSession", null);
            return false;
        }
        if (d3.O3(d3Var != null ? d3Var.h1() : null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isFinderSession", null);
            return false;
        }
        if (d3.X3(d3Var != null ? d3Var.h1() : null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isMediaNoteHelper", null);
            return false;
        }
        if (d3.q4(d3Var != null ? d3Var.h1() : null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isSPUserWeixin", null);
            return false;
        }
        if (!d3.d4(d3Var != null ? d3Var.h1() : null)) {
            if (!d3.g4(d3Var != null ? d3Var.h1() : null)) {
                if (!d3.h4(d3Var != null ? d3Var.h1() : null)) {
                    if (d3.K3(d3Var != null ? d3Var.h1() : null)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isFileHelper", null);
                        return false;
                    }
                    if (d3.G3(d3Var != null ? d3Var.h1() : null)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isChatBot", null);
                        return false;
                    }
                    if (d3Var != null && d3Var.o2()) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isBizContact", null);
                        return false;
                    }
                    if (kotlin.jvm.internal.o.b(nt0.w1.s(), d3Var != null ? d3Var.h1() : null)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: is self", null);
                        return false;
                    }
                    if (d3.z3(d3Var != null ? d3Var.h1() : null)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isAppBrandContact", null);
                        return false;
                    }
                    if (d3.T3(d3Var != null ? d3Var.h1() : null)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isGameLifeSession", null);
                        return false;
                    }
                    if (d3.W3(d3Var != null ? d3Var.h1() : null)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: isMassSendHelper", null);
                        return false;
                    }
                    if (!(aa(z16) != null)) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: no entrance from svr", null);
                        return false;
                    }
                    if (!d3.D3(d3Var != null ? d3Var.h1() : null)) {
                        return true;
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "isBizFansSession", null);
                    return false;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: openIm", null);
        return false;
    }

    public void ga(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "notify send thanks result: " + z16, null);
        di5.l lVar = this.f376533e;
        if (lVar != null) {
            lVar.invoke(Boolean.valueOf(z16));
        }
        this.f376533e = null;
    }

    public void ma(String paramsBytesString) {
        kotlin.jvm.internal.o.g(paramsBytesString, "paramsBytesString");
        l lVar = l.f376608a;
        if (!a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.j("Ecs.EcsGiftFlutterMgr", "open lottery page on sub process", null);
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(paramsBytesString), g.class, i.f376580d);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("Ecs.EcsGiftFlutterMgr", "open lottery page on main process", null);
            new g();
            kotlinx.coroutines.l.d(l.f376609b, null, null, new f(new IPCString(paramsBytesString), null), 3, null);
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: ecs gift service on create!", null);
    }

    public void sa(Context activityContext, String orderId, di5.l lVar) {
        kotlin.jvm.internal.o.g(activityContext, "activityContext");
        kotlin.jvm.internal.o.g(orderId, "orderId");
        if (orderId.length() == 0) {
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
        } else {
            this.f376533e = lVar;
            Intent intent = new Intent();
            intent.putExtra("order_id", orderId);
            oq4.l.j(activityContext, "gift", "com.tencent.mm.feature.ecs.gift.ui.EcsGiftSendThanksLogicUI", intent, null);
        }
    }

    public boolean ya(boolean z16) {
        l6 l6VarC;
        l6 l6VarC2;
        int iIntValue;
        l6 l6VarB;
        m6 m6VarB = wx.g.f417809a.b();
        boolean z17 = !z16 ? (l6VarC = m6VarB.c()) == null || l6VarC.f241877p != 2 : (l6VarB = m6VarB.b()) == null || l6VarB.f241877p != 2;
        wx.g gVar = wx.g.f417809a;
        gVar.getClass();
        boolean zBooleanValue = z16 ? ((Boolean) wx.g.f417816h.b(gVar, wx.g.f417810b[5])).booleanValue() : ((Boolean) wx.g.f417815g.b(gVar, wx.g.f417810b[4])).booleanValue();
        m6 m6VarB2 = wx.g.f417809a.b();
        int i16 = (!z16 ? (l6VarC2 = m6VarB2.c()) != null : (l6VarC2 = m6VarB2.b()) != null) ? 0 : l6VarC2.f241879r;
        if (z16) {
            wx.g gVar2 = wx.g.f417809a;
            gVar2.getClass();
            iIntValue = ((Number) wx.g.f417818j.b(gVar2, wx.g.f417810b[7])).intValue();
        } else {
            wx.g gVar3 = wx.g.f417809a;
            gVar3.getClass();
            iIntValue = ((Number) wx.g.f417817i.b(gVar3, wx.g.f417810b[6])).intValue();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EcsGiftService", "hy: panel reddot isStrategyShowReddot " + z17 + " hasClickedLegacy " + zBooleanValue + " requestClickVersion " + i16 + " lastClickVersion " + iIntValue, null);
        if (z17) {
            return i16 <= 0 ? !zBooleanValue : i16 > iIntValue;
        }
        return false;
    }
}
