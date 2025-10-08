package dj4;

import com.tencent.mm.plugin.webview.fts.ui.FtsWebVideoView;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class h implements oq3.e {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FtsWebVideoView f212002d;

    public h(FtsWebVideoView ftsWebVideoView) {
        this.f212002d = ftsWebVideoView;
    }

    @Override // oq3.e
    public void a(int i16) {
        m2.j("MicroMsg.FtsWebVideoView", "onSeekTo %d", Integer.valueOf(i16));
        FtsWebVideoView ftsWebVideoView = this.f212002d;
        ftsWebVideoView.j(i16, false);
        ftsWebVideoView.f172034g.A();
        ej4.j jVar = ftsWebVideoView.H;
        if (jVar != null) {
            jVar.i();
        }
    }

    @Override // oq3.e
    public void b() {
        m2.j("MicroMsg.FtsWebVideoView", "onSeekPre", null);
        e4 e4Var = this.f212002d.f172034g.L;
        if (e4Var != null) {
            e4Var.d();
        }
    }

    @Override // oq3.e
    public void d(int i16) {
    }
}
