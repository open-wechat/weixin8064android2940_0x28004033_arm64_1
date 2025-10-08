package io1;

import android.os.SystemClock;
import android.util.Pair;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import com.tencent.mm.vfs.k5;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.x1;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import nt0.n8;

/* loaded from: classes10.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final List f271610d;

    /* renamed from: e */
    public final List f271611e;

    /* renamed from: f */
    public final List f271612f;

    /* renamed from: g */
    public final jo1.k f271613g;

    /* renamed from: h */
    public final int[] f271614h;

    /* renamed from: i */
    public final long f271615i;

    /* renamed from: m */
    public final long f271616m;

    /* renamed from: n */
    public final CancellationSignal f271617n;

    /* renamed from: o */
    public final boolean f271618o;

    /* renamed from: p */
    public long f271619p = 0;

    /* renamed from: q */
    public final HashMap f271620q = new HashMap();

    public n0(List list, List list2, List list3, int[] iArr, long j16, long j17, boolean z16, jo1.k kVar, CancellationSignal cancellationSignal) {
        this.f271610d = list;
        this.f271612f = list2;
        this.f271611e = list3;
        this.f271614h = iArr;
        this.f271615i = j16;
        this.f271616m = j17;
        this.f271618o = z16;
        this.f271613g = kVar;
        this.f271617n = cancellationSignal == null ? new CancellationSignal() : cancellationSignal;
    }

    public static n0 b(List list, int[] iArr, long j16, long j17, boolean z16, jo1.k kVar, CancellationSignal cancellationSignal) {
        if (list.isEmpty()) {
            return new n0(null, Collections.emptyList(), null, iArr, j16, j17, z16, kVar, cancellationSignal);
        }
        Object obj = list.get(0);
        if (obj instanceof String) {
            return new n0(list, null, null, iArr, j16, j17, z16, kVar, cancellationSignal);
        }
        if (obj instanceof jo1.l) {
            return new n0(null, list, null, iArr, j16, j17, z16, kVar, cancellationSignal);
        }
        if (obj instanceof ko1.c) {
            return new n0(null, null, list, iArr, j16, j17, z16, kVar, cancellationSignal);
        }
        throw new AssertionError();
    }

    public final void a(List list) {
        if (ht4.b1.f264818a) {
            return;
        }
        xu4.a0 a0VarT = n8.b().t();
        s53.e0 e0VarV = n8.b().v();
        long jB = a0VarT.b(Thread.currentThread().getId());
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            i8 i8VarCh = sn0.g0.ch((String) pair.first, ((Long) pair.second).longValue());
            if (i8VarCh != null && i8VarCh.getMsgId() != 0 && !i8VarCh.C2()) {
                if (sn0.g0.U0.h()) {
                    m2.j("MicroMsg.MsgInfo", "ignore setClean. talker: %s, msgId: %d", i8VarCh.V0(), Long.valueOf(i8VarCh.getMsgId()));
                } else {
                    i8VarCh.f253141J |= 1;
                    i8VarCh.f253154r = true;
                }
                ((k8) e0VarV).vb(((Long) pair.second).longValue(), i8VarCh, true);
            }
        }
        a0VarT.h(jB);
    }

    public final void c(List list) {
        boolean z16;
        int i16;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        loop0: while (true) {
            int i17 = 0;
            while (true) {
                boolean zHasNext = it.hasNext();
                z16 = this.f271618o;
                if (!zHasNext) {
                    break loop0;
                }
                xl1.h hVar = (xl1.h) it.next();
                if (hVar != null) {
                    String strY0 = hVar.y0();
                    UUID uuidE0 = hVar.E0();
                    if (uuidE0 == null) {
                        long j16 = hVar.field_diskSpace;
                        i16 = i17;
                        if (j16 > 0) {
                            this.f271619p += j16;
                        }
                    } else {
                        i16 = i17;
                        HashMap map = this.f271620q;
                        m0 m0Var = (m0) map.get(uuidE0);
                        if (m0Var == null) {
                            x1 x1VarN = w6.n(strY0);
                            if (x1VarN instanceof k5) {
                                k5 k5Var = (k5) x1VarN;
                                m0Var = new m0(k5Var.f199920d, k5Var.f199716i);
                                map.put(uuidE0, m0Var);
                            }
                        }
                        if (m0Var == null) {
                            this.f271619p += hVar.field_diskSpace;
                        } else {
                            int i18 = m0Var.f271605c + 1;
                            m0Var.f271605c = i18;
                            if (i18 == m0Var.f271604b) {
                                this.f271619p += m0Var.f271603a;
                            }
                        }
                    }
                    w6.h(strY0);
                    if ((hVar.field_flags & 4611686018427387904L) == 0) {
                        arrayList2.add(hVar);
                    }
                    if (arrayList2.size() >= 8) {
                        vl1.x.f384279a.l().x0(arrayList2, null);
                        arrayList2.clear();
                    }
                    i17 = i16 + 1;
                    Pair pairCreate = Pair.create(hVar.field_username, Long.valueOf(hVar.field_msgId));
                    if (hashSet.add(pairCreate)) {
                        arrayList.add(pairCreate);
                    }
                    if (i17 > 128 || arrayList.size() > 32) {
                        break;
                    }
                }
            }
            if (z16) {
                a(arrayList);
            }
            arrayList.clear();
        }
        if (!arrayList2.isEmpty()) {
            vl1.x.f384279a.l().x0(arrayList2, null);
        }
        if (arrayList.isEmpty() || !z16) {
            return;
        }
        a(arrayList);
    }

    public final String d() {
        return hashCode() + "";
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        String str;
        String str2;
        String str3;
        String str4;
        Iterator it;
        ArrayList arrayList;
        Iterator it5;
        List list;
        String str5;
        String str6;
        String str7;
        String str8;
        Iterator it6;
        q7.g("image2", false);
        q7.g("video", false);
        q7.g("voice2", false);
        String str9 = "attachment";
        q7.g("attachment", false);
        String str10 = "Download";
        q7.g("Download", false);
        String str11 = "record";
        q7.g("record", false);
        String str12 = "c2c";
        q7.g("c2c", false);
        jo1.k kVar = this.f271613g;
        if (kVar != null) {
            kVar.W4();
        }
        l0.f271564a.l();
        List list2 = this.f271610d;
        CancellationSignal cancellationSignal = this.f271617n;
        if (list2 != null) {
            boolean z16 = x8.f182599a;
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            int size = list2.size();
            Iterator it7 = list2.iterator();
            int i16 = 0;
            while (it7.hasNext()) {
                String str13 = (String) it7.next();
                if (cancellationSignal.isCanceled()) {
                    break;
                }
                if (x8.K0(str13)) {
                    str5 = str9;
                    str6 = str10;
                    str7 = str11;
                    str8 = str12;
                    it6 = it7;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    str7 = str11;
                    str8 = str12;
                    str5 = str9;
                    str6 = str10;
                    it6 = it7;
                    List listO2 = vl1.x.f384279a.l().o2(str13, this.f271616m, this.f271615i, this.f271614h, false, false, true);
                    int size2 = ((ArrayList) listO2).size();
                    c(listO2);
                    m2.j("MicroMsg.DeleteFileByWxIndex", "%s deleteByName [%s] [%d] cost[%d]", d(), str13, Integer.valueOf(size2), Long.valueOf(SystemClock.elapsedRealtime() - jCurrentTimeMillis));
                }
                int i17 = i16 + 1;
                if (kVar != null) {
                    kVar.D2(i17, size);
                }
                i16 = i17;
                str11 = str7;
                str12 = str8;
                str9 = str5;
                str10 = str6;
                it7 = it6;
            }
            str = str9;
            str2 = str10;
            str3 = str11;
            str4 = str12;
            if (kVar != null) {
                kVar.e6(cancellationSignal.isCanceled(), this.f271619p);
            }
            m2.j("MicroMsg.DeleteFileByWxIndex", "%s deleteByUsername cost[%d]", d(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        } else {
            str = "attachment";
            str2 = "Download";
            str3 = "record";
            str4 = "c2c";
            int[] iArr = this.f271614h;
            List list3 = this.f271612f;
            if (list3 != null) {
                boolean z17 = x8.f182599a;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime();
                int size3 = list3.size();
                Iterator it8 = list3.iterator();
                int i18 = 0;
                while (it8.hasNext()) {
                    jo1.l lVar = (jo1.l) it8.next();
                    if (cancellationSignal.isCanceled()) {
                        break;
                    }
                    if (iArr != null) {
                        ArrayList arrayList2 = new ArrayList(((ArrayList) lVar.f281584o).size());
                        Iterator it9 = ((ArrayList) lVar.f281584o).iterator();
                        while (it9.hasNext()) {
                            xl1.h hVar = (xl1.h) it9.next();
                            Iterator it10 = it8;
                            if (xl1.h.F0(iArr, hVar.field_msgSubType)) {
                                arrayList2.add(hVar);
                            }
                            it8 = it10;
                        }
                        it5 = it8;
                        list = arrayList2;
                    } else {
                        it5 = it8;
                        list = lVar.f281584o;
                    }
                    c(list);
                    i18++;
                    if (kVar != null) {
                        kVar.D2(i18, size3);
                    }
                    it8 = it5;
                }
                if (kVar != null) {
                    kVar.e6(cancellationSignal.isCanceled(), this.f271619p);
                }
                m2.j("MicroMsg.DeleteFileByWxIndex", "%s deleteByNewAnalyseItem cost[%d]", d(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime2));
            } else {
                List list4 = this.f271611e;
                if (list4 == null) {
                    throw new AssertionError();
                }
                boolean z18 = x8.f182599a;
                long jElapsedRealtime3 = SystemClock.elapsedRealtime();
                int size4 = list4.size();
                Iterator it11 = list4.iterator();
                int i19 = 0;
                while (it11.hasNext()) {
                    ko1.c cVar = (ko1.c) it11.next();
                    if (cancellationSignal.isCanceled()) {
                        break;
                    }
                    if (iArr != null) {
                        arrayList = new ArrayList(cVar.f291863h.size());
                        Iterator it12 = cVar.f291863h.iterator();
                        while (it12.hasNext()) {
                            xl1.h hVar2 = (xl1.h) it12.next();
                            Iterator it13 = it11;
                            if (xl1.h.F0(iArr, hVar2.field_msgSubType)) {
                                arrayList.add(hVar2);
                            }
                            it11 = it13;
                        }
                        it = it11;
                    } else {
                        it = it11;
                        arrayList = cVar.f291863h;
                    }
                    c(arrayList);
                    i19++;
                    if (kVar != null) {
                        kVar.D2(i19, size4);
                    }
                    it11 = it;
                }
                if (kVar != null) {
                    kVar.e6(cancellationSignal.isCanceled(), this.f271619p);
                }
                m2.j("MicroMsg.DeleteFileByWxIndex", "%s deleteByGroups cost[%d]", d(), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime3));
            }
        }
        l0 l0Var = l0.f271564a;
        m2.j("MicroMsg.CompressOriginalMediaService", "wakeTaskManually", null);
        l0.f271568e = false;
        l0Var.n();
        q7.g("image2", true);
        q7.g("video", true);
        q7.g("voice2", true);
        q7.g(str, true);
        q7.g(str2, true);
        q7.g(str3, true);
        q7.g(str4, true);
    }
}
