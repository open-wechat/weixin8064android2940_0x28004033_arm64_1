package to0;

import com.tencent.maas.moviecomposing.AspectRatio;
import com.tencent.maas.moviecomposing.Timeline;
import pq0.a0;
import rq0.c5;
import rq0.pb;

/* loaded from: classes6.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f366134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xo0.a f366135e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c f366136f;

    public p(u uVar, xo0.a aVar, c cVar) {
        this.f366134d = uVar;
        this.f366135e = aVar;
        this.f366136f = cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u uVar = this.f366134d;
        c5 c5VarG4 = uVar.g4();
        xo0.a aVar = this.f366135e;
        Float fA = mr0.b.a(aVar.f425688a.f425691a);
        c5VarG4.f4(fA != null ? fA.floatValue() : 0.5625f, this.f366136f.getPanelHeight());
        pb pbVarL3 = uVar.L3();
        pbVarL3.getClass();
        xo0.b aspectRatioType = aVar.f425688a;
        kotlin.jvm.internal.o.g(aspectRatioType, "aspectRatioType");
        a0 a0Var = pbVarL3.f348262w;
        if (a0Var != null) {
            a0Var.f329783m = aspectRatioType;
        }
        AspectRatio aspectRatioA = AspectRatio.a(aspectRatioType.f425691a);
        Timeline timelineI4 = pbVarL3.i4();
        if (timelineI4 != null) {
            timelineI4.C(aspectRatioA);
        }
        u.f4(uVar).post(new o(uVar));
    }
}
