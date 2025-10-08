package y42;

import android.content.Context;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import sf2.j5;
import wq4.al2;
import wq4.w26;

/* loaded from: classes2.dex */
public final class i0 extends d05.o0 {

    /* renamed from: w */
    public static int f429558w;

    /* renamed from: x */
    public static long f429559x;

    /* renamed from: f */
    public kotlinx.coroutines.q2 f429562f;

    /* renamed from: g */
    public di5.a f429563g;

    /* renamed from: v */
    public static final u f429557v = new u(null);

    /* renamed from: y */
    public static final Map f429560y = ph5.c1.j(new oh5.l(33, 1), new oh5.l(59, 60), new oh5.l(22, 9), new oh5.l(26, 27), new oh5.l(81, 96), new oh5.l(35, 2), new oh5.l(24, 21), new oh5.l(138, Integer.valueOf(x51.f.CTRL_INDEX)));

    /* renamed from: e */
    public final a52.a f429561e = new a52.a(new d0(this));

    /* renamed from: h */
    public final ConcurrentHashMap f429564h = new ConcurrentHashMap();

    /* renamed from: i */
    public final ConcurrentHashMap f429565i = new ConcurrentHashMap();

    /* renamed from: m */
    public final ConcurrentHashMap f429566m = new ConcurrentHashMap();

    /* renamed from: n */
    public final ConcurrentHashMap f429567n = new ConcurrentHashMap();

    /* renamed from: o */
    public final ConcurrentHashMap f429568o = new ConcurrentHashMap();

    /* renamed from: p */
    public final ConcurrentHashMap f429569p = new ConcurrentHashMap();

    /* renamed from: q */
    public final ConcurrentHashMap f429570q = new ConcurrentHashMap();

    /* renamed from: r */
    public final ConcurrentHashMap f429571r = new ConcurrentHashMap();

    /* renamed from: s */
    public final ConcurrentHashMap f429572s = new ConcurrentHashMap();

    /* renamed from: t */
    public final ConcurrentHashMap f429573t = new ConcurrentHashMap();

