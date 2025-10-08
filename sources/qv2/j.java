package qv2;

import bv4.n0;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.plugin.webview.luggage.u1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import dc0.t;
import java.util.Iterator;
import java.util.LinkedList;
import zc.m0;
import zc.u0;

/* loaded from: classes6.dex */
public class j extends m0 {

    /* renamed from: m */
    public static final LinkedList f340481m = new LinkedList();

    /* renamed from: f */
    public final q f340482f;

    /* renamed from: g */
    public final zc.g f340483g;

    /* renamed from: h */
    public i f340484h;

    /* renamed from: i */
    public e4 f340485i;

    public j() {
        LinkedList linkedList;
        super(a3.f181960a, p.class);
        this.f340484h = i.none;
        zc.g gVar = (zc.g) this.f443421e;
        this.f340483g = gVar;
        this.f340482f = new q(gVar);
        synchronized (k.class) {
            k.f340486a = new LinkedList();
            k.b();
            linkedList = k.f340486a;
        }
        gVar.g(linkedList, this);
        t tVar = (t) n0.c(t.class);
        b bVar = new b(this);
        ((dc0.q) tVar).getClass();
        String str = cm4.h.f25326a;
        if (d0.g(a3.f181961b)) {
            cm4.h.a(bVar);
        } else {
            com.tencent.mm.plugin.wepkg.utils.n.a("", new cm4.g(bVar));
        }
        b("initing");
        m2.j("MicroMsg.GameJsCore", "JS CORE CREATE", null);
    }

    public static j d() {
        return (j) f340481m.peek();
    }

    public synchronized void a() {
        m2.j("MicroMsg.GameJsCore", "destroyDirectly", null);
        if (this.f340484h != i.destroyed) {
            return;
        }
        e4 e4Var = this.f340485i;
        if (e4Var != null && !e4Var.e()) {
            this.f340485i.d();
        }
        q qVar = this.f340482f;
        qVar.f340492c = true;
        qVar.f340493d.clear();
        qVar.f340494e.clear();
        this.f340483g.a();
        f340481m.remove(this);
    }

    public final void b(String str) {
        Iterator it = u1.b().iterator();
        while (it.hasNext()) {
            u0 u0Var = (u0) it.next();
            u0Var.f443451i.c(new c(this));
            u0Var.f443451i.f443429i.evaluateJavascript(String.format("window.__jscore_state__='%s';", str), null);
        }
    }

    public void c(r rVar) {
        q qVar = this.f340482f;
        m2.j("MicroMsg.Page2JsCoreMsgDispatch", "evaluateMessage, hasDestroyed = %b, hasReady = %b", Boolean.valueOf(qVar.f340492c), Boolean.valueOf(qVar.f340491b));
        if (qVar.f340492c) {
            return;
        }
        if (!qVar.f340491b) {
            qVar.f340494e.add(rVar);
        } else {
            qVar.f340490a.h(String.format("WxGameJsCoreBridge.invokeEvent(%s,\"%s\")", rVar.f340496b.toString(), rVar.f340495a), null);
        }
    }
}
