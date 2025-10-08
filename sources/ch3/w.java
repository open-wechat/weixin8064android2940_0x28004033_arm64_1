package ch3;

import android.content.Context;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.radar.ui.RadarViewController;
import com.tencent.mm.pluginsdk.model.lbs.Location;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import rg0.j1;
import wk5.n0;
import wq4.n65;
import wq4.p65;

/* loaded from: classes13.dex */
public final class w implements u0 {

    /* renamed from: d */
    public final q f23877d;

    /* renamed from: e */
    public final Context f23878e;

    /* renamed from: f */
    public ru0.e f23879f;

    /* renamed from: g */
    public boolean f23880g;

    /* renamed from: h */
    public Location f23881h;

    /* renamed from: i */
    public a f23882i;

    /* renamed from: m */
    public s f23883m;

    /* renamed from: n */
    public final LinkedList f23884n;

    /* renamed from: o */
    public final Map f23885o;

    /* renamed from: p */
    public final Map f23886p;

    /* renamed from: q */
    public final Map f23887q;

    /* renamed from: r */
    public final Map f23888r;

    /* renamed from: s */
    public final Map f23889s;

    /* renamed from: t */
    public final e4 f23890t;

    /* renamed from: u */
    public final t f23891u;

    /* renamed from: v */
    public final ru0.c f23892v;

    public w(q delegate, Context context) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        kotlin.jvm.internal.o.g(context, "context");
        this.f23877d = delegate;
        this.f23878e = context;
        this.f23883m = s.f23870d;
        this.f23884n = new LinkedList();
        this.f23885o = new LinkedHashMap();
        this.f23886p = new LinkedHashMap();
        this.f23887q = new LinkedHashMap();
        this.f23888r = new LinkedHashMap();
        this.f23889s = new LinkedHashMap();
        this.f23890t = new e4(new u(this), false);
        this.f23891u = new t();
        this.f23892v = new v(this);
    }

    public final e a(n65 member, boolean z16) {
        kotlin.jvm.internal.o.g(member, "member");
        String UserName = member.f405437d;
        kotlin.jvm.internal.o.f(UserName, "UserName");
        e eVarB = b(UserName, z16);
        if (eVarB != null) {
            return eVarB;
        }
        String EncodeUserName = member.f405441h;
        kotlin.jvm.internal.o.f(EncodeUserName, "EncodeUserName");
        return b(EncodeUserName, z16);
    }

    public final e b(String str, boolean z16) {
        return z16 ? (e) ((LinkedHashMap) this.f23887q).get(str) : (e) ((LinkedHashMap) this.f23886p).get(str);
    }

    public final void c(String username, e state) {
        kotlin.jvm.internal.o.g(username, "username");
        kotlin.jvm.internal.o.g(state, "state");
        if (n0.K(username)) {
            return;
        }
        d(username, state);
        this.f23886p.put(username, state);
    }

    public final void d(String str, e eVar) {
        e eVar2 = (e) ((LinkedHashMap) this.f23886p).get(str);
        if (eVar2 == null || eVar2 == eVar) {
            return;
        }
        this.f23887q.put(str, eVar2);
    }

    public final void e(n65 n65Var) {
        if (n65Var != null) {
            String str = n65Var.f405437d;
            if (str == null && (str = n65Var.f405441h) == null) {
                str = "";
            }
            Map map = this.f23889s;
            if (map.containsKey(str)) {
                map.remove(str);
            } else {
                map.put(str, o.f23861d);
            }
        }
    }

    public final void f() {
        h();
        this.f23880g = false;
        this.f23881h = null;
        this.f23883m = s.f23870d;
        this.f23890t.d();
        if (this.f23879f == null) {
            ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
            this.f23879f = ru0.p.d();
        }
        this.f23883m = s.f23871e;
        ru0.e eVar = this.f23879f;
        if (eVar != null) {
            ((ru0.p) eVar).i(this.f23892v, true);
        }
    }

    public final void g() {
        this.f23880g = true;
        this.f23883m = s.f23870d;
        this.f23890t.d();
    }

    public final void h() {
        int iOrdinal = this.f23883m.ordinal();
        if (iOrdinal == 1) {
            g();
            return;
        }
        t tVar = this.f23891u;
        if (iOrdinal != 2) {
            if (iOrdinal != 3) {
                return;
            }
            g();
            tVar.sendEmptyMessageDelayed(1, 5000);
            return;
        }
        if (this.f23882i != null) {
            g();
            j1.d().d(this.f23882i);
            tVar.sendEmptyMessageDelayed(1, 5000);
        }
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 scene) {
        kotlin.jvm.internal.o.g(scene, "scene");
        int type = scene.getType();
        q qVar = this.f23877d;
        if (type != 425) {
            if (type != 602) {
                return;
            }
            if (i16 == 0 && i17 == 0) {
                s.e.a(scene);
                throw null;
            }
            ((RadarViewController) qVar).k(i16, i17, null, 0);
            return;
        }
        if (this.f23882i == scene) {
            a aVar = (a) scene;
            if (aVar.f23808d != 1) {
                ((RadarViewController) qVar).j(i16, i17, null, 0);
                return;
            }
            this.f23883m = s.f23873g;
            if (i16 != 0 || i17 != 0) {
                g();
                ((RadarViewController) qVar).j(i16, i17, null, 0);
                return;
            }
            com.tencent.mm.modelbase.o oVar = aVar.f23816o;
            long j16 = 3000;
            this.f23890t.c(j16, j16);
            com.tencent.mm.modelbase.o oVar2 = aVar.f23816o;
            p65 p65Var = (p65) (oVar2 != null ? oVar2.f66621b.f66604a : null);
            LinkedList linkedList = p65Var != null ? p65Var.f407157g : null;
            if (linkedList != null) {
                Iterator it = linkedList.iterator();
                while (it.hasNext()) {
                    n65 n65Var = (n65) it.next();
                    ((nr.a) ((or.e) bv4.n0.c(or.e.class))).da(n65Var.f405437d, 48, n65Var.f405442i);
                }
            }
            LinkedList linkedList2 = this.f23884n;
            if (linkedList != null) {
                linkedList2.clear();
                linkedList2.addAll(linkedList);
            }
            com.tencent.mm.modelbase.o oVar3 = aVar.f23816o;
            p65 p65Var2 = (p65) (oVar3 != null ? oVar3.f66621b.f66604a : null);
            ((RadarViewController) qVar).j(i16, i17, linkedList2, p65Var2 != null ? p65Var2.f407156f : 0);
        }
    }
}
