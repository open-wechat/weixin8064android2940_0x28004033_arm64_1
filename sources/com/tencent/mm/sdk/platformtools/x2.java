package com.tencent.mm.sdk.platformtools;

import android.os.SystemClock;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes11.dex */
public class x2 {

    /* renamed from: f */
    public static int f182577f;

    /* renamed from: h */
    public static w2 f182579h;

    /* renamed from: j */
    public static boolean f182581j;

    /* renamed from: a */
    public final int f182582a;

    /* renamed from: b */
    public final boolean f182583b;

    /* renamed from: c */
    public long f182584c = 0;

    /* renamed from: d */
    public long f182585d = 0;

    /* renamed from: e */
    public final v2 f182586e;

    /* renamed from: g */
    public static final Map f182578g = new HashMap();

    /* renamed from: i */
    public static boolean f182580i = false;

    public x2(v2 v2Var, boolean z16) {
        nh5.a.g("bumper not initialized", f182580i);
        this.f182586e = v2Var;
        this.f182583b = z16;
        if (f182577f >= 8192) {
            f182577f = 0;
        }
        int i16 = f182577f + 1;
        f182577f = i16;
        this.f182582a = i16;
    }

    public static long a() {
        w2 w2Var;
        boolean z16;
        f182581j = false;
        LinkedList linkedList = new LinkedList();
        HashSet hashSet = new HashSet();
        Map map = f182578g;
        hashSet.addAll(((HashMap) map).keySet());
        Iterator it = hashSet.iterator();
        long j16 = Database.DictDefaultMatchValue;
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            x2 x2Var = (x2) ((HashMap) map).get(num);
            if (x2Var != null) {
                long j17 = x2Var.f182584c;
                boolean z17 = x8.f182599a;
                long jElapsedRealtime = SystemClock.elapsedRealtime() - j17;
                if (jElapsedRealtime < 0) {
                    jElapsedRealtime = 0;
                }
                long j18 = x2Var.f182585d;
                if (jElapsedRealtime > j18) {
                    u34.f0 f0Var = ((u34.d0) x2Var.f182586e).f369591a;
                    if (f0Var.f369600i == 0 || x8.K0(f0Var.f369599h)) {
                        m2.s("MicroMsg.TalkRoomServer", "talkNoopTimer error: roomId %d, talkUsername %s", Integer.valueOf(f0Var.f369600i), f0Var.f369599h);
                        f0Var.f369610v = null;
                        z16 = false;
                    } else {
                        String str = f0Var.f369599h;
                        nt0.n8.e().g(new v34.e(str, f0Var.f369600i, f0Var.f369601m, f0Var.l(str)));
                        z16 = true;
                    }
                    if (z16 && x2Var.f182583b) {
                        j16 = x2Var.f182585d;
                    } else {
                        linkedList.add(num);
                    }
                    x2Var.f182584c = SystemClock.elapsedRealtime();
                } else if (j18 - jElapsedRealtime < j16) {
                    j16 = j18 - jElapsedRealtime;
                }
            }
        }
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            ((HashMap) map).remove(linkedList.get(i16));
        }
        if (!f182581j && j16 == Database.DictDefaultMatchValue && (w2Var = f182579h) != null) {
            w2Var.cancel();
        }
        return j16;
    }

    public void finalize() throws Throwable {
        ((HashMap) f182578g).remove(Integer.valueOf(this.f182582a));
        super.finalize();
    }
}
