package ap0;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import androidx.lifecycle.k0;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;
import ph5.n0;
import rq0.gb;
import rq0.k9;
import rq0.y8;
import zj0.r0;
import zj0.s0;

/* loaded from: classes6.dex */
public final class a0 extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public final k0 A;
    public final y B;
    public final HashMap C;
    public o D;

    /* renamed from: y */
    public final oh5.g f8435y;

    /* renamed from: z */
    public final rp0.e f8436z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f8435y = oh5.h.a(new s(this));
        this.f8436z = new rp0.e(D3());
        this.A = new x(this);
        this.B = new y(this);
        this.C = new HashMap();
        this.D = new o(new AtomicInteger(0), false);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        m mVar = new m(getActivity());
        mVar.setTimbreCallback(this.B);
        return mVar;
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        h hVar;
        m panel = (m) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        h timbrePanelArgs$plugin_mj_template_release = panel.getTimbrePanelArgs$plugin_mj_template_release();
        r0 r0Var = null;
        if (timbrePanelArgs$plugin_mj_template_release == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            hVar = null;
        } else {
            hVar = timbrePanelArgs$plugin_mj_template_release;
        }
        if (hVar == null) {
            return;
        }
        Segment segment = hVar.f8446a;
        boolean z16 = hVar.f8450e;
        a aVar = hVar.f8447b;
        j jVar = hVar.f8449d;
        s0 s0Var = K3().f348124w;
        if (s0Var == null) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            s0Var = null;
        }
        if (s0Var != null) {
            r0 r0Var2 = D3().f348180z;
            if (r0Var2 == null) {
                String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            } else {
                r0Var = r0Var2;
            }
            if (r0Var != null) {
                this.D = new o(new AtomicInteger(0), false);
                MJTimeRange mJTimeRangeB = segment.B();
                kotlin.jvm.internal.o.f(mJTimeRangeB, "getPresentationTimeRange(...)");
                if (mJTimeRangeB.isValid()) {
                    Activity context = getContext();
                    kotlin.jvm.internal.o.g(context, "context");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    c1 c1VarA = zVar.a((AppCompatActivity) context).a(y8.class);
                    kotlin.jvm.internal.o.f(c1VarA, "get(...)");
                    ((y8) c1VarA).g4(mJTimeRangeB, true);
                }
                g gVar = new g(new n(this, aVar), s0Var, r0Var);
                HashMap map = this.C;
                bg.m mVarC = segment.C();
                kotlin.jvm.internal.o.f(mVarC, "getSegmentType(...)");
                map.put(mVarC, gVar);
                String strB = do0.a.b(segment);
                if (strB == null) {
                    strB = "";
                }
                kotlinx.coroutines.l.d(getMainScope(), null, null, new r(jVar, strB, this, segment, z16, null), 3, null);
            }
        }
        this.f8436z.f347688c.observe(panel, this.A);
        y8 y8VarG3 = G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        MJTimeRange mJTimeRangeB2 = hVar.f8446a.B();
        kotlin.jvm.internal.o.f(mJTimeRangeB2, "getPresentationTimeRange(...)");
        y8VarG3.g4(mJTimeRangeB2, true);
        G3().I = 1;
        String strB2 = do0.a.b(hVar.f8446a);
        panel.setResult(Boolean.TRUE);
        panel.I(new t(this, strB2), new u(this, strB2));
        Segment segment2 = hVar.f8446a;
        gb gbVarM3 = M3();
        w wVar = new w(this, segment2);
        gbVarM3.getClass();
        gbVarM3.R.addFirst(wVar);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void V3() {
        M3().R.p();
        this.f8436z.f347688c.removeObserver(this.A);
        k9.V3(J3(), null, null, 3, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void W3(BaseComposingPanel baseComposingPanel) {
        m panel = (m) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(y8.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        y8 y8Var = (y8) c1VarA;
        y8Var.I = -1;
        MJTimeRange PositiveInfiniteTimeRange = MJTimeRange.PositiveInfiniteTimeRange;
        kotlin.jvm.internal.o.f(PositiveInfiniteTimeRange, "PositiveInfiniteTimeRange");
        y8Var.g4(PositiveInfiniteTimeRange, true);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void Y3() {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new v(this, null), 3, null);
    }

    public final op0.c e4() {
        op0.d dVar = (op0.d) this.f8436z.f347688c.getValue();
        if (dVar == null) {
            return null;
        }
        return (op0.c) n0.Y(dVar.f321279a, dVar.f321280b.f321283b);
    }

    public final op0.c f4(String roleID) {
        kotlin.jvm.internal.o.g(roleID, "roleID");
        op0.d dVar = (op0.d) this.f8436z.f347688c.getValue();
        Object obj = null;
        if (dVar == null) {
            return null;
        }
        Iterator it = dVar.f321279a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (kotlin.jvm.internal.o.b(op0.f.a(((op0.c) next).f321275a), roleID)) {
                obj = next;
                break;
            }
        }
        return (op0.c) obj;
    }

    public final boolean g4() {
        m mVar = (m) this.f65158w;
        return mVar != null && mVar.M;
    }

    public final void h4(bg.m segmentType, List timbreRequestGroupList) {
        op0.c cVarE4;
        kotlin.jvm.internal.o.g(segmentType, "segmentType");
        kotlin.jvm.internal.o.g(timbreRequestGroupList, "timbreRequestGroupList");
        segmentType.toString();
        Object obj = this.C.get(segmentType);
        if (obj == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            obj = null;
        }
        g gVar = (g) obj;
        if (gVar == null) {
            return;
        }
        if (!g4() && (cVarE4 = e4()) != null) {
            this.D = new o(new AtomicInteger(timbreRequestGroupList.size()), true);
            m mVar = (m) this.f65158w;
            if (mVar != null) {
                mVar.B();
            }
            this.f8436z.f(cVarE4);
        }
        gVar.a(timbreRequestGroupList);
    }

    public final boolean i4(di5.p pVar) {
        Segment segment;
        op0.c cVarE4 = e4();
        if (cVarE4 == null || (segment = cVarE4.f321276b) == null) {
            return true;
        }
        Object obj = this.C.get(segment.C());
        if (obj == null) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            obj = null;
        }
        g gVar = (g) obj;
        if (gVar == null) {
            return true;
        }
        return ((Boolean) pVar.invoke(gVar, cVarE4)).booleanValue();
    }

    public final void j4(op0.c cVar, boolean z16) {
        kotlinx.coroutines.l.d(getMainScope(), null, null, new z(this, z16, cVar, null), 3, null);
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        super.onDestroy();
        HashMap map = this.C;
        Set setEntrySet = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        Iterator it = setEntrySet.iterator();
        while (it.hasNext()) {
            ho0.s sVar = (ho0.s) ((oh5.n) ((g) ((Map.Entry) it.next()).getValue()).f8444d).getValue();
            sVar.a();
            ko0.m mVar = (ko0.m) ((oh5.n) sVar.f263594e).getValue();
            if (mVar != null) {
                mVar.b();
            }
        }
        map.clear();
    }
}
