package v93;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f380418d;

    public m(i iVar) {
        this.f380418d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        m2.j("MicroMsg.Audio.AudioPlayerMgr", "stopAudioDelayRunnable, run", null);
        i iVar = this.f380418d;
        Iterator it = iVar.f380394f.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (iVar.p(str) == 0) {
                iVar.y(str);
            }
        }
    }
}
