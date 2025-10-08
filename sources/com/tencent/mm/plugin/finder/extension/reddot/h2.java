package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.cb0;
import com.tencent.mm.plugin.finder.storage.g20;
import com.tencent.mm.plugin.finder.storage.oc0;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.locks.ReentrantLock;
import wq4.lk2;
import wq4.nk2;
import wq4.u00;
import wq4.v00;

/* loaded from: classes9.dex */
public final class h2 {

    /* renamed from: c */
    public static final g2 f99748c = new g2(null);

    /* renamed from: a */
    public final String f99749a;

    /* renamed from: b */
    public boolean f99750b;

    public h2(pp2.z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f99749a = "Finder.RedDotCacheFeedHandler";
    }

    public final void a(ra raVar, ra newReddot) {
        nk2 nk2Var;
        nk2 nk2Var2;
        nk2 nk2Var3;
        nk2 nk2Var4;
        kotlin.jvm.internal.o.g(newReddot, "newReddot");
        StringBuilder sb6 = new StringBuilder("checkClearCacheFeed isInFinder=");
        sb6.append(this.f99750b);
        sb6.append(',');
        Object obj = null;
        sb6.append(j42.n0.e(raVar != null ? raVar.field_ctrInfo : null));
        sb6.append(",cacheReddot tabType=");
        sb6.append((raVar == null || (nk2Var4 = raVar.N) == null) ? null : Integer.valueOf(nk2Var4.getInteger(9)));
        sb6.append(",feedId=");
        sb6.append(ah0.v.t((raVar == null || (nk2Var3 = raVar.N) == null) ? 0L : nk2Var3.getLong(3)));
        sb6.append(" \n ");
        sb6.append(j42.n0.e(newReddot.field_ctrInfo));
        com.tencent.mm.sdk.platformtools.m2.j(this.f99749a, sb6.toString(), null);
        v00 v00Var = newReddot.field_ctrInfo.A;
        if (v00Var != null && v00Var.f412134d) {
            if ((raVar == null || (nk2Var2 = raVar.N) == null || nk2Var2.getLong(3) != newReddot.N.getLong(3)) ? false : true) {
                return;
            }
            v00 v00Var2 = newReddot.field_ctrInfo.A;
            LinkedList linkedList = v00Var2 != null ? v00Var2.f412137g : null;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    u00 u00Var = (u00) next;
                    if ((raVar != null && (nk2Var = raVar.N) != null && u00Var.f411209d == nk2Var.getInteger(9)) && u00Var.f411210e == raVar.field_ctrType) {
                        obj = next;
                        break;
                    }
                }
                obj = (u00) obj;
            }
            if (obj == null || this.f99750b || !b("checkClearCacheFeed", raVar)) {
                return;
            }
            ql3.f.INSTANCE.t(1279L, 210L, 1L);
        }
    }

    public final boolean b(String source, ra raVar) {
        nk2 nk2Var;
        ArrayList arrayList;
        LinkedList list;
        LinkedList list2;
        kotlin.jvm.internal.o.g(source, "source");
        if (raVar == null || (nk2Var = raVar.N) == null) {
            return false;
        }
        cj2.i1 i1VarD3 = ((FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).D3(nk2Var.getInteger(9));
        if (i1VarD3 != null) {
            long j16 = nk2Var.getLong(3);
            cj2.x xVar = i1VarD3.f24112s;
            ReentrantLock reentrantLock = i1VarD3.f24110q;
            reentrantLock.lock();
            try {
                g32.s2 s2Var = xVar.f24186b;
                boolean zV = (s2Var == null || (list2 = s2Var.getList(1)) == null) ? false : i1VarD3.v(j16, list2);
                if (!zV) {
                    StringBuilder sb6 = new StringBuilder("removeCacheFeed ");
                    sb6.append(ah0.v.t(j16));
                    sb6.append(" fail,resp is null=");
                    sb6.append(xVar.f24186b == null);
                    sb6.append(' ');
                    g32.s2 s2Var2 = xVar.f24186b;
                    if (s2Var2 == null || (list = s2Var2.getList(1)) == null) {
                        arrayList = null;
                    } else {
                        arrayList = new ArrayList(ph5.d0.q(list, 10));
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            arrayList.add(ah0.v.t(((FinderObject) it.next()).getId()));
                        }
                    }
                    sb6.append(arrayList);
                    com.tencent.mm.sdk.platformtools.m2.j(i1VarD3.f24096c, sb6.toString(), null);
                    i1VarD3.f24107n = j16;
                }
                z = zV;
            } finally {
                reentrantLock.unlock();
            }
        }
        dl2.t.f214868a.b(nk2Var.getLong(3));
        com.tencent.mm.sdk.platformtools.m2.j(this.f99749a, source + " clearRedDotCacheFeed " + raVar.field_tips_uuid + '(' + ah0.v.t(nk2Var.getLong(3)) + ") removeFromCache=" + z + ",removeFromStorage=true", null);
        return true;
    }

    public final void c(String source, ra ctrlInfo) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        boolean z16 = this.f99750b;
        String str = this.f99749a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, source.concat(" [clearRedDotCacheFeedWithControl] is in Finder, can't remove cache feed!"), null);
            ah0.z.a(np2.b.f313277b, "disableClearRedDotCache", false, null, null, false, false, null, 124, null);
            return;
        }
        if (!oc0.f120146a.y()) {
            com.tencent.mm.sdk.platformtools.m2.j(str, source.concat(" [clearRedDotCacheFeedWithControl] can't remove cache feed!"), null);
            return;
        }
        lk2 field_ctrInfo = ctrlInfo.field_ctrInfo;
        kotlin.jvm.internal.o.f(field_ctrInfo, "field_ctrInfo");
        int i16 = field_ctrInfo.f404135e;
        if (i16 == 7 || i16 == 8 || i16 == 10) {
            if (b(source.concat("_clearRedDotCacheFeedWithControl"), ctrlInfo)) {
                ql3.f.INSTANCE.t(1279L, 211L, 1L);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, source + " [clearRedDotCacheFeedWithControl] can't clear cache feed (redDot type" + ctrlInfo.field_ctrInfo.f404135e + ")!", null);
        }
    }

    public final void d(String source, ra ctrlInfo) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        if (this.f99750b) {
            return;
        }
        boolean zBooleanValue = oc0.f120146a.D() ? ((Boolean) g20.f(g20.f119691a, a20.f118939a, "\u64a4\u56de\u7ea2\u70b9\u65f6\u662f\u5426\u5220\u96643tab\u6d41\u7684\u9884\u52a0\u8f7d\u6570\u636e", iw1.c0.clicfg_finder_remove_cacbe_feed_when_revoke_reddot, Boolean.TRUE, false, cb0.f119477d, 8, null)).booleanValue() : ((Boolean) ((o32.g) ((oh5.n) oc0.f120152d).getValue()).p()).booleanValue();
        String str = this.f99749a;
        if (!zBooleanValue) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[revokeRedDot] can't remove cache feed!", null);
            return;
        }
        lk2 field_ctrInfo = ctrlInfo.field_ctrInfo;
        kotlin.jvm.internal.o.f(field_ctrInfo, "field_ctrInfo");
        int i16 = field_ctrInfo.f404135e;
        if (i16 == 7 || i16 == 8 || i16 == 10) {
            if (b(source, ctrlInfo)) {
                ql3.f.INSTANCE.t(1279L, 211L, 1L);
            }
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[revokeRedDot] can't clear cache feed (redDot type" + ctrlInfo.field_ctrInfo.f404135e + ")!", null);
        }
    }
}
