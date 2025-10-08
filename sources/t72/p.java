package t72;

import ah0.v;
import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import nt0.kc;
import sf2.f1;

/* loaded from: classes14.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final View f362020a;

    /* renamed from: b, reason: collision with root package name */
    public f1 f362021b;

    /* renamed from: c, reason: collision with root package name */
    public to.p f362022c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f362023d;

    /* renamed from: e, reason: collision with root package name */
    public to.o f362024e;

    /* renamed from: f, reason: collision with root package name */
    public float f362025f;

    /* renamed from: g, reason: collision with root package name */
    public r f362026g;

    static {
        vo.i iVarD = vo.d.d();
        iVarD.f385243c = 3;
        iVarD.f385248h = true;
        a20 a20Var = a20.f118939a;
        iVarD.f385241a = ((Number) ((o32.g) ((oh5.n) a20.f119185q6).getValue()).p()).intValue();
        iVarD.f385242b = vo.i.a(0);
        iVarD.f385254n = vo.i.a(0.0f);
        iVarD.f385255o = vo.i.a(0.0f);
        iVarD.f385244d = vo.i.a(6.0f);
        iVarD.f385245e = vo.i.a(24);
        iVarD.b(true);
    }

    public p(View bulletView) {
        kotlin.jvm.internal.o.g(bulletView, "bulletView");
        this.f362020a = bulletView;
        vo.c cVar = new vo.c(null);
        cVar.f385220a = m.f362017a;
        Context context = a3.f181960a;
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        r rVar = new r(context);
        this.f362026g = rVar;
        cVar.f385223d = n.f362018a;
        ((ArrayList) cVar.f385222c).add(rVar);
        cVar.f385221b = new o(this);
        this.f362022c = new to.p(bulletView, new vo.d(cVar, null));
        this.f362025f = 1.0f;
    }

    public final to.p a() {
        to.p pVar = this.f362022c;
        if (pVar != null) {
            return pVar;
        }
        kotlin.jvm.internal.o.o("danmakuManager");
        throw null;
    }

    public final void b(f1 feed) {
        kotlin.jvm.internal.o.g(feed, "feed");
        m2.j("LiveBulletManager", "onAttach: id = " + v.t(feed.getItemId()) + "\uff0c this=" + hashCode(), null);
        c();
        this.f362023d = true;
        this.f362021b = feed;
        to.o oVar = this.f362024e;
        if (oVar != null) {
            a().f366092d.K = oVar;
        }
        a().f366092d.f366079u = false;
        a().j(kc.c());
        this.f362025f = 1.0f;
    }

    public final void c() {
        if (this.f362023d && this.f362021b != null) {
            this.f362023d = false;
            StringBuilder sb6 = new StringBuilder("onDetach: id = ");
            f1 f1Var = this.f362021b;
            if (f1Var == null) {
                kotlin.jvm.internal.o.o("feedObject");
                throw null;
            }
            sb6.append(v.t(f1Var.getItemId()));
            sb6.append("\uff0c this=");
            sb6.append(hashCode());
            m2.j("LiveBulletManager", sb6.toString(), null);
            a().i();
        }
    }
}
