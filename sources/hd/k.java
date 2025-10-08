package hd;

import com.tencent.luggage.sdk.jsapi.component.service.m1;
import com.tencent.luggage.sdk.jsapi.component.service.x;
import com.tencent.mm.plugin.appbrand.debugger.h1;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f260588d;

    public k(a aVar) {
        this.f260588d = aVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        h1 h1VarA = h1.a();
        a aVar = this.f260588d;
        aVar.f260564t = h1VarA.b((x) aVar.F());
        m1 m1Var = aVar.f260565u;
        if (m1Var != null) {
            m1Var.f28985a = aVar.f260564t;
        }
        aVar.u0(aVar.f260564t);
    }
}
