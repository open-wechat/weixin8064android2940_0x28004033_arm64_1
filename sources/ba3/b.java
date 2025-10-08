package ba3;

import com.tencent.mm.plugin.music.player.base.i;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import ja3.m;
import ja3.n;
import ja3.o;
import ja3.p;

/* loaded from: classes9.dex */
public class b implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final int f13911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d f13912e;

    public b(d dVar, int i16) {
        this.f13912e = dVar;
        this.f13911d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f13912e.f13923q;
        if (cVar != null) {
            o oVar = (o) cVar;
            p pVar = oVar.f278957a;
            int i16 = this.f13911d;
            if (i16 != 1) {
                if (i16 == -2 || i16 == 5 || i16 == 19) {
                    x3.h(new m(oVar, i16));
                    return;
                } else {
                    if (i16 == -1 || i16 == 6 || i16 == 4) {
                        x3.h(new n(oVar));
                        p.w(pVar, pVar.f278958k, i16);
                        return;
                    }
                    return;
                }
            }
            d dVar = pVar.f278960m;
            if (dVar == null || pVar.f278963p || pVar.f278959l == null) {
                return;
            }
            pVar.f278959l.j(pa3.c.c(dVar.f13914e.f272608e, dVar.f13918i));
            if (pVar.t(pVar.f278958k) && !pVar.s()) {
                m2.e("MicroMsg.Music.MusicPlayer", "request focus error", null);
                return;
            }
            m2.j("MicroMsg.Music.MusicPlayer", "startPlay", null);
            try {
                i iVar = pVar.f278959l;
                if (iVar != null) {
                    iVar.h();
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.Music.MusicPlayer", e16, "startPlay", new Object[0]);
            }
            pVar.f278963p = true;
            pVar.f278961n = false;
        }
    }
}
