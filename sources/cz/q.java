package cz;

import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import rd5.t0;

/* loaded from: classes8.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s f206970d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f206971e;

    public q(s sVar, String str) {
        this.f206970d = sVar;
        this.f206971e = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        s sVar = this.f206970d;
        String str = this.f206971e;
        sVar.getClass();
        if (str.length() == 0) {
            return;
        }
        k kVar = (k) ((LinkedHashMap) sVar.f206975c).get(str);
        if (kVar == null) {
            sVar.f206975c.put(str, new k(str));
            kVar = (k) ((LinkedHashMap) sVar.f206975c).get(str);
            if (kVar == null) {
                return;
            }
        }
        j jVar = kVar.f206957c;
        if (jVar == j.f206950e) {
            return;
        }
        if (jVar == j.f206951f) {
            sVar.f206975c.put(str, new k(str));
        }
        if ((kVar.f206957c == j.f206952g) && SystemClock.elapsedRealtime() - kVar.f206956b > 3600000) {
            sVar.f206975c.put(str, new k(str));
        }
        if (((ArrayList) sVar.a()).size() > 10) {
            sVar.b();
            return;
        }
        de5.c cVar = sVar.f206976d;
        if (cVar != null) {
            cVar.cancel(false);
        }
        sVar.f206976d = ((t0) t0.f344539d).k(new r(sVar), 500L, "EcsWeShopInfoUpdater");
    }
}
