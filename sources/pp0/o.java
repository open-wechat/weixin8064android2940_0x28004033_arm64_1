package pp0;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import ao0.t;
import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.CaptionItem;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.ui.widget.dialog.r3;
import iq0.r;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ph5.n0;
import pq0.a0;
import pq0.q;
import rq0.k9;

/* loaded from: classes6.dex */
public final class o extends zo0.c {
    public final oh5.g E;
    public NarrationSegment F;
    public CaptionItem G;
    public final r3 H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.E = oh5.h.a(new g(this));
        this.H = r3.d(getContext(), js4.m.b(getContext(), R.string.lli), false, 0, null);
    }

    @Override // gq0.d0
    public void P0() {
        dq0.e eVar = (dq0.e) o4().f271982n.getValue();
        if (eVar == null) {
            return;
        }
        dq0.d dVar = (dq0.d) n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (dVar == null) {
            return;
        }
        r rVarO4 = o4();
        dq0.b bVar = this.B;
        rVarO4.l(dVar, bVar != null ? bVar.f215422c : null, true);
    }

    @Override // gq0.d0
    public void S0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
    }

    @Override // gq0.d0
    public void S2() {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new j(this, null), 3, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new a(getActivity());
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0031  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void U3(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel r13) {
        /*
            Method dump skipped, instructions count: 326
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: pp0.o.U3(com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel):void");
    }

    @Override // gq0.d0
    public void V() {
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() throws Resources.NotFoundException {
        NarrationSegment narrationSegment;
        if (!kotlin.jvm.internal.o.b(this.A, this.B) && (narrationSegment = this.F) != null) {
            String string = js4.m.a(getContext()).getString(R.string.lm4);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            L3().l4(string, narrationSegment.A());
        }
        dq0.b bVar = this.B;
        String str = bVar != null ? bVar.f215420a : null;
        dq0.b bVar2 = this.A;
        boolean z16 = !kotlin.jvm.internal.o.b(str, bVar2 != null ? bVar2.f215420a : null);
        a aVar = (a) this.f65158w;
        if (aVar != null) {
            aVar.setResult(Boolean.valueOf(z16));
        }
        o4().t();
        a0 a0Var = L3().f348262w;
        if (a0Var != null) {
            a0Var.J(nq0.d.f313321f.a(nq0.d.f313320e), null);
        }
        this.A = null;
        this.B = null;
        this.F = null;
    }

    @Override // gq0.d0
    public void Y0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        o4().v(data);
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

    @Override // zo0.i0
    public String g4() throws Resources.NotFoundException {
        String string = js4.m.a(getContext()).getString(R.string.lx0);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // zo0.i0
    public void j4(CharSequence charSequence) {
        String string;
        MJID mjid;
        CaptionItem captionItem;
        if (this.F == null) {
            return;
        }
        if (charSequence == null || (string = charSequence.toString()) == null) {
            string = "";
        }
        NarrationSegment narrationSegment = this.F;
        if (narrationSegment != null && (mjid = narrationSegment.f29972a) != null && (captionItem = this.G) != null) {
            CaptionItem captionItem2 = new CaptionItem(string, captionItem.getTimeRange());
            q qVarH4 = L3().h4(mjid);
            if (qVarH4 != null) {
                List listT0 = n0.T0(qVarH4.F());
                ArrayList arrayList = (ArrayList) listT0;
                Iterator it = arrayList.iterator();
                int i16 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i16 = -1;
                        break;
                    } else if (kotlin.jvm.internal.o.b(((CaptionItem) it.next()).getTimeRange(), captionItem.getTimeRange())) {
                        break;
                    } else {
                        i16++;
                    }
                }
                if (i16 != -1) {
                    arrayList.remove(i16);
                }
                arrayList.add(captionItem2);
                qVarH4.K(listT0);
                this.G = captionItem2;
                dq0.b bVar = this.B;
                this.B = bVar != null ? dq0.b.a(bVar, string, null, null, null, null, 30, null) : null;
                kotlinx.coroutines.l.d(getMainScope(), null, null, new l(this, null), 3, null);
                Segment segment = qVarH4.f329847a;
                NarrationSegment narrationSegment2 = segment instanceof NarrationSegment ? (NarrationSegment) segment : null;
                if (narrationSegment2 != null) {
                    r4(narrationSegment2);
                }
            }
        }
        if (string.length() == 0) {
            a aVar = (a) this.f65158w;
            if (aVar != null) {
                aVar.J();
                return;
            }
            return;
        }
        a aVar2 = (a) this.f65158w;
        if (aVar2 != null) {
            aVar2.Q();
        }
    }

    @Override // gq0.d0
    public void n0(dq0.d data) {
        kotlin.jvm.internal.o.g(data, "data");
        o4().u(data);
    }

    @Override // zo0.c
    public bg.m n4() {
        return bg.m.Narration;
    }

    @Override // d05.o, d05.e, androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        o4().s();
    }

    public final void r4(NarrationSegment narrationSegment) {
        MJTimeRange timeRange;
        CaptionItem captionItem = this.G;
        if (captionItem == null || (timeRange = captionItem.getTimeRange()) == null) {
            return;
        }
        t.a(this, new MJTimeRange(timeRange.getStartTime().add(narrationSegment.A()), timeRange.getDuration()));
    }
}
