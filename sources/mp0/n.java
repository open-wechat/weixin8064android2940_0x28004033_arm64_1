package mp0;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.MusicSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.ui.widget.dialog.r3;
import iq0.r;
import pq0.o;
import rq0.k9;

/* loaded from: classes6.dex */
public final class n extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public o A;
    public final oh5.g B;
    public final r3 C;
    public final i D;

    /* renamed from: y */
    public dq0.b f306118y;

    /* renamed from: z */
    public dq0.b f306119z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.B = oh5.h.a(new m(this));
        this.C = r3.d(getContext(), js4.m.b(getContext(), R.string.lli), false, 0, null);
        this.D = new i(this);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new a(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /* renamed from: T3 */
    public void q4(BaseComposingPanel baseComposingPanel) {
        a panel = (a) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        panel.setSelectedCallback(this.D);
        panel.I(b.f306097d, new c(this, panel));
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        a panel = (a) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        a aVar = (a) this.f65158w;
        MJID mjid = aVar != null ? (MJID) BaseComposingPanel.k(aVar, "key_dest_segment", null, 2, null) : null;
        o oVarG4 = mjid != null ? L3().g4(mjid) : null;
        if (oVarG4 == null) {
            com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.O3(this, false, 1, null);
            return;
        }
        this.A = oVarG4;
        MusicSegment musicSegment = oVarG4.f329834q;
        musicSegment.getClass();
        Timeline timelineD = musicSegment.D();
        String strD1 = timelineD != null ? MusicSegment.D1(musicSegment, timelineD) : "";
        musicSegment.getClass();
        Timeline timelineD2 = musicSegment.D();
        String strH1 = timelineD2 != null ? MusicSegment.H1(musicSegment, timelineD2) : "";
        musicSegment.getClass();
        Timeline timelineD3 = musicSegment.D();
        dq0.b bVar = new dq0.b("", strD1, strH1, timelineD3 != null ? MusicSegment.A1(musicSegment, timelineD3) : "", oVarG4.f329810f.g0());
        this.f306119z = bVar;
        this.f306118y = bVar;
        if (!e4().f271974f) {
            r3 r3Var = this.C;
            if (!r3Var.isShowing()) {
                r3Var.show();
            }
        }
        e4().f271984p.observe(Q3(), new d(panel, this));
        e4().f271986r.observe(Q3(), new e(panel, this));
        e4().f271982n.observe(Q3(), new g(panel, this));
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kq0.d panelLevel;
        k9 k9VarJ3 = J3();
        a aVar = (a) this.f65158w;
        if (aVar == null || (panelLevel = aVar.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        k9.V3(k9VarJ3, panelLevel, null, 2, null);
    }

    public final r e4() {
        return (r) ((oh5.n) this.B).getValue();
    }
}
