package ld2;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import qb2.nc;

/* loaded from: classes3.dex */
public final class h0 {

    /* renamed from: b */
    public static xd2.m f297652b = null;

    /* renamed from: c */
    public static long f297653c = -1;

    /* renamed from: d */
    public static int f297654d = 0;

    /* renamed from: e */
    public static boolean f297655e = false;

    /* renamed from: f */
    public static int f297656f = -1;

    /* renamed from: g */
    public static boolean f297657g;

    /* renamed from: h */
    public static long f297658h;

    /* renamed from: a */
    public static final h0 f297651a = new h0();

    /* renamed from: i */
    public static h2 f297659i = new h2(0, null, 3, null);

    /* renamed from: j */
    public static final ArrayList f297660j = new ArrayList();

    /* renamed from: k */
    public static final Set f297661k = new LinkedHashSet();

    /* renamed from: l */
    public static final ArrayList f297662l = new ArrayList();

    public final void a(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSlideStatusReport", "clear from=" + str, null);
        Set set = f297661k;
        synchronized (set) {
            set.clear();
        }
        ArrayList arrayList = f297660j;
        synchronized (arrayList) {
            arrayList.clear();
        }
        ArrayList arrayList2 = f297662l;
        synchronized (arrayList2) {
            arrayList2.clear();
        }
        f297659i = new h2(0L, null, 3, null);
        f297658h = 0L;
        f297653c = -1L;
        f297655e = false;
        f297656f = -1;
        f297652b = null;
        f297654d = 0;
        f297657g = false;
    }

    public final int b() {
        xd2.m mVarC;
        xd2.n nVar = nc.D;
        int iD = nVar != null ? nVar.d() : 0;
        xd2.n nVar2 = nc.D;
        if (nVar2 == null || (mVarC = nVar2.c()) == null) {
            return 0;
        }
        xd2.n nVar3 = nc.D;
        boolean zContains = nVar3 != null ? nVar3.f422708d.contains(mVarC) : false;
        xd2.n nVar4 = nc.D;
        int size = nVar4 != null ? nVar4.f422708d.size() : 0;
        StringBuilder sb6 = new StringBuilder("getCurSelectedOffsetPos historyLiveSize=");
        sb6.append(size);
        sb6.append(" isHistoryLive=");
        sb6.append(zContains);
        sb6.append(" curPos=");
        sb6.append(iD);
        sb6.append(" offsetPos=");
        int i16 = iD - size;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSlideStatusReport", sb6.toString(), null);
        if (zContains) {
            return -1;
        }
        return i16 >= 0 ? i16 : 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(int r16, ni0.s r17) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.h0.c(int, ni0.s):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:190:0x017e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.content.Context r27, wq4.sb5 r28, xd2.m r29, ei0.v0 r30) {
        /*
            Method dump skipped, instructions count: 948
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ld2.h0.d(android.content.Context, wq4.sb5, xd2.m, ei0.v0):void");
    }
}
