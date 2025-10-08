package nb4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class w implements h63.c {

    /* renamed from: a */
    public final /* synthetic */ x f309741a;

    public w(x xVar) {
        this.f309741a = xVar;
    }

    @Override // h63.c
    public void a(int i16, int i17, int i18) {
        m2.j("MicroMsg.VLogVideoPlayer", this.f309741a.hashCode() + " video size changed size[%d, %d] degrees[%d]", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }

    @Override // h63.c
    public void onCompletion() {
    }

    @Override // h63.c
    public void onError(int i16, int i17) {
        m2.j("MicroMsg.VLogVideoPlayer", this.f309741a.hashCode() + " onError what:" + i16 + " error :" + i17, null);
    }

    @Override // h63.c
    public void onPrepared() {
        m2.j("MicroMsg.VLogVideoPlayer", this.f309741a.hashCode() + " onPrepared, canPlaying:" + this.f309741a.f309748v + ", notify all", null);
        this.f309741a.f309749w = true;
        x xVar = this.f309741a;
        synchronized (xVar.f309746t) {
            try {
                m2.j("MicroMsg.VLogVideoPlayer", xVar.hashCode() + " onPrepared notifyAll", null);
                xVar.f309746t.notifyAll();
            } catch (Exception e16) {
                m2.n("MicroMsg.VLogVideoPlayer", e16, "prepare lock notify error", new Object[0]);
            }
        }
    }

    @Override // h63.c
    public void onSeekComplete() {
        this.f309741a.hashCode();
        h63.j jVar = this.f309741a.f309744r;
        if (jVar != null) {
            jVar.d();
        }
        x xVar = this.f309741a;
        synchronized (xVar.f309747u) {
            try {
                m2.j("MicroMsg.VLogVideoPlayer", xVar.hashCode() + " player seek notifyAll", null);
                xVar.f309747u.notifyAll();
            } catch (Exception e16) {
                m2.n("MicroMsg.VLogVideoPlayer", e16, xVar.hashCode() + " notify seekLock error", new Object[0]);
            }
        }
    }
}
