package ja3;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class s implements Runnable {

    /* renamed from: d */
    public boolean f278968d = true;

    /* renamed from: e */
    public final /* synthetic */ t f278969e;

    public s(t tVar, r rVar) {
        this.f278969e = tVar;
    }

    @Override // java.lang.Runnable
    public void run() throws InterruptedException {
        t tVar = this.f278969e;
        m2.j("MicroMsg.Music.QQMusicPlayer", "start run play progress task", null);
        while (!this.f278968d) {
            try {
                if (tVar.f278971l != null && tVar.i() && !tVar.D() && tVar.A(tVar.f278970k) && tVar.f278971l != null && tVar.i()) {
                    int currentPosition = (int) tVar.f278971l.getCurrentPosition();
                    int duration = tVar.f278971l.getDuration();
                    if (currentPosition > 0 && duration > 0) {
                        Iterator it = tVar.f278928j.iterator();
                        while (it.hasNext()) {
                            ((com.tencent.mm.plugin.music.player.base.k) it.next()).a(currentPosition, duration);
                        }
                    }
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.Music.QQMusicPlayer", "PlayProgressTask run exception:" + e16.getMessage(), null);
            }
            try {
                Thread.sleep(200L);
            } catch (InterruptedException unused) {
            }
        }
    }
}
