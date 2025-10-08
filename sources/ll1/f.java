package ll1;

import com.tencent.mm.plugin.brandservice.ui.timeline.preload.p2;
import fl1.o;
import lh4.y;

/* loaded from: classes6.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f298685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f298686e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f298687f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f298688g;

    public f(d dVar, String str, String str2, String str3) {
        this.f298685d = dVar;
        this.f298686e = str;
        this.f298687f = str2;
        this.f298688g = str3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String str = this.f298686e;
        d dVar = this.f298685d;
        String str2 = dVar.f298681a;
        lh4.b bVar = y.P;
        p2 p2Var = p2.f89035a;
        o oVar = new o(str2, str, bVar, p2.f89038d, null, null, null, null, false, null, null, 2032, null);
        il1.d.a(p2Var.c(dVar.f298681a, oVar), new e(this.f298687f, this.f298688g, oVar));
    }
}