    /* renamed from: u */
    public final ConcurrentHashMap f429574u = new ConcurrentHashMap();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:103:0x00ff  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void A3(y42.i0 r32, java.util.List r33, java.util.HashMap r34) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.i0.A3(y42.i0, java.util.List, java.util.HashMap):void");
    }

    public static final void B3(i0 i0Var, int i16, int i17, String str, List list, String str2) {
        ArrayList arrayList;
        i0Var.getClass();
        StringBuilder sb6 = new StringBuilder("[request] scene=");
        sb6.append(i16);
        sb6.append(" commentScene=");
        sb6.append(i17);
        sb6.append(" feedId=");
        sb6.append(str);
        sb6.append(' ');
        sb6.append(str2);
        sb6.append('=');
        if (list != null) {
            arrayList = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                FinderJumpInfo finderJumpInfo = (FinderJumpInfo) it.next();
                StringBuilder sb7 = new StringBuilder("jump_id=");
                sb7.append(finderJumpInfo.getJump_id());
                sb7.append("#jump_type=");
                sb7.append(finderJumpInfo.getJumpinfo_type());
                sb7.append("#business_type=");
                sb7.append(finderJumpInfo.getBusiness_type());
                sb7.append("#wording=");
                sb7.append(finderJumpInfo.getWording());
                sb7.append("#style=");
                LinkedList<w26> style = finderJumpInfo.getStyle();
                kotlin.jvm.internal.o.f(style, "getStyle(...)");
                ArrayList arrayList2 = new ArrayList(ph5.d0.q(style, 10));
                for (w26 w26Var : style) {
                    arrayList2.add("pos=" + w26Var.getInteger(1) + "#style=" + w26Var.getInteger(2) + "#screen=" + w26Var.getInteger(0));
                }
                sb7.append(arrayList2);
                arrayList.add(sb7.toString());
            }
        } else {
            arrayList = null;
        }
        sb6.append(arrayList);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedGlobalJumperUIC", sb6.toString(), null);
    }

    public static void P3(i0 i0Var, FinderObject feed, int i16, al2 al2Var, int i17, com.tencent.mm.protobuf.g gVar, int i18, Object obj) {
        al2 al2Var2 = (i18 & 4) != 0 ? null : al2Var;
        int i19 = (i18 & 8) != 0 ? 0 : i17;
        com.tencent.mm.protobuf.g gVar2 = (i18 & 16) != 0 ? null : gVar;
        i0Var.getClass();
        kotlin.jvm.internal.o.g(feed, "feed");
        i0Var.O3(ph5.b0.c(FinderItem.Companion.a(feed, 0)), i16, al2Var2, i19, gVar2);
    }

    public static /* synthetic */ void Q3(i0 i0Var, List list, int i16, al2 al2Var, int i17, com.tencent.mm.protobuf.g gVar, int i18, Object obj) {
        al2 al2Var2 = (i18 & 4) != 0 ? null : al2Var;
        if ((i18 & 8) != 0) {
            i17 = 0;
        }
        i0Var.O3(list, i16, al2Var2, i17, (i18 & 16) != 0 ? null : gVar);
    }

    public final void C3(HashMap map, int i16, LinkedList linkedList) {
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        if (((Boolean) a20.f118939a.R().p()).booleanValue()) {
            ph5.g0.t(linkedList, new w(new v(i16), i16));
        }
        Integer numValueOf = Integer.valueOf(i16);
        Object linkedList2 = map.get(numValueOf);
        if (linkedList2 == null) {
            linkedList2 = new LinkedList();
            map.put(numValueOf, linkedList2);
        }
        ((LinkedList) linkedList2).addAll(linkedList);
    }

    public final androidx.lifecycle.j0 D3(long j16) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.f429572s;
        Long lValueOf = Long.valueOf(j16);
        Object j0Var = concurrentHashMap.get(lValueOf);
        if (j0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (j0Var = new androidx.lifecycle.j0()))) != null) {
            j0Var = objPutIfAbsent;
        }
        return (androidx.lifecycle.j0) j0Var;
    }

    public final androidx.lifecycle.j0 E3(long j16, long j17, int i16) {
        ConcurrentHashMap concurrentHashMap = this.f429565i;
        Integer num = (Integer) f429560y.get(Integer.valueOf(i16));
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue > 0) {
            i16 = iIntValue;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('#');
        sb6.append(j17);
        sb6.append('#');
        sb6.append(i16);
        String string = sb6.toString();
        Object z2Var = concurrentHashMap.get(string);
        if (z2Var == null) {
            a20 a20Var = a20.f118939a;
            z2Var = ((Boolean) ((o32.g) ((oh5.n) a20.I8).getValue()).p()).booleanValue() ? new z2() : new androidx.lifecycle.j0();
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(string, z2Var);
            if (objPutIfAbsent != null) {
                z2Var = objPutIfAbsent;
            }
        }
        return (androidx.lifecycle.j0) z2Var;
    }

    public final androidx.lifecycle.j0 F3(long j16) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.f429571r;
        Long lValueOf = Long.valueOf(j16);
        Object j0Var = concurrentHashMap.get(lValueOf);
        if (j0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (j0Var = new androidx.lifecycle.j0()))) != null) {
            j0Var = objPutIfAbsent;
        }
        return (androidx.lifecycle.j0) j0Var;
    }

    public final androidx.lifecycle.j0 G3(long j16) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.f429567n;
        Long lValueOf = Long.valueOf(j16);
        Object j0Var = concurrentHashMap.get(lValueOf);
        if (j0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (j0Var = new androidx.lifecycle.j0()))) != null) {
            j0Var = objPutIfAbsent;
        }
        return (androidx.lifecycle.j0) j0Var;
    }

    public final androidx.lifecycle.j0 I3(long j16, int i16) {
        ConcurrentHashMap concurrentHashMap = this.f429564h;
        String strA = f429557v.a(j16, i16);
        Object z2Var = concurrentHashMap.get(strA);
        if (z2Var == null) {
            a20 a20Var = a20.f118939a;
            z2Var = ((Boolean) ((o32.g) ((oh5.n) a20.I8).getValue()).p()).booleanValue() ? new z2() : new androidx.lifecycle.j0();
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(strA, z2Var);
            if (objPutIfAbsent != null) {
                z2Var = objPutIfAbsent;
            }
        }
        return (androidx.lifecycle.j0) z2Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final FinderJumpInfo J3(Context context, long j16, int i16) {
        kotlin.jvm.internal.o.g(context, "context");
        if (j16 != 0 && i16 != 0) {
            if (context instanceof androidx.lifecycle.y) {
            }
            Set set = (Set) I3(j16, i16).getValue();
            if (set != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : set) {
                    int i17 = ((t) obj).f429707c;
                    if (i17 == 6 || i17 == 7) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    for (FinderJumpInfo finderJumpInfo : ((t) it.next()).f429708d) {
                        if (finderJumpInfo.getBusiness_type() == 21 || finderJumpInfo.getBusiness_type() == 61) {
                            return finderJumpInfo;
                        }
                    }
                }
            }
        }
        return null;
    }

    public final androidx.lifecycle.j0 K3(long j16) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.f429568o;
        Long lValueOf = Long.valueOf(j16);
        Object j0Var = concurrentHashMap.get(lValueOf);
        if (j0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (j0Var = new androidx.lifecycle.j0()))) != null) {
            j0Var = objPutIfAbsent;
        }
        return (androidx.lifecycle.j0) j0Var;
    }

    public final androidx.lifecycle.j0 L3(long j16) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.f429574u;
        Long lValueOf = Long.valueOf(j16);
        Object j0Var = concurrentHashMap.get(lValueOf);
        if (j0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (j0Var = new androidx.lifecycle.j0()))) != null) {
            j0Var = objPutIfAbsent;
        }
        return (androidx.lifecycle.j0) j0Var;
    }

    public final androidx.lifecycle.j0 M3(long j16) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.f429570q;
        Long lValueOf = Long.valueOf(j16);
        Object j0Var = concurrentHashMap.get(lValueOf);
        if (j0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (j0Var = new androidx.lifecycle.j0()))) != null) {
            j0Var = objPutIfAbsent;
        }
        return (androidx.lifecycle.j0) j0Var;
    }

    public final androidx.lifecycle.j0 N3(long j16) {
        Object objPutIfAbsent;
        ConcurrentHashMap concurrentHashMap = this.f429566m;
        Long lValueOf = Long.valueOf(j16);
        Object j0Var = concurrentHashMap.get(lValueOf);
        if (j0Var == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(lValueOf, (j0Var = new androidx.lifecycle.j0()))) != null) {
            j0Var = objPutIfAbsent;
        }
        return (androidx.lifecycle.j0) j0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void O3(java.util.List r19, int r20, wq4.al2 r21, int r22, com.tencent.mm.protobuf.g r23) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y42.i0.O3(java.util.List, int, wq4.al2, int, com.tencent.mm.protobuf.g):void");
    }

    public final void R3(List list, int i16) {
        if (list == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            j5 j5Var = (j5) it.next();
            FinderItem feedObject = j5Var instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var).getFeedObject() : null;
            if (feedObject != null) {
                arrayList.add(feedObject);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            Object next = it5.next();
            FinderItem finderItem = (FinderItem) next;
            long id6 = finderItem.getId();
            a52.a aVar = this.f429561e;
            a52.b bVar = (a52.b) aVar.f1221b.get(Long.valueOf(id6));
            long j16 = (bVar == null || bVar.f1223b == 1) ? 0L : bVar.f1222a;
            boolean z16 = j16 != 0 && kc.a() - j16 > 30000;
            if (z16) {
                a52.b bVar2 = (a52.b) aVar.f1221b.get(Long.valueOf(finderItem.getId()));
                if (bVar2 != null) {
                    bVar2.f1223b = 1;
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedGlobalJumperUIC", "requestFeedsByCacheFilter refreshTime:" + j16 + " delta:" + (kc.a() - j16) + " isRefresh:" + z16, null);
            if (z16) {
                arrayList2.add(next);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedGlobalJumperUIC", "requestFeedsByCacheFilter: size:" + arrayList2.size(), null);
        if (!arrayList2.isEmpty()) {
            Q3(this, arrayList2, i16, null, 0, null, 28, null);
        }
    }

    public final void S3(List list, int i16) {
        if (list == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            j5 j5Var = (j5) it.next();
            FinderItem feedObject = j5Var instanceof BaseFinderFeed ? ((BaseFinderFeed) j5Var).getFeedObject() : null;
            if (feedObject != null) {
                arrayList.add(feedObject);
            }
        }
        Q3(this, arrayList, i16, null, 0, null, 28, null);
    }
}
