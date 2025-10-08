package pi3;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;

/* loaded from: classes3.dex */
public final class y extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final ViewGroup f327705f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f327706g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f327707h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f327708i;

    /* renamed from: m, reason: collision with root package name */
    public final qi3.c f327709m;

    /* renamed from: n, reason: collision with root package name */
    public qe0.e f327710n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f327711o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(ui3.z status, ViewGroup parent) {
        super(status, null);
        kotlin.jvm.internal.o.g(status, "status");
        kotlin.jvm.internal.o.g(parent, "parent");
        this.f327705f = parent;
        this.f327706g = oh5.h.a(new r(this));
        this.f327707h = oh5.h.a(new q(this));
        this.f327708i = oh5.h.a(new p(this));
        Context context = parent.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f327709m = new qi3.c(context);
        this.f327710n = new qe0.e(qe0.h.f335879e, -707825, 2);
        this.f327711o = oh5.h.a(new x(this));
    }

    public final RecyclerView A() {
        Object value = ((oh5.n) this.f327707h).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (RecyclerView) value;
    }

    public final qe0.u0 B() {
        return (qe0.u0) ((oh5.n) this.f327711o).getValue();
    }

    @Override // ki3.r2
    public void onAttach() {
        B().N3(1, new u(this));
        B().O3(1, new v(this));
        qe0.u0 u0VarB = B();
        w wVar = new w(this);
        u0VarB.getClass();
        u0VarB.f335955g.observe(u0VarB.f335952d, wVar);
    }

    @Override // ki3.r2
    public void onDetach() {
        z().setBackground(null);
        qi3.c cVar = this.f327709m;
        View view = cVar.f337466g;
        if (view != null) {
            cVar.f337465f = -1;
            view.setScaleX(1.0f);
            view.setScaleY(1.0f);
        }
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        z().setOnClickListener(new t(this));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.f327705f.getContext());
        linearLayoutManager.Q(0);
        A().setLayoutManager(linearLayoutManager);
        A().N(new qi3.d(10));
        RecyclerView recyclerViewA = A();
        qi3.c cVar = this.f327709m;
        recyclerViewA.setAdapter(cVar);
        s sVar = new s(this);
        cVar.getClass();
        cVar.f337468i = sVar;
    }

    public final View z() {
        Object value = ((oh5.n) this.f327708i).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }
}
