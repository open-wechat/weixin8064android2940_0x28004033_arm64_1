package nt0;

import java.util.Collections;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public class hd implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        yc.f314557a.clear();
        com.tencent.mm.sdk.platformtools.r4 r4VarS = jd.s("xagreement_test_configs");
        if (r4VarS != null && r4VarS.b() != null && r4VarS.b().length > 0) {
            for (String str : r4VarS.b()) {
                int i16 = r4VarS.getInt(str, -1);
                if ("test_xagreement_id".equals(str)) {
                    id.f314271a = i16;
                } else {
                    if (yc.f314557a == Collections.EMPTY_MAP) {
                        yc.f314557a = new ConcurrentHashMap();
                    }
                    yc.f314557a.put(str, Integer.valueOf(i16));
                }
            }
        }
        int i17 = id.f314271a;
        if (i17 != -1) {
            jd.t(i17);
            ((ConcurrentHashMap) ed.f314204b.f314205a).clear();
        }
    }
}
