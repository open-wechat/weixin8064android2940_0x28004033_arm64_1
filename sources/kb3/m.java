package kb3;

import com.tencent.mm.plugin.thumbplayer.view.MultiMediaEffectVideoLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public final class m implements b0 {

    /* renamed from: a */
    public final /* synthetic */ o f288228a;

    /* renamed from: b */
    public final /* synthetic */ int f288229b;

    /* renamed from: c */
    public final /* synthetic */ kotlin.jvm.internal.f0 f288230c;

    /* renamed from: d */
    public final /* synthetic */ n f288231d;

    public m(o oVar, int i16, kotlin.jvm.internal.f0 f0Var, n nVar) {
        this.f288228a = oVar;
        this.f288229b = i16;
        this.f288230c = f0Var;
        this.f288231d = nVar;
    }

    public void a(c0 edge, int i16, int i17) {
        kotlin.jvm.internal.o.g(edge, "edge");
        m2.j("MicroMsg.MvTracksAdapter", "onSlidingStarted: " + i16 + ", " + i17, null);
        float f16 = (float) i16;
        o oVar = this.f288228a;
        long widthPerMills = (long) (f16 / oVar.f288237e.getWidthPerMills());
        long widthPerMills2 = (long) (((float) i17) / oVar.f288237e.getWidthPerMills());
        q qVar = (q) oVar.f288236d;
        qVar.getClass();
        StringBuilder sb6 = new StringBuilder("onSlidingStarted: index=");
        int i18 = this.f288229b;
        sb6.append(i18);
        sb6.append(", startTime=");
        sb6.append(widthPerMills);
        sb6.append(", endTime=");
        sb6.append(widthPerMills2);
        m2.j("MicroMsg.MvTracksEditView", sb6.toString(), null);
        u callback = qVar.f288243a.getCallback();
        if (callback != null) {
            m2.j("MicroMsg.Mv.MusicMvPreviewTrackUIC", "onTrackSlidingStarted: index=" + i18 + ", startTime=" + widthPerMills + ", endTime=" + widthPerMills2, null);
            d74.c cVar = ((eb3.h) callback).f220101g.f142371n;
            if (cVar != null) {
                ((MultiMediaEffectVideoLayout) cVar).a();
            }
            ca3.t.g().a().pause();
        }
    }
}
