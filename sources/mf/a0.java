package mf;

import com.tencent.mm.plugin.appbrand.page.ha;

/* loaded from: classes12.dex */
public final class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ g f304621d;

    /* renamed from: e */
    public final /* synthetic */ b0 f304622e;

    public a0(g gVar, b0 b0Var) {
        this.f304621d = gVar;
        this.f304622e = b0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int measuredHeight = this.f304621d.getView().getMeasuredHeight();
        ze.c cVar = ze.c.f444400a;
        b0 b0Var = this.f304622e;
        ha haVar = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar);
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
        ha haVar2 = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar2);
        cVar.a(tVarA, haVar2.b(), new ze.b(measuredHeight, b0Var.d(measuredHeight), b0Var.f304634l, new z(b0Var, measuredHeight)));
    }
}
