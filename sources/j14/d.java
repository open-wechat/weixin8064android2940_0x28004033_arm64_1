package j14;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public class d implements Runnable {
    public d(e eVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        if (jd5.b.c()) {
            return;
        }
        m2.j("MicroMsg.SoterInitManager", "bind service timeout, reinit", null);
        h.a(false, true, new c(this));
    }
}
