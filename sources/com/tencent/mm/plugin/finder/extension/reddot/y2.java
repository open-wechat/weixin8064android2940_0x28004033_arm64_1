package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.autogen.events.FinderRedDotExpirationEvent;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.oc0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;

/* loaded from: classes9.dex */
public final class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f100226d;

    /* renamed from: e */
    public final /* synthetic */ long f100227e;

    /* renamed from: f */
    public final /* synthetic */ String f100228f;

    /* renamed from: g */
    public final /* synthetic */ c3 f100229g;

    public y2(String str, long j16, String str2, c3 c3Var) {
        this.f100226d = str;
        this.f100227e = j16;
        this.f100228f = str2;
        this.f100229g = c3Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        StringBuilder sb6 = new StringBuilder("[checkExpired] revokeRedDot source=");
        String str = this.f100226d;
        sb6.append(str);
        sb6.append(" delayed=");
        sb6.append(this.f100227e);
        sb6.append(" checkPath=");
        String str2 = this.f100228f;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExpiredHandler", sb6.toString(), null);
        c3 c3Var = this.f100229g;
        Set<ra> setY = c3Var.f99624d.Y();
        HashSet hashSet = new HashSet();
        Iterator it = setY.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            ra raVar = (ra) it.next();
            boolean zG1 = raVar.g1();
            if (zG1 && !com.tencent.mm.sdk.platformtools.x8.K0(str2)) {
                zG1 = raVar.G0(str2);
            }
            if (zG1) {
                c3Var.getClass();
                boolean z16 = (raVar.G0("FinderEntrance") && oc0.f120146a.B() && ((s1) bv4.n0.c(s1.class)).f100104f) ? false : true;
                if (z16) {
                    hashSet.add(raVar);
                    fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                    int i16 = raVar.field_ctrInfo.f404135e;
                    String str3 = raVar.field_tipsId;
                    if (str3 == null) {
                        str3 = "";
                    }
                    String str4 = raVar.field_revokeId;
                    f3Var.sb(i16, str3, str4 != null ? str4 : "", 2);
                }
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotExpiredHandler", "[checkExpired] source=" + str + " ctrlInfo has expired! " + raVar.field_ctrInfo.f404135e + ",canDispose=" + z16, null);
            }
        }
        LinkedList<ra> linkedList = new LinkedList();
        if (!hashSet.isEmpty()) {
            pp2.z8.y(c3Var.f99624d, Integer.MIN_VALUE, null, new x2(hashSet, c3Var, linkedList), 2, null);
            for (ra raVar2 : linkedList) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotExpiredHandler", "[checkExpired] onRedDotRevoke " + raVar2, null);
                androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class);
                kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                ((FinderStreamTabPreloadCore) c1VarA).J3(raVar2, false);
                FinderRedDotExpirationEvent finderRedDotExpirationEvent = new FinderRedDotExpirationEvent();
                finderRedDotExpirationEvent.f51664g.f214571a = raVar2;
                finderRedDotExpirationEvent.e();
                int i17 = f60.y.E0;
                ft4.f fVarMa = ((wb3.v) ((f60.v) bv4.n0.c(f60.v.class))).ma();
                if (fVarMa != null) {
                    fVarMa.v(new g60.g(raVar2));
                }
            }
        }
        for (ra raVar3 : setY) {
            if (!linkedList.contains(raVar3)) {
                for (String str5 : raVar3.Z0("Finder.RedDotExpiredHandler")) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotExpiredHandler", "disposeExposeExpiredPath_" + str5, null);
                    c3Var.f99624d.Q(str5);
                }
            }
        }
    }
}
