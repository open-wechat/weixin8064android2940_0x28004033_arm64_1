package qe1;

import com.tencent.mm.plugin.appbrand.page.j2;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f336041d;

    public o(p pVar) {
        this.f336041d = pVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        p pVar = this.f336041d;
        if (pVar.f336043e.getParent() instanceof q) {
            ((j2) ((q) pVar.f336043e.getParent())).a(pVar.f336043e, true);
        }
    }
}
