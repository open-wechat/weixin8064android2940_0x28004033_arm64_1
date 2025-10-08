package wi3;

import com.tencent.mm.sdk.platformtools.m2;
import kn0.s;

/* loaded from: classes13.dex */
public final class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f392235d;

    /* renamed from: e */
    public final /* synthetic */ l f392236e;

    public f(boolean z16, l lVar) {
        this.f392235d = z16;
        this.f392236e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("initProvider reCreate:");
        boolean z16 = this.f392235d;
        sb6.append(z16);
        sb6.append(" mediaRecorder:");
        l lVar = this.f392236e;
        sb6.append(lVar.f392251o);
        m2.j("MicroMsg.CameraKitRecorder", sb6.toString(), null);
        if (z16 || lVar.f392251o == null) {
            s sVar = lVar.f392251o;
            if (sVar != null) {
                sVar.cancel();
            }
            s sVar2 = lVar.f392251o;
            if (sVar2 != null) {
                sVar2.clear();
            }
            l.d(lVar);
        }
    }
}
