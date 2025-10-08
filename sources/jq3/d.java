package jq3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.yf5;

/* loaded from: classes15.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f282215d;

    /* renamed from: e */
    public final /* synthetic */ boolean f282216e;

    /* renamed from: f */
    public final /* synthetic */ f f282217f;

    public d(f fVar, boolean z16, boolean z17) {
        this.f282217f = fVar;
        this.f282215d = z16;
        this.f282216e = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f282215d;
        boolean z17 = this.f282216e;
        f fVar = this.f282217f;
        if (z16) {
            f.a(fVar, null, -1L, z17);
            return;
        }
        if (!fVar.f282231i) {
            m2.s("MicroMsg.MusicFingerPrintRecorder", "tryCallBack netscen not return.", null);
            return;
        }
        if (fVar.f282235p != null) {
            m2.s("MicroMsg.MusicFingerPrintRecorder", "tryCallBack device not ready!", null);
            return;
        }
        j jVar = fVar.f282232m;
        if (jVar == null) {
            f.a(fVar, null, -1L, z17);
            return;
        }
        yf5 yf5VarK = jVar.K();
        j jVar2 = fVar.f282232m;
        jVar2.getClass();
        boolean z18 = x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jVar2.f282266e;
        if (j16 > 0 && j16 < jCurrentTimeMillis) {
            jCurrentTimeMillis = j16;
        }
        f.a(fVar, yf5VarK, jCurrentTimeMillis, z17);
    }
}
