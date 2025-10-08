package pg1;

import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Runnable f326993d;

    /* renamed from: e */
    public final /* synthetic */ k f326994e;

    public h(k kVar, Runnable runnable) {
        this.f326994e = kVar;
        this.f326993d = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.BakOldTempDbModel", "bakoldRecoverFromTempDb closeTempDB ok", null);
        m2.b();
        j1.e().g(new g(this));
    }
}
