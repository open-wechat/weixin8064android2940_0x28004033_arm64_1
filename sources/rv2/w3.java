package rv2;

import com.tencent.mm.plugin.game.media.GameVideoDownloadUI;

/* loaded from: classes10.dex */
public class w3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final dm.n f350014d;

    public w3(GameVideoDownloadUI gameVideoDownloadUI, dm.n nVar) {
        this.f350014d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        dm.n nVar = this.f350014d;
        if (nVar != null) {
            ((gb0.e1) ((hb0.n0) bv4.n0.c(hb0.n0.class))).getClass();
            aw0.m2.ga().d(nVar, false);
        }
    }
}
