package wt0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import rd5.t0;

/* loaded from: classes8.dex */
public final class f implements o, Runnable {

    /* renamed from: d, reason: collision with root package name */
    public boolean f417018d = false;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b f417019e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h0 f417020f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o0.a f417021g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f417022h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Map f417023i;

    public f(b bVar, b bVar2, h0 h0Var, o0.a aVar, String str, Map map) {
        this.f417019e = bVar2;
        this.f417020f = h0Var;
        this.f417021g = aVar;
        this.f417022h = str;
        this.f417023i = map;
    }

    @Override // wt0.o
    public void a() {
        InputStream inputStreamB;
        if (this.f417018d) {
            return;
        }
        try {
            if (this.f417020f.b()) {
                inputStreamB = h0.a(this.f417020f, null);
            } else {
                inputStreamB = ((k) this.f417019e.f416999f).b(this.f417020f.f417028b);
            }
            if (inputStreamB != null) {
                o0.a aVar = this.f417021g;
                if (aVar != null) {
                    aVar.apply(inputStreamB);
                } else {
                    wm5.d.a(inputStreamB);
                }
                c();
                return;
            }
            if (!this.f417020f.b()) {
                ((t0) t0.f344539d).g(new e(this));
            } else {
                o0.a aVar2 = this.f417021g;
                if (aVar2 != null) {
                    aVar2.apply(null);
                }
                c();
            }
        } catch (Throwable th6) {
            m2.e("Luggage.AppBrandSimpleImageLoader", "loadIntoDiskCache diskCache.openRead failed, url=%s, e=%s", this.f417022h, th6);
            o0.a aVar3 = this.f417021g;
            if (aVar3 != null) {
                aVar3.apply(null);
            }
            c();
        }
    }

    @Override // wt0.o
    public void b() {
        this.f417018d = true;
    }

    public final void c() {
        p pVar = this.f417019e.f416997d;
        pVar.f417039a.post(new d(this));
    }

    @Override // java.lang.Runnable
    public void run() {
        b bVar = this.f417019e;
        p pVar = bVar.f416997d;
        h0 h0Var = this.f417020f;
        boolean zD = pVar.d(h0Var.f417028b);
        p pVar2 = bVar.f416997d;
        String str = h0Var.f417028b;
        if (zD) {
            pVar2.a(str, this);
            return;
        }
        pVar2.getClass();
        if (!x8.K0(str)) {
            ((HashMap) pVar2.f417041c).put(str, Boolean.TRUE);
        }
        a();
    }
}
