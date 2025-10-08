package eb3;

import com.tencent.mm.plugin.mv.ui.uic.h6;
import com.tencent.mm.plugin.mv.ui.widget.MvTracksEditView;
import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import wq4.k72;

/* loaded from: classes9.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f220086d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d74.c f220087e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h6 f220088f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f220089g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ n f220090h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k72 f220091i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(long j16, d74.c cVar, h6 h6Var, int i16, n nVar, k72 k72Var) {
        super(1);
        this.f220086d = j16;
        this.f220087e = cVar;
        this.f220088f = h6Var;
        this.f220089g = i16;
        this.f220090h = nVar;
        this.f220091i = k72Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xa3.b bVar = (xa3.b) obj;
        StringBuilder sb6 = new StringBuilder("on select pag: pag=");
        sb6.append(bVar);
        sb6.append(", resume progress to ");
        long j16 = this.f220086d;
        sb6.append(j16);
        m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", sb6.toString(), null);
        d74.c cVar = this.f220087e;
        cVar.setLoop(true);
        MultiMediaEffectVideoLayout multiMediaEffectVideoLayout = (MultiMediaEffectVideoLayout) cVar;
        u64.r rVar = multiMediaEffectVideoLayout.f164571f;
        m2.j(rVar.f370352g, "clearPlayRange", null);
        rVar.f370367v = -1L;
        rVar.f370368w = -1L;
        h6 h6Var = this.f220088f;
        int i16 = this.f220089g;
        h6Var.B3(i16, bVar);
        multiMediaEffectVideoLayout.d(j16);
        ca3.t.g().a().c((int) j16);
        MvTracksEditView mvTracksEditView = this.f220090h.f220115d;
        if (mvTracksEditView == null) {
            kotlin.jvm.internal.o.o("tracksEditView");
            throw null;
        }
        mvTracksEditView.c(i16, bVar != null);
        k72 k72Var = this.f220091i;
        if (k72Var != null) {
            k72Var.set(10, bVar != null ? bVar.f421871a : null);
        }
        return f0.f319900a;
    }
}
