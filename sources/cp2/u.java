package cp2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;
import rd5.t0;
import wq4.n62;
import yc2.p0;
import yc2.q3;
import zd2.v0;

/* loaded from: classes3.dex */
public final class u implements a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f205189d;

    /* renamed from: e, reason: collision with root package name */
    public final tb2.e f205190e;

    /* renamed from: f, reason: collision with root package name */
    public final aj0.c f205191f;

    /* renamed from: g, reason: collision with root package name */
    public final String f205192g;

    /* renamed from: h, reason: collision with root package name */
    public b f205193h;

    /* renamed from: i, reason: collision with root package name */
    public final String f205194i;

    /* renamed from: m, reason: collision with root package name */
    public final Runnable f205195m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f205196n;

    public u(Context context, tb2.e liveData, aj0.c statusMonitor) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f205189d = context;
        this.f205190e = liveData;
        this.f205191f = statusMonitor;
        this.f205192g = "FinderLiveVoteBubblePresenter";
        this.f205194i = "vote_bubble_close_tag";
        this.f205195m = new f(this);
    }

    public final com.tencent.mm.plugin.finder.live.view.k0 c() {
        aj0.c cVar = this.f205191f;
        if (cVar instanceof com.tencent.mm.plugin.finder.live.view.k0) {
            return (com.tencent.mm.plugin.finder.live.view.k0) cVar;
        }
        return null;
    }

    public void e(Object obj) {
        b callback = (b) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j(this.f205192g, "onAttach", null);
        this.f205193h = callback;
        y yVar = (y) callback;
        m2.j("FinderLiveVoteBubbleViewCallback", "initView!", null);
        View viewP = yVar.p(R.id.fqf);
        if (viewP != null) {
            viewP.setOnClickListener(new w(yVar));
        }
        yVar.A();
    }

    public void f() {
        aj0.c.e(this.f205191f, aj0.b.f3785n2, null, 2, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", 2);
        n62 n62Var = ((v0) this.f205190e.a(v0.class)).O5;
        jSONObject.put("vote_id", n62Var != null ? n62Var.getString(5) : null);
        Object obj = this.f205193h;
        g62.a aVar = obj instanceof g62.a ? (g62.a) obj : null;
        int i16 = aVar != null && aVar.t() ? 2 : 1;
        if (i16 != 0) {
            jSONObject.put("ui_type", i16);
        }
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        String strR = wk5.i0.r(string, ",", ";", false);
        bv4.m mVarC = n0.c(p0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        p0.Ma((p0) mVarC, q3.f434400y1, strR, 0L, null, null, null, null, null, 252, null);
    }

    @Override // gj2.a
    public void onDetach() {
        m2.j(this.f205192g, "onDetach", null);
        if (this.f205193h != null) {
            m2.j("FinderLiveVoteBubbleViewCallback", "reset", null);
        }
        this.f205193h = null;
        ((t0) t0.f344539d).A(this.f205194i);
        m2.j(this.f205192g, "voteInfo clear task remove", null);
    }
}
