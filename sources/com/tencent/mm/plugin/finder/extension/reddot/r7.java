package com.tencent.mm.plugin.finder.extension.reddot;

import android.os.SystemClock;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.a30;
import com.tencent.wechat.aff.finder.RedDotManager;
import gf5.oo;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import wq4.kr2;
import wq4.l70;
import wq4.lq2;
import wq4.p50;
import wq4.pn;
import wq4.to3;
import wq4.vc5;
import wq4.xc5;
import wq4.zc5;

/* loaded from: classes9.dex */
public final class r7 implements ea, pp2.a9 {

    /* renamed from: a */
    public final h9 f100066a;

    /* renamed from: b */
    public final da f100067b;

    /* renamed from: c */
    public final oh5.g f100068c;

    /* renamed from: d */
    public final oh5.g f100069d;

    /* renamed from: e */
    public final oh5.g f100070e;

    /* renamed from: f */
    public final oh5.g f100071f;

    /* renamed from: g */
    public final oh5.g f100072g;

    public r7(h9 manager, da freqController) {
        kotlin.jvm.internal.o.g(manager, "manager");
        kotlin.jvm.internal.o.g(freqController, "freqController");
        this.f100066a = manager;
        this.f100067b = freqController;
        this.f100068c = oh5.h.a(p7.f99987d);
        this.f100069d = oh5.h.a(new n7(this));
        this.f100070e = oh5.h.a(new q7(this));
        this.f100071f = oh5.h.a(l7.f99920d);
        this.f100072g = oh5.h.a(o7.f99967d);
    }

    public final int A(String str, String str2) throws Throwable {
        a30 a30VarJc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc();
        int iS0 = a30VarJc.S0(2, 2, str2);
        int iS02 = a30VarJc.S0(2, 1, str2);
        q12.b bVarT = k12.a.T(k12.b.f285577e, str2, false, 2, null);
        int i16 = bVarT != null ? bVarT.field_systemMsgCount : 0;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", str + " finderUsername:" + str2 + ",unReadCount=" + iS0 + ",hiCount=" + iS02 + ",unReadTeamCount=" + i16, null);
        return iS0 + i16;
    }

    public final ReentrantReadWriteLock.ReadLock B() {
        return (ReentrantReadWriteLock.ReadLock) ((oh5.n) this.f100069d).getValue();
    }

    public final HashMap C() {
        return (HashMap) ((oh5.n) this.f100072g).getValue();
    }

    public final ReentrantReadWriteLock.WriteLock D() {
        return (ReentrantReadWriteLock.WriteLock) ((oh5.n) this.f100070e).getValue();
    }

    public final String E(oo ooVar) {
        if (ooVar == null) {
            return "NULL";
        }
        StringBuilder sb6 = new StringBuilder("curCtrlId=");
        boolean[] zArr = ooVar.f243112h;
        sb6.append(zArr[1] ? ooVar.f243108d : "");
        sb6.append(",lastCtrlId=");
        sb6.append(zArr[2] ? ooVar.f243109e : "");
        sb6.append(",addPath=");
        sb6.append(ooVar.f243110f);
        sb6.append(",removePath=");
        sb6.append(ooVar.f243111g);
        return sb6.toString();
    }

    public final void F(ReentrantReadWriteLock.ReadLock readLock, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", str + " read lock", null);
        readLock.lock();
    }

    public final void G(ReentrantReadWriteLock.WriteLock writeLock, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", str + " write lock", null);
        writeLock.lock();
    }

