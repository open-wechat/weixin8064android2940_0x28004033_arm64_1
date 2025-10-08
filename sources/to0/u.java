package to0;

import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k2;
import androidx.recyclerview.widget.l3;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.R;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.BaseComposingPanel;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.z;
import java.util.ArrayList;
import java.util.List;
import ph5.c0;
import ph5.d0;
import ph5.p0;
import pq0.a0;
import rq0.c5;

/* loaded from: classes6.dex */
public final class u extends com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k {
    public boolean A;
    public final b B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public jq0.g I;

    /* renamed from: J, reason: collision with root package name */
    public int f366144J;
    public final oh5.g K;

    /* renamed from: y, reason: collision with root package name */
    public final fp0.a f366145y;

    /* renamed from: z, reason: collision with root package name */
    public xo0.b f366146z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f366145y = new fp0.a(js4.m.a(getContext()).getDimensionPixelSize(R.dimen.f36506cn), js4.m.a(getContext()).getDimensionPixelSize(R.dimen.f36464bn));
        this.B = new b(new d(this));
        this.C = oh5.h.a(new r(this));
        this.D = oh5.h.a(new e(this));
        this.E = oh5.h.a(new m(this));
        this.F = oh5.h.a(new h(this));
        this.G = oh5.h.a(new t(this));
        this.H = oh5.h.a(new s(this));
        this.K = oh5.h.a(new g(this));
    }

    public static final ClipSegment e4(u uVar) {
        pq0.c cVarY3 = uVar.L3().Y3(uVar.G3().Y3());
        Segment segment = cVarY3 != null ? cVarY3.f329847a : null;
        if (segment instanceof ClipSegment) {
            return (ClipSegment) segment;
        }
        return null;
    }

    public static final ViewGroup f4(u uVar) {
        return (ViewGroup) ((oh5.n) uVar.G).getValue();
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public BaseComposingPanel S3() {
        return new c(getActivity());
    }

    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    public void U3(BaseComposingPanel baseComposingPanel) {
        List list;
        c panel = (c) baseComposingPanel;
        kotlin.jvm.internal.o.g(panel, "panel");
        RecyclerView recyclerViewH4 = h4();
        b bVar = this.B;
        recyclerViewH4.setAdapter(bVar);
        k2 itemAnimator = h4().getItemAnimator();
        l3 l3Var = itemAnimator instanceof l3 ? (l3) itemAnimator : null;
        if (l3Var != null) {
            l3Var.f7827g = false;
        }
        h4().setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        RecyclerView recyclerViewH42 = h4();
        fp0.a aVar = this.f366145y;
        recyclerViewH42.R0(aVar);
        h4().N(aVar);
        oh5.g gVar = this.D;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        z.b(panel, (View) value, null);
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((View) value2).setOnClickListener(new l(this));
        g4().l4().setText(js4.m.a(getContext()).getString(R.string.mtn));
        g4().l4().setVisibility(0);
        a0 a0Var = L3().f348262w;
        this.f366146z = a0Var != null ? a0Var.f329783m : null;
        a0 a0Var2 = L3().f348262w;
        if (a0Var2 == null) {
            list = p0.f327427d;
        } else {
            xo0.b bVar2 = a0Var2.f329783m;
            List<xo0.a> listI = c0.i(new xo0.a(a0Var2.f329775e, R.drawable.cwg, false, 4, null), new xo0.a(new xo0.b(com.tencent.maas.moviecomposing.c.ASPECT_RATIO_9x16, false), R.drawable.icon_mc_aspect_ratio_9_16, false), new xo0.a(new xo0.b(com.tencent.maas.moviecomposing.c.ASPECT_RATIO_16x9, false), R.drawable.icon_mc_aspect_ratio_16_9, false), new xo0.a(new xo0.b(com.tencent.maas.moviecomposing.c.ASPECT_RATIO_1x1, false), R.drawable.icon_mc_aspect_ratio_1_1, false), new xo0.a(new xo0.b(com.tencent.maas.moviecomposing.c.ASPECT_RATIO_3x4, false), R.drawable.icon_mc_aspect_ratio_3_4, false), new xo0.a(new xo0.b(com.tencent.maas.moviecomposing.c.ASPECT_RATIO_4x3, false), R.drawable.icon_mc_aspect_ratio_4_3, false));
            ArrayList arrayList = new ArrayList(d0.q(listI, 10));
            for (xo0.a aVar2 : listI) {
                arrayList.add(xo0.a.a(aVar2, null, 0, kotlin.jvm.internal.o.b(aVar2.f425688a, bVar2), 3, null));
            }
            list = arrayList;
        }
        bVar.w(list);
        G3().F.observe(Q3(), new i(this));
        jq0.g gVar2 = (jq0.g) g4().o4().a(jq0.q.f282085g);
        this.I = gVar2;
        gVar2.f282044e = true;
        ((jq0.l) gVar2.f282088a).a();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    @Override // com.tencent.mm.mj_publisher.finder.movie_composing.panel.base.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void V3() throws android.content.res.Resources.NotFoundException {
        /*
            r4 = this;
            jq0.g r0 = r4.I
            if (r0 == 0) goto Le
            r1 = 0
            r0.f282044e = r1
            jq0.r r0 = r0.f282088a
            jq0.l r0 = (jq0.l) r0
            r0.a()
        Le:
            boolean r0 = r4.A
            r1 = 0
            if (r0 != 0) goto L27
            xo0.b r0 = r4.f366146z
            rq0.pb r2 = r4.L3()
            pq0.a0 r2 = r2.f348262w
            if (r2 == 0) goto L20
            xo0.b r2 = r2.f329783m
            goto L21
        L20:
            r2 = r1
        L21:
            boolean r0 = kotlin.jvm.internal.o.b(r0, r2)
            if (r0 != 0) goto L47
        L27:
            rq0.pb r0 = r4.L3()
            java.lang.String r2 = "<get-timelineUIC>(...)"
            kotlin.jvm.internal.o.f(r0, r2)
            android.app.Activity r2 = r4.getContext()
            android.content.res.Resources r2 = js4.m.a(r2)
            r3 = 2131771547(0x7f10409b, float:1.9174428E38)
            java.lang.String r2 = r2.getString(r3)
            java.lang.String r3 = "getString(...)"
            kotlin.jvm.internal.o.f(r2, r3)
            r0.l4(r2, r1)
        L47:
            rq0.c5 r0 = r4.g4()
            jq0.n r0 = r0.o4()
            jq0.q r1 = jq0.q.f282086h
            r0.c(r1)
            rq0.c5 r0 = r4.g4()
            android.widget.TextView r0 = r0.l4()
            r1 = 8
            r0.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: to0.u.V3():void");
    }

    public final c5 g4() {
        return (c5) ((oh5.n) this.E).getValue();
    }

    public final RecyclerView h4() {
        Object value = ((oh5.n) this.C).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }
}
