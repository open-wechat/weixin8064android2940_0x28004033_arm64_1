package v93;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes13.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f380419d;

    public n(i iVar) {
        this.f380419d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar;
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "releaseAudioDelayRunnable, run", null);
        Iterator it = this.f380419d.f380394f.iterator();
        boolean z16 = false;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (this.f380419d.p(str) == 0) {
                i iVar2 = this.f380419d;
                iVar2.getClass();
                m2.j("MicroMsg.Audio.AudioPlayerMgr", "destroyAllAudioPlayersAndSaveState, appId:%s", str);
                synchronized (iVar2.f380404p) {
                    LinkedList linkedList = (LinkedList) iVar2.f380396h.get(str);
                    if (linkedList == null || linkedList.size() == 0) {
                        m2.e("MicroMsg.Audio.AudioPlayerMgr", "there is no audioIds and players for this appId to stop", null);
                    } else {
                        Iterator it5 = linkedList.iterator();
                        while (it5.hasNext()) {
                            String str2 = (String) it5.next();
                            if (iVar2.B.f(str2)) {
                                iVar2.B.r(str2);
                            }
                            d0 d0Var = (d0) iVar2.f380390b.remove(str2);
                            iVar2.f380391c.remove(str2);
                            if (d0Var != null) {
                                iVar2.O(str2, d0Var);
                                m2.j("MicroMsg.Audio.AudioPlayerMgr", "destroy player", null);
                                if (d0Var.f380367i) {
                                    iVar2.k(str2, d0Var);
                                } else {
                                    iVar2.k(str2, d0Var);
                                }
                            }
                        }
                        Iterator it6 = linkedList.iterator();
                        while (it6.hasNext()) {
                            String str3 = (String) it6.next();
                            if (iVar2.B.f(str3)) {
                                iVar2.B.r(str3);
                            }
                            d0 d0Var2 = (d0) iVar2.f380392d.remove(str3);
                            iVar2.f380393e.remove(str3);
                            if (d0Var2 != null) {
                                iVar2.O(str3, d0Var2);
                                m2.j("MicroMsg.Audio.AudioPlayerMgr", "destroy recycled player", null);
                                if (d0Var2.f380367i) {
                                    iVar2.k(str3, d0Var2);
                                } else {
                                    iVar2.k(str3, d0Var2);
                                }
                            }
                        }
                    }
                }
                z16 = true;
            }
        }
        if (z16) {
            return;
        }
        synchronized (this.f380419d.f380404p) {
            iVar = this.f380419d;
            iVar.f380405q = true;
        }
        iVar.f380407s = System.currentTimeMillis();
        x3.i(this.f380419d.P, 1800000L);
    }
}
