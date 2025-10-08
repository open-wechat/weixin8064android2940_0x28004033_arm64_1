package ir0;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.oj;
import java.util.Map;
import js0.e6;
import js0.m7;
import js0.o0;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import zj0.k0;
import zj0.l0;

/* loaded from: classes6.dex */
public final class d0 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final x0 f272088d;

    /* renamed from: e, reason: collision with root package name */
    public final hi3.q f272089e;

    /* renamed from: f, reason: collision with root package name */
    public final i f272090f;

    /* renamed from: g, reason: collision with root package name */
    public final ProgressBar f272091g;

    /* renamed from: h, reason: collision with root package name */
    public final RecyclerView f272092h;

    /* renamed from: i, reason: collision with root package name */
    public final t f272093i;

    /* renamed from: m, reason: collision with root package name */
    public volatile q2 f272094m;

    /* renamed from: n, reason: collision with root package name */
    public volatile ji5.k f272095n;

    /* renamed from: o, reason: collision with root package name */
    public volatile boolean f272096o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(Context context, x0 scope, hi3.q tabItem, i dataProvider, j jVar) throws Resources.NotFoundException {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(tabItem, "tabItem");
        kotlin.jvm.internal.o.g(dataProvider, "dataProvider");
        this.f272088d = scope;
        this.f272089e = tabItem;
        this.f272090f = dataProvider;
        this.f272095n = new ji5.k(Integer.MIN_VALUE, Integer.MIN_VALUE);
        ad.b(context).inflate(R.layout.f45472dk3, (ViewGroup) this, true);
        View viewFindViewById = findViewById(R.id.lbl);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f272091g = (ProgressBar) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.lqa);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewFindViewById2;
        this.f272092h = recyclerView;
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.ait);
        int dimensionPixelSize2 = context.getResources().getDimensionPixelSize(R.dimen.aix);
        int i16 = (oj.h(context).x - (dimensionPixelSize * 2)) / dimensionPixelSize2;
        i16 = i16 <= 0 ? 4 : i16;
        recyclerView.setLayoutManager(new GridLayoutManager(context, i16, 1, false));
        recyclerView.N(new o(context, i16, dimensionPixelSize2));
        t tVar = new t(dataProvider, jVar);
        this.f272093i = tVar;
        recyclerView.setAdapter(tVar);
        recyclerView.f(new a0(this));
    }

    public final void a() {
        ji5.k kVar;
        int i16;
        int i17;
        k0 k0Var = (k0) n0.c(k0.class);
        long j16 = this.f272089e.f261971a;
        ((o0) k0Var).getClass();
        l0 l0Var = (l0) n0.c(l0.class);
        String templateTabID = String.valueOf(j16);
        m7 m7Var = (m7) l0Var;
        m7Var.getClass();
        kotlin.jvm.internal.o.g(templateTabID, "templateTabID");
        kotlinx.coroutines.l.d(m7Var.ga(), null, null, new e6(m7Var, templateTabID, null), 3, null);
        lq1.v vVar = (lq1.v) n0.c(lq1.v.class);
        Map mapDa = m7Var.da();
        mapDa.put("template_tab_id", Long.valueOf(j16));
        mapDa.put("view_id", "sc_enter_template_tab");
        ((kq1.a) vVar).Qb("sc_enter_template_tab", null, mapDa, 6, false);
        m2.j("MicroMsg.TemplateTabPageView", "notifyIsSelected tab: " + this.f272089e.f261971a, null);
        this.f272096o = true;
        if (kotlin.jvm.internal.o.b(this.f272095n, new ji5.k(Integer.MIN_VALUE, Integer.MIN_VALUE)) || (i16 = (kVar = this.f272095n).f280342d) > (i17 = kVar.f280343e)) {
            return;
        }
        while (true) {
            this.f272093i.y(i16);
            if (i16 == i17) {
                return;
            } else {
                i16++;
            }
        }
    }

    public final void b() {
        ji5.k kVar;
        int i16;
        int i17;
        m2.j("MicroMsg.TemplateTabPageView", "notifyIsUnselected tab: " + this.f272089e.f261971a, null);
        this.f272096o = false;
        if (kotlin.jvm.internal.o.b(this.f272095n, new ji5.k(Integer.MIN_VALUE, Integer.MIN_VALUE)) || (i16 = (kVar = this.f272095n).f280342d) > (i17 = kVar.f280343e)) {
            return;
        }
        while (true) {
            this.f272093i.x(i16);
            if (i16 == i17) {
                return;
            } else {
                i16++;
            }
        }
    }

    public final long getTabID() {
        return this.f272089e.f261971a;
    }
}
