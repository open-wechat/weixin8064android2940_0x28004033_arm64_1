package df;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tav.core.AssetExtension;

/* loaded from: classes8.dex */
public class c implements af.u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f210872a;

    public c(b bVar) {
        this.f210872a = bVar;
    }

    @Override // af.u
    public void h() {
        m2.j(this.f210872a.w(), "playVideo, JustPlayAudio getAndSet: false", null);
        if (this.f210872a.T.getAndSet(false) || b.f210827p0) {
            this.f210872a.L(new Runnable() { // from class: df.c$$a
                @Override // java.lang.Runnable
                public final void run() {
                    b bVar = this.f210873d.f210872a;
                    if (bVar.T.get()) {
                        m2.j(bVar.w(), "ignore playVideo in liveThread", null);
                        return;
                    }
                    a aVar = bVar.f210833i;
                    if (aVar != null) {
                        aVar.setSurface(bVar.f210831g);
                        if (bVar.f210833i.isPlaying()) {
                            return;
                        }
                        bVar.f210833i.r(AssetExtension.SCENE_PLAY, null);
                    }
                }
            });
        } else {
            m2.j(this.f210872a.w(), "ignore playVideo", null);
        }
    }

    @Override // af.u
    public void j() {
        b bVar = this.f210872a;
        m2.j(bVar.w(), "playAudio, JustPlayAudio getAndSet: true", null);
        if (bVar.T.getAndSet(true)) {
            m2.j(bVar.w(), "ignore playAudio", null);
            return;
        }
        Runnable runnable = new Runnable() { // from class: df.c$$b
            @Override // java.lang.Runnable
            public final void run() {
                final c cVar = this.f210874d;
                cVar.getClass();
                cVar.f210872a.L(new Runnable() { // from class: df.c$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        a aVar;
                        b bVar2 = cVar.f210872a;
                        if (bVar2.T.get() && (aVar = bVar2.f210833i) != null) {
                            aVar.setSurface(null);
                            if (bVar2.f210833i.isPlaying()) {
                                return;
                            }
                            bVar2.f210833i.r(AssetExtension.SCENE_PLAY, null);
                        }
                    }
                });
            }
        };
        bVar.getClass();
        bVar.x(new g(bVar, runnable));
    }
}