    public final void H(String str, ra raVar) {
        lq2 lq2Var;
        LinkedList<zc5> linkedList;
        p50 p50Var;
        pn pnVar;
        to3 to3Var;
        pn pnVar2;
        to3 to3Var2;
        if (!raVar.G0(str)) {
            return;
        }
        List listR0 = raVar.R0();
        ArrayList arrayList = new ArrayList(ph5.d0.q(listR0, 10));
        Iterator it = listR0.iterator();
        while (true) {
            ArrayList arrayList2 = null;
            if (!it.hasNext()) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "printDetailInfo locCtrlInfo=" + raVar + ",showInfoDetail=" + arrayList, null);
                return;
            }
            l70 l70Var = ((kr2) it.next()).B;
            if (l70Var != null && (lq2Var = l70Var.f403811d) != null && (linkedList = lq2Var.f404318d) != null) {
                ArrayList arrayList3 = new ArrayList(ph5.d0.q(linkedList, 10));
                for (zc5 zc5Var : linkedList) {
                    StringBuilder sb6 = new StringBuilder("style=");
                    sb6.append(zc5Var.f415925d);
                    sb6.append(",iconSize=");
                    vc5 vc5Var = zc5Var.f415927f;
                    sb6.append((vc5Var == null || (pnVar2 = vc5Var.f412408e) == null || (to3Var2 = pnVar2.f407523m) == null) ? null : Integer.valueOf(to3Var2.f410897d));
                    sb6.append('*');
                    vc5 vc5Var2 = zc5Var.f415927f;
                    sb6.append((vc5Var2 == null || (pnVar = vc5Var2.f412408e) == null || (to3Var = pnVar.f407523m) == null) ? null : Integer.valueOf(to3Var.f410898e));
                    sb6.append(",content=");
                    xc5 xc5Var = zc5Var.f415926e;
                    if (xc5Var == null || (p50Var = xc5Var.f414207d) == null) {
                        p50Var = xc5Var != null ? xc5Var.f414209f : null;
                    }
                    sb6.append(p50Var != null ? p50Var.f407094d : null);
                    arrayList3.add(sb6.toString());
                }
                arrayList2 = arrayList3;
            }
            arrayList.add(arrayList2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:160:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void I(java.lang.String r18, gf5.o r19) {
        /*
            Method dump skipped, instructions count: 393
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r7.I(java.lang.String, gf5.o):void");
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public ra a(String path, String tipsUuid, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(tipsUuid, "tipsUuid");
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "getByTipsUuid_".concat(path));
        try {
            gf5.o oVarCtrlInfoWithTipsUuid = z().ctrlInfoWithTipsUuid(tipsUuid);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "getByTipsUuid " + j42.a.a(oVarCtrlInfoWithTipsUuid), null);
            return j42.a.b(oVarCtrlInfoWithTipsUuid);
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public boolean b(String path, List ctrlTypeList) {
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(ctrlTypeList, "ctrlTypeList");
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "haveCtrlTypeAtPath_".concat(path));
        try {
            return ctrlTypeList.contains(Integer.valueOf(z().ctrlInfoTypeAtPath(path)));
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public ra c(String str) {
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "findByRevokeId");
        try {
            ArrayList<gf5.o> redDotCtrlInfoListWithRevokeId = z().getRedDotCtrlInfoListWithRevokeId(str);
            StringBuilder sb6 = new StringBuilder();
            sb6.append("findByRevokeId revokeId=");
            sb6.append(str);
            sb6.append(" redDotList=");
            kotlin.jvm.internal.o.d(redDotCtrlInfoListWithRevokeId);
            ArrayList arrayList = new ArrayList(ph5.d0.q(redDotCtrlInfoListWithRevokeId, 10));
            Iterator<T> it = redDotCtrlInfoListWithRevokeId.iterator();
            while (it.hasNext()) {
                arrayList.add(j42.a.a((gf5.o) it.next()));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
            gf5.o oVar = (gf5.o) ph5.n0.i0(redDotCtrlInfoListWithRevokeId);
            return oVar != null ? j42.a.b(oVar) : null;
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public HashMap d(String username, List list) {
        kotlin.jvm.internal.o.g(username, "username");
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "collectFindTabRedDot");
        try {
            return y(list);
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public LinkedList e(int i16, String username) {
        kotlin.jvm.internal.o.g(username, "username");
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "getAllCtrlInfoAtType");
        try {
            ArrayList<gf5.o> allRedDotCtrlInfoAtType = z().getAllRedDotCtrlInfoAtType(i16);
            kotlin.jvm.internal.o.f(allRedDotCtrlInfoAtType, "getAllRedDotCtrlInfoAtType(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = allRedDotCtrlInfoAtType.iterator();
            while (it.hasNext()) {
                ra raVarB = j42.a.b((gf5.o) it.next());
                if (raVarB != null) {
                    arrayList.add(raVarB);
                }
            }
            return new LinkedList(arrayList);
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void f(String groupId) {
        kotlin.jvm.internal.o.g(groupId, "groupId");
        ReentrantReadWriteLock.WriteLock writeLockD = D();
        kotlin.jvm.internal.o.f(writeLockD, "<get-writeLock>(...)");
        G(writeLockD, "clearCtrlInfoByGroupId_".concat(groupId));
        try {
            ArrayList<gf5.o> arrayListDisposeGroupTipsWithGroupId = z().disposeGroupTipsWithGroupId(groupId);
            StringBuilder sb6 = new StringBuilder();
            sb6.append("clearCtrlInfoByGroupId ");
            sb6.append(groupId);
            sb6.append(",disposeCtrlInfoList=");
            kotlin.jvm.internal.o.d(arrayListDisposeGroupTipsWithGroupId);
            ArrayList arrayList = new ArrayList(ph5.d0.q(arrayListDisposeGroupTipsWithGroupId, 10));
            Iterator<T> it = arrayListDisposeGroupTipsWithGroupId.iterator();
            while (it.hasNext()) {
                arrayList.add(j42.a.a((gf5.o) it.next()));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
            Iterator<T> it5 = arrayListDisposeGroupTipsWithGroupId.iterator();
            while (it5.hasNext()) {
                ra raVarB = j42.a.b((gf5.o) it5.next());
                if (raVarB != null) {
                    androidx.lifecycle.c1 c1VarA = d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    ((FinderStreamTabPreloadCore) c1VarA).J3(raVarB, false);
                }
            }
        } finally {
            D().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public HashSet g(int i16, String username, di5.l filter) {
        boolean z16;
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(filter, "filter");
        ReentrantReadWriteLock.WriteLock writeLockD = D();
        kotlin.jvm.internal.o.f(writeLockD, "<get-writeLock>(...)");
        G(writeLockD, "clearCtrlInfo_type" + i16);
        try {
            m7 m7Var = new m7(username, i16, filter);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(m7Var.hashCode());
            sb6.append('_');
            sb6.append(SystemClock.elapsedRealtime());
            String string = sb6.toString();
            boolean z17 = true;
            if (string.length() > 0) {
                C().put(string, new WeakReference(m7Var));
            }
            if (((Boolean) a20.f118939a.G().p()).booleanValue()) {
                z16 = true;
            } else {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            }
            if (!z16 && !vs4.c.a()) {
                String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
                z17 = false;
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "before clearCtrlInfo uuid=" + string + " type=" + i16 + " username=" + username, null);
            }
            ArrayList<String> arrayListClearCtrlInfoWithCondition = z().clearCtrlInfoWithCondition(string, false);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "clearCtrlInfo uuid=" + string + " type=" + i16 + " username=" + username + ", removePathList=" + arrayListClearCtrlInfoWithCondition, null);
            C().remove(string);
            kotlin.jvm.internal.o.d(arrayListClearCtrlInfoWithCondition);
            return ph5.n0.O0(arrayListClearCtrlInfoWithCondition);
        } finally {
            D().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public boolean h(ra ctrlInfo, String path, long j16, boolean z16) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(path, "path");
        boolean zU1 = ctrlInfo.u1(path, j16, z16);
        if (zU1) {
            r(ctrlInfo);
        }
        return zU1;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public ra i(String path, String str, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(path, "path");
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "ctrlInfoAtPath_".concat(path));
        try {
            boolean z18 = true;
            if (path.length() == 0) {
                StringBuilder sb6 = new StringBuilder("ctrlInfoAtPath path=");
                sb6.append(path);
                sb6.append(" username=");
                sb6.append(str);
                sb6.append(", checkFreqCtrl=");
                sb6.append(z16);
                sb6.append(", checkExposeLimit=");
                sb6.append(z17);
                sb6.append(',');
                boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                sb6.append(new com.tencent.mm.sdk.platformtools.c4());
                com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
                return null;
            }
            RedDotManager redDotManagerZ = z();
            if (z16 || z17) {
                z18 = false;
            }
            gf5.o oVarCurrentCtrlInfoIgnoreAtPath = redDotManagerZ.currentCtrlInfoIgnoreAtPath(path, z18);
            kotlin.jvm.internal.o.d(oVarCurrentCtrlInfoIgnoreAtPath);
            I("Game.Entrance", oVarCurrentCtrlInfoIgnoreAtPath);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "ctrlInfoAtPath " + path + " username=" + str + ", checkFreqCtrl=" + z16 + ", checkExposeLimit=" + z17 + ",affCtrlInfo=" + j42.a.a(oVarCurrentCtrlInfoIgnoreAtPath), null);
            return j42.a.b(oVarCurrentCtrlInfoIgnoreAtPath);
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void j() {
        this.f100066a.j1("onAccountChange");
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void k(RecyclerView swipeView, int i16) {
        kotlin.jvm.internal.o.g(swipeView, "swipeView");
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "checkSwipeDownRevoke");
        try {
            RecyclerView.LayoutManager layoutManager = swipeView.getLayoutManager();
            LinearLayoutManager linearLayoutManager = layoutManager instanceof LinearLayoutManager ? (LinearLayoutManager) layoutManager : null;
            if (linearLayoutManager == null) {
                return;
            }
            int iX = linearLayoutManager.x();
            z().revokeRedDotByViewAction(iX, j42.y.b(i16));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "checkSwipeDownRevoke pos=" + iX + " curTabType=" + i16, null);
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public List l(String source, di5.l freqControl) {
        oh5.f0 f0Var;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(freqControl, "freqControl");
        ReentrantReadWriteLock.WriteLock writeLockD = D();
        kotlin.jvm.internal.o.f(writeLockD, "<get-writeLock>(...)");
        G(writeLockD, source.concat("_loadCtrlInfoFromDB"));
        try {
            dl2.h0 h0VarGe = ((dz0.w6) bv4.n0.c(dz0.w6.class)).ge();
            LinkedList<ra> linkedListA = h0VarGe != null ? h0VarGe.a() : null;
            if (h0VarGe != null) {
                h0VarGe.d(linkedListA);
            }
            int i16 = 0;
            if (linkedListA != null) {
                for (ra raVar : linkedListA) {
                    H("Game.Entrance", raVar);
                    gf5.o oVarG1 = raVar.G1();
                    if (oVarG1 != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "loadCtrlInfoFromDB source ctrlInfo:" + j42.a.a(oVarG1) + ",addNewRedDotCtrlInfoWithResult " + E(z().addNewRedDotCtrlInfoWithResult(false, oVarG1)), null);
                        f0Var = oh5.f0.f319900a;
                    } else {
                        f0Var = null;
                    }
                    if (f0Var == null) {
                        com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManagerCrossPlatformAff", "loadCtrlInfoFromDB but " + raVar + " is null!", null);
                    }
                }
            }
            LinkedList linkedList = new LinkedList();
            ArrayList<oo> arrayListLoadRedDotInfoFromDBWithResult = z().loadRedDotInfoFromDBWithResult(false, k12.b.f285577e.m0());
            StringBuilder sb6 = new StringBuilder();
            sb6.append(source);
            sb6.append(" loadCtrlInfoFromDB ");
            kotlin.jvm.internal.o.d(arrayListLoadRedDotInfoFromDBWithResult);
            ArrayList arrayList = new ArrayList(ph5.d0.q(arrayListLoadRedDotInfoFromDBWithResult, 10));
            Iterator<T> it = arrayListLoadRedDotInfoFromDBWithResult.iterator();
            while (it.hasNext()) {
                arrayList.add(E((oo) it.next()));
            }
            sb6.append(arrayList);
            sb6.append(";\t");
            StringBuilder sb7 = new StringBuilder(sb6.toString());
            for (Object obj : arrayListLoadRedDotInfoFromDBWithResult) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                oo ooVar = (oo) obj;
                ra raVarB = j42.a.b(z().ctrlInfoWithTipsUuid(ooVar.f243112h[1] ? ooVar.f243108d : ""));
                if (raVarB != null) {
                    sb7.append("[index" + i16 + ": " + j42.n0.e(raVarB.field_ctrInfo) + "] ");
                    HashSet hashSet = new HashSet(ooVar.f243110f);
                    freqControl.invoke(hashSet);
                    linkedList.add(new oh5.l(raVarB, hashSet));
                } else {
                    sb7.append("affCtrlInfo to local is null!");
                }
                i16 = i17;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb7.toString(), null);
            e1 e1Var = e1.f99664a;
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(linkedList, 10));
            Iterator it5 = linkedList.iterator();
            while (it5.hasNext()) {
                arrayList2.add((ra) ((oh5.l) it5.next()).f319907d);
            }
            e1Var.a(new LinkedList(arrayList2));
            return linkedList;
        } finally {
            D().unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0224  */
    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.util.Set m(com.tencent.mm.plugin.finder.extension.reddot.ra r21, wq4.kr2 r22, wq4.el2 r23) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.r7.m(com.tencent.mm.plugin.finder.extension.reddot.ra, wq4.kr2, wq4.el2):java.util.Set");
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public HashSet n(String source, ra ctrlInfo, String path, boolean z16, String username, di5.l call) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(call, "call");
        ReentrantReadWriteLock.WriteLock writeLockD = D();
        kotlin.jvm.internal.o.f(writeLockD, "<get-writeLock>(...)");
        G(writeLockD, source.concat("_removeShowInfoWithCondition"));
        try {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(call.hashCode());
            sb6.append('_');
            sb6.append(SystemClock.elapsedRealtime());
            String string = sb6.toString();
            if (string.length() > 0) {
                C().put(string, new WeakReference(call));
            }
            ArrayList<String> arrayListClearShowInfoByPathAndUuid = z().clearShowInfoByPathAndUuid(path, ctrlInfo.field_tips_uuid, false, string, z16);
            C().remove(string);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", "removeShowInfoWithCondition uuid=" + string + " path=" + path + " removePathList=" + arrayListClearShowInfoByPathAndUuid, null);
            kotlin.jvm.internal.o.d(arrayListClearShowInfoByPathAndUuid);
            return ph5.n0.O0(arrayListClearShowInfoByPathAndUuid);
        } finally {
            D().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public List o(String path, String finderUserName, boolean z16, boolean z17) {
        ArrayList arrayList;
        kotlin.jvm.internal.o.g(path, "path");
        kotlin.jvm.internal.o.g(finderUserName, "finderUserName");
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "ctrlInfoListAtPath_".concat(path));
        try {
            ArrayList<gf5.o> allRedDotCtrlInfoAtPath = z().getAllRedDotCtrlInfoAtPath(path);
            StringBuilder sb6 = new StringBuilder();
            sb6.append("ctrlInfoListAtPath path=");
            sb6.append(path);
            sb6.append(" affRedDotList=");
            kotlin.jvm.internal.o.d(allRedDotCtrlInfoAtPath);
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(allRedDotCtrlInfoAtPath, 10));
            Iterator<T> it = allRedDotCtrlInfoAtPath.iterator();
            while (it.hasNext()) {
                arrayList2.add(j42.a.a((gf5.o) it.next()));
            }
            sb6.append(arrayList2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
            ArrayList arrayList3 = new ArrayList();
            Iterator<T> it5 = allRedDotCtrlInfoAtPath.iterator();
            while (it5.hasNext()) {
                ra raVarB = j42.a.b((gf5.o) it5.next());
                if (raVarB != null) {
                    arrayList3.add(raVarB);
                }
            }
            if (z16) {
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : arrayList3) {
                    if (!((r4) this.f100067b).C(path, (ra) obj)) {
                        arrayList4.add(obj);
                    }
                }
                arrayList = arrayList4;
            } else {
                arrayList = arrayList3;
            }
            List listC1 = this.f100066a.c1("ctrlInfoAtPath", arrayList, path, z16, z17);
            if (listC1 == null) {
                listC1 = ph5.p0.f327427d;
            }
            return listC1;
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public boolean p(String str) {
        boolean z16;
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "haveRedDot");
        if (str != null) {
            try {
                z16 = str.length() == 0;
            } catch (Throwable th6) {
                B().unlock();
                throw th6;
            }
        }
        if (!z16) {
            boolean z17 = j42.a.b(z().ctrlInfoWithTipsUuid(str)) != null;
            B().unlock();
            return z17;
        }
        com.tencent.mm.sdk.platformtools.m2.s("Finder.RedDotManagerCrossPlatformAff", "haveRedDot tipsUuid:" + str, null);
        B().unlock();
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public oh5.l q(String source, ra info) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(info, "info");
        ReentrantReadWriteLock.WriteLock writeLockD = D();
        kotlin.jvm.internal.o.f(writeLockD, "<get-writeLock>(...)");
        G(writeLockD, source.concat("_addNewRedDot"));
        try {
            H("Game.Entrance", info);
            gf5.o oVarG1 = info.G1();
            oo ooVarAddNewRedDotCtrlInfoWithResult = z().addNewRedDotCtrlInfoWithResult(false, oVarG1);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", source + " addNewRedDot source=$" + j42.a.a(oVarG1) + ", result = " + E(ooVarAddNewRedDotCtrlInfoWithResult), null);
            LinkedList linkedList = ooVarAddNewRedDotCtrlInfoWithResult.f243110f;
            kotlin.jvm.internal.o.f(linkedList, "getAddPath(...)");
            HashSet hashSetO0 = ph5.n0.O0(linkedList);
            LinkedList linkedList2 = ooVarAddNewRedDotCtrlInfoWithResult.f243111g;
            kotlin.jvm.internal.o.f(linkedList2, "getRemovePath(...)");
            return new oh5.l(hashSetO0, ph5.n0.O0(linkedList2));
        } finally {
            D().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void r(ra ctrlInfo) {
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
        ReentrantReadWriteLock.WriteLock writeLockD = D();
        kotlin.jvm.internal.o.f(writeLockD, "<get-writeLock>(...)");
        G(writeLockD, "syncCtrInfo");
        try {
            z().syncCtrlInfo(ctrlInfo.G1());
        } finally {
            D().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public HashSet s(ra ctrInfo) {
        kotlin.jvm.internal.o.g(ctrInfo, "ctrInfo");
        ReentrantReadWriteLock.WriteLock writeLockD = D();
        kotlin.jvm.internal.o.f(writeLockD, "<get-writeLock>(...)");
        G(writeLockD, "removeCtrlInfo");
        try {
            StringBuilder sb6 = new StringBuilder("removeCtrlInfo ");
            HashSet hashSet = new HashSet();
            for (String str : ctrInfo.Q0()) {
                ArrayList<gf5.o> arrayListClearRedDotByPathAndUuid = z().clearRedDotByPathAndUuid(str, ctrInfo.field_tips_uuid, false);
                StringBuilder sb7 = new StringBuilder();
                sb7.append("path=");
                sb7.append(str);
                sb7.append(",result=");
                kotlin.jvm.internal.o.d(arrayListClearRedDotByPathAndUuid);
                ArrayList arrayList = new ArrayList(ph5.d0.q(arrayListClearRedDotByPathAndUuid, 10));
                Iterator<T> it = arrayListClearRedDotByPathAndUuid.iterator();
                while (it.hasNext()) {
                    arrayList.add(j42.a.a((gf5.o) it.next()));
                }
                sb7.append(arrayList);
                sb7.append(';');
                sb6.append(sb7.toString());
                hashSet.add(str);
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
            return hashSet;
        } finally {
            D().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void t(String removePath, ra ctrlInfo) {
        kotlin.jvm.internal.o.g(removePath, "removePath");
        kotlin.jvm.internal.o.g(ctrlInfo, "ctrlInfo");
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public Set u() {
        ReentrantReadWriteLock.ReadLock readLockB = B();
        kotlin.jvm.internal.o.f(readLockB, "<get-readLock>(...)");
        F(readLockB, "copyAllCtrlInfo");
        try {
            ArrayList<gf5.o> allCurRedDotCtrlInfo = z().getAllCurRedDotCtrlInfo();
            StringBuilder sb6 = new StringBuilder();
            sb6.append("copyAllCtrlInfo ");
            kotlin.jvm.internal.o.d(allCurRedDotCtrlInfo);
            ArrayList arrayList = new ArrayList(ph5.d0.q(allCurRedDotCtrlInfo, 10));
            Iterator<T> it = allCurRedDotCtrlInfo.iterator();
            while (it.hasNext()) {
                arrayList.add(j42.a.a((gf5.o) it.next()));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it5 = allCurRedDotCtrlInfo.iterator();
            while (it5.hasNext()) {
                ra raVarB = j42.a.b((gf5.o) it5.next());
                if (raVarB != null) {
                    arrayList2.add(raVarB);
                }
            }
            return ph5.n0.V0(arrayList2);
        } finally {
            B().unlock();
        }
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void v() {
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public void w(ra raVar) {
    }

    @Override // com.tencent.mm.plugin.finder.extension.reddot.ea
    public Map x() {
        ReentrantReadWriteLock.WriteLock writeLockD = D();
        kotlin.jvm.internal.o.f(writeLockD, "<get-writeLock>(...)");
        G(writeLockD, "removeAllCtrlInfo");
        try {
            ArrayList<gf5.o> allCurRedDotCtrlInfo = z().getAllCurRedDotCtrlInfo();
            StringBuilder sb6 = new StringBuilder();
            sb6.append("removeAllCtrlInfo affRedDotList=");
            kotlin.jvm.internal.o.d(allCurRedDotCtrlInfo);
            ArrayList arrayList = new ArrayList(ph5.d0.q(allCurRedDotCtrlInfo, 10));
            Iterator<T> it = allCurRedDotCtrlInfo.iterator();
            while (it.hasNext()) {
                arrayList.add(j42.a.a((gf5.o) it.next()));
            }
            sb6.append(arrayList);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotManagerCrossPlatformAff", sb6.toString(), null);
            z().clearAllRedDotInfo();
            HashMap map = new HashMap();
            ArrayList<ra> arrayList2 = new ArrayList();
            Iterator<T> it5 = allCurRedDotCtrlInfo.iterator();
            while (it5.hasNext()) {
                ra raVarB = j42.a.b((gf5.o) it5.next());
                if (raVarB != null) {
                    arrayList2.add(raVarB);
                }
            }
            for (ra raVar : arrayList2) {
                for (String str : raVar.Q0()) {
                    Object linkedList = map.get(str);
                    if (linkedList == null) {
                        linkedList = new LinkedList();
                        map.put(str, linkedList);
                    }
                    ((LinkedList) linkedList).add(raVar);
                }
            }
            return map;
        } finally {
            D().unlock();
        }
    }

    public final HashMap y(List list) {
        HashMap map = null;
        for (String str : r4.H.e()) {
            ra raVarB = j42.a.b(z().currentCtrlInfoIgnoreAtPath(str, true));
            if (raVarB != null) {
                if ((list != null && list.contains(str)) || !((r4) this.f100067b).C(str, raVarB)) {
                    if (map == null) {
                        map = new HashMap();
                    }
                }
            }
        }
        return map;
    }

    public final RedDotManager z() {
        return (RedDotManager) ((oh5.n) this.f100071f).getValue();
    }
}
