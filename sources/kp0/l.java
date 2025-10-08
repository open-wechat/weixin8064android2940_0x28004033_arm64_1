package kp0;

import android.view.View;
import com.tencent.maas.base.MJID;
import cp0.i1;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes6.dex */
public final class l extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f293418d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ConcurrentHashMap f293419e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i1 f293420f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ pq0.a0 f293421g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(f0 f0Var, ConcurrentHashMap concurrentHashMap, i1 i1Var, pq0.a0 a0Var) {
        super(1);
        this.f293418d = f0Var;
        this.f293419e = concurrentHashMap;
        this.f293420f = i1Var;
        this.f293421g = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        f0 f0Var = this.f293418d;
        if (f0Var.getUserActed$plugin_mj_template_release()) {
            for (Map.Entry entry : this.f293419e.entrySet()) {
                MJID mjid = (MJID) entry.getKey();
                String transitionId = (String) entry.getValue();
                pq0.a0 a0Var = this.f293421g;
                pq0.r rVarK = a0Var.K(mjid);
                pq0.j0 j0Var = rVarK instanceof pq0.j0 ? (pq0.j0) rVarK : null;
                if (j0Var != null) {
                    kotlin.jvm.internal.o.g(transitionId, "transitionId");
                    a0Var.x(j0Var, transitionId);
                    a0Var.J(nq0.d.f313321f.a(nq0.d.f313320e), null);
                    f0Var.H();
                }
            }
        }
        f0Var.H();
        i1 i1Var = this.f293420f;
        kotlinx.coroutines.l.d(i1Var.getMainScope(), null, null, new k(i1Var, null), 3, null);
        return Boolean.TRUE;
    }
}
