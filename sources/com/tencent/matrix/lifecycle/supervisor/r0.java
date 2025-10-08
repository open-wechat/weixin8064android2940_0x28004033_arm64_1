package com.tencent.matrix.lifecycle.supervisor;

import android.os.Process;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f34282a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f34283b;

    public r0() {
        oh5.i iVar = oh5.i.f319903d;
        this.f34282a = oh5.h.b(iVar, q0.f34279d);
        this.f34283b = oh5.h.b(iVar, p0.f34276d);
    }

    public final boolean a() {
        boolean z16;
        oh5.g gVar = this.f34282a;
        if (((ConcurrentHashMap) gVar.getValue()).isEmpty()) {
            return true;
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) gVar.getValue();
        if (concurrentHashMap.isEmpty()) {
            z16 = true;
        } else {
            Iterator it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                if (!(((Number) ((Map.Entry) it.next()).getKey()).intValue() == Process.myPid())) {
                    z16 = false;
                    break;
                }
            }
            z16 = true;
        }
        return z16;
    }

    public final ProcessToken b(int i16) {
        ProcessToken processToken = (ProcessToken) ((ConcurrentHashMap) this.f34282a.getValue()).remove(Integer.valueOf(i16));
        if (processToken != null) {
            ((ConcurrentHashMap) this.f34283b.getValue()).remove(processToken.f34206f);
            return processToken;
        }
        throw new IllegalStateException("token with pid=" + i16 + " not found");
    }
}
