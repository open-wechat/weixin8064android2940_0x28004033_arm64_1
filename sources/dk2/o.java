package dk2;

import bv4.n0;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import pp2.b5;
import wq4.tk1;
import wq4.uk1;
import zd2.x0;

/* loaded from: classes9.dex */
public final class o extends zd2.e {

    /* renamed from: f, reason: collision with root package name */
    public final String f212150f;

    /* renamed from: g, reason: collision with root package name */
    public final CopyOnWriteArrayList f212151g;

    /* renamed from: h, reason: collision with root package name */
    public LinkedList f212152h;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f212153i;

    /* renamed from: m, reason: collision with root package name */
    public String f212154m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f212155n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(tb2.e liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f212150f = "ReplayPreviewSlice";
        this.f212151g = new CopyOnWriteArrayList();
        this.f212152h = new LinkedList();
    }

    public final void A3(di5.l lVar) {
        tk1 tk1Var = new tk1();
        tk1Var.set(4, this.f212153i);
        tk1Var.set(2, Long.valueOf(((x0) business(x0.class)).f444313m));
        tk1Var.set(3, Long.valueOf(((x0) business(x0.class)).f444317q.getLong(0)));
        com.tencent.mm.modelbase.l lVar2 = new com.tencent.mm.modelbase.l();
        lVar2.f66577d = 10123;
        lVar2.f66576c = "/cgi-bin/micromsg-bin/finderlivegetallreplaythumb";
        lVar2.f66574a = tk1Var;
        lVar2.f66575b = new uk1();
        com.tencent.mm.modelbase.o oVarA = lVar2.a();
        com.tencent.mm.modelbase.i iVarAa = ((q42.e) ((b5) n0.c(b5.class))).aa();
        iVarAa.k(oVarA);
        iVarAa.j().K(new n(this, lVar));
    }

    @Override // androidx.lifecycle.c1
    public void onCleared() {
        super.onCleared();
        this.f212151g.clear();
        this.f212153i = null;
        this.f212154m = null;
        this.f212155n = false;
    }
}
