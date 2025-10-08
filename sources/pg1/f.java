package pg1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import rg0.j1;

/* loaded from: classes7.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f326988d;

    /* renamed from: e */
    public final /* synthetic */ j f326989e;

    /* renamed from: f */
    public final /* synthetic */ int f326990f;

    /* renamed from: g */
    public final /* synthetic */ k f326991g;

    public f(k kVar, long j16, j jVar, int i16) {
        this.f326991g = kVar;
        this.f326988d = j16;
        this.f326989e = jVar;
        this.f326990f = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        j1.b().c();
        Integer numValueOf = Integer.valueOf(k.f327003f);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.BakOldTempDbModel", "initTempDB, initTempDBCount:%d  timediff:%d ", numValueOf, Long.valueOf(System.currentTimeMillis() - this.f326988d));
        k.f327003f++;
        j1.e().g(new e(this));
    }
}
