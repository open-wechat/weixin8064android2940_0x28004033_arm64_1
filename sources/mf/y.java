package mf;

import com.tencent.mm.plugin.appbrand.page.ha;

/* loaded from: classes12.dex */
public final class y implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b0 f304715d;

    /* renamed from: e */
    public final /* synthetic */ g f304716e;

    /* renamed from: f */
    public final /* synthetic */ i f304717f;

    /* renamed from: g */
    public final /* synthetic */ boolean f304718g;

    public y(b0 b0Var, g gVar, i iVar, boolean z16) {
        this.f304715d = b0Var;
        this.f304716e = gVar;
        this.f304717f = iVar;
        this.f304718g = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b0 b0Var = this.f304715d;
        if (b0Var.f304632j) {
            boolean z16 = this.f304717f.f304665b;
            g gVar = this.f304716e;
            gVar.a(z16);
            if (this.f304718g) {
                int measuredHeight = gVar.getView().getMeasuredHeight();
                ze.c cVar = ze.c.f444400a;
                ha haVar = b0Var.f304626d;
                kotlin.jvm.internal.o.d(haVar);
                com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
                ha haVar2 = b0Var.f304626d;
                kotlin.jvm.internal.o.d(haVar2);
                cVar.a(tVarA, haVar2.b(), new ze.b(measuredHeight, b0Var.d(measuredHeight), b0Var.f304634l, new w(b0Var, measuredHeight)));
                return;
            }
            ze.c cVar2 = ze.c.f444400a;
            ha haVar3 = b0Var.f304626d;
            kotlin.jvm.internal.o.d(haVar3);
            com.tencent.mm.plugin.appbrand.jsapi.t tVarA2 = haVar3.a();
            ha haVar4 = b0Var.f304626d;
            kotlin.jvm.internal.o.d(haVar4);
            com.tencent.mm.plugin.appbrand.jsapi.l lVarB = haVar4.b();
            int i16 = b0Var.f304631i;
            cVar2.a(tVarA2, lVarB, new ze.b(i16, b0Var.d(i16), b0Var.f304634l, new x(b0Var)));
        }
    }
}
