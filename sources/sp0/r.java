package sp0;

import android.content.res.Resources;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.maas.moviecomposing.segments.WhenWhereSegment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.EmotionView;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.sticker.subviews.WhenWhereView;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.Iterator;
import js0.i3;
import js0.j1;
import js0.j3;
import js0.m7;
import js0.r1;
import ph5.c1;
import pq0.i0;
import rq0.k9;
import rq0.p5;

/* loaded from: classes6.dex */
public final class r extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public vp0.c A;
    public Segment B;
    public final q C;
    public final o D;
    public final oh5.g E;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f357855y;

    /* renamed from: z, reason: collision with root package name */
    public r3 f357856z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f357855y = oh5.h.a(new p(this));
        this.A = vp0.c.f385292d;
        this.C = new q(this);
        this.D = new o(this);
        this.E = oh5.h.a(new k(this));
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new g(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void T3(BaseComposingPanel baseComposingPanel) throws Resources.NotFoundException {
        g panel = (g) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        ArrayList arrayList = new ArrayList();
        arrayList.add(new vp0.d(getString(R.string.lmp), vp0.c.f385293e, new WhenWhereView(getActivity(), null, 0, 6, null)));
        arrayList.add(new vp0.d(getString(R.string.lmn), vp0.c.f385292d, new EmotionView(getActivity(), null, 0, 6, null)));
        panel.C(arrayList, this.C, this.D);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) throws Resources.NotFoundException {
        g panel = (g) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        this.f357856z = r3.d(getContext(), js4.m.b(getContext(), R.string.lli), true, 0, null);
        yp0.h hVarE4 = e4();
        kotlinx.coroutines.l.d(hVarE4.f438292b, null, null, new yp0.d(hVarE4, null, null), 3, null);
        e4().f438295e.observe(Q3(), new l(panel, this));
        I3().f347884f.observe(Q3(), new m(this));
        panel.D(panel.getCurrentPage$plugin_mj_template_release(), false);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() {
        e4().e();
        pq0.a0 a0Var = L3().f348262w;
        if (a0Var != null) {
            i0.l(a0Var);
        }
        Timeline timelineI4 = L3().i4();
        if (timelineI4 != null) {
            p5 p5VarE3 = E3();
            int iB4 = L3().b4();
            int iD4 = L3().d4();
            p5VarE3.getClass();
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new j1(m7Var, timelineI4, iB4, iD4, null), 3, null);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void W3(BaseComposingPanel baseComposingPanel) {
        g panel = (g) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        this.f357856z = null;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void X3() {
        kq0.b entrance;
        g gVar = (g) this.f65158w;
        if (gVar != null && (entrance = gVar.getEntrance()) != null) {
            p5 p5VarE3 = E3();
            p5VarE3.getClass();
            String entryType = entrance.f293552d;
            kotlin.jvm.internal.o.g(entryType, "entryType");
            m7 m7Var = (m7) p5VarE3.O3();
            m7Var.getClass();
            kotlinx.coroutines.l.d(m7Var.ga(), null, null, new r1(m7Var, entryType, null), 3, null);
        }
        int iOrdinal = this.A.ordinal();
        if (iOrdinal == 0) {
            m7 m7Var2 = (m7) E3().O3();
            kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new i3(m7Var2, null), 3, null);
        } else {
            if (iOrdinal != 1) {
                return;
            }
            m7 m7Var3 = (m7) E3().O3();
            kotlinx.coroutines.l.d(m7Var3.ga(), null, null, new j3(m7Var3, null), 3, null);
        }
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kq0.d panelLevel;
        k9 k9VarJ3 = J3();
        g gVar = (g) this.f65158w;
        if (gVar == null || (panelLevel = gVar.getPanelLevel()) == null) {
            panelLevel = kq0.d.f293554f;
        }
        k9.V3(k9VarJ3, panelLevel, null, 2, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void a4(BaseComposingPanel baseComposingPanel) {
        g panel = (g) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        kotlinx.coroutines.l.d(getMainScope(), null, null, new n(this, null), 3, null);
    }

    public final yp0.h e4() {
        return (yp0.h) ((oh5.n) this.f357855y).getValue();
    }

    public final void f4(WhenWhereSegment segment, kq0.b entrance, xo0.c editPurpose) {
        kotlin.jvm.internal.o.g(segment, "segment");
        kotlin.jvm.internal.o.g(entrance, "entrance");
        kotlin.jvm.internal.o.g(editPurpose, "editPurpose");
        com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k.d4(this, (wp0.q) ((oh5.n) this.E).getValue(), c1.h(new oh5.l("ket_dest_segment", segment), new oh5.l("ket_edit_purpose", editPurpose)), entrance, null, null, 24, null);
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        Object next;
        super.onCleared();
        g gVar = (g) this.f65158w;
        if (gVar != null) {
            vp0.c cVar = vp0.c.f385292d;
            Iterator it = gVar.D.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (((vp0.d) next).f385296b == cVar) {
                        break;
                    }
                }
            }
            vp0.d dVar = (vp0.d) next;
            View view = dVar != null ? dVar.f385297c : null;
            if (!(view instanceof EmotionView)) {
                view = null;
            }
            EmotionView emotionView = (EmotionView) view;
            if (emotionView != null) {
                emotionView.b();
            }
        }
        this.f357856z = null;
        e4().d();
    }
}
