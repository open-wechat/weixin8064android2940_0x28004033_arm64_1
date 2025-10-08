package s65;

import com.tencent.mm.cache.ArtistCacheManager;
import java.util.Iterator;

/* loaded from: classes13.dex */
public class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f352579d;

    public p(h hVar) {
        this.f352579d = hVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        qq4.n nVar = (qq4.n) this.f352579d.getPresenter();
        nVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DrawingPresenter", "[onAttachedToWindow]", null);
        if (nVar.f339151w) {
            return;
        }
        nVar.f339151w = true;
        Iterator it = nVar.f339132d.iterator();
        while (it.hasNext()) {
            gk.b bVar = (gk.b) it.next();
            if (ArtistCacheManager.a().d(bVar.m())) {
                bVar.s();
                bVar.D(true);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.DrawingPresenter", "[onAttachedToWindow] %s is revert onAlive!", bVar.m());
            }
        }
        if (nVar.f339129a.getBaseBoardView().e()) {
            nVar.f339129a.getBaseBoardView().a();
            nVar.f339129a.getBaseBoardView().invalidate();
        }
    }
}
