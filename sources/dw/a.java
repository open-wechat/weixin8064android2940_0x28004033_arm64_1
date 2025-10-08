package dw;

import gl.u1;
import ht4.i0;
import ht4.l0;
import java.util.HashMap;
import java.util.Map;
import rg0.b0;
import rg0.j1;

/* loaded from: classes7.dex */
public class a extends l0 {

    /* renamed from: o, reason: collision with root package name */
    public static final String[] f216533o = {l0.getCreateSQLs(u1.f252765J, "ChatBotConfig")};

    /* renamed from: p, reason: collision with root package name */
    public static volatile a f216534p = null;

    /* renamed from: q, reason: collision with root package name */
    public static final Map f216535q = new HashMap(32);

    /* renamed from: d, reason: collision with root package name */
    public final i0 f216536d;

    /* renamed from: e, reason: collision with root package name */
    public final c f216537e;

    /* renamed from: f, reason: collision with root package name */
    public final c f216538f;

    /* renamed from: g, reason: collision with root package name */
    public final c f216539g;

    /* renamed from: h, reason: collision with root package name */
    public final c f216540h;

    /* renamed from: i, reason: collision with root package name */
    public final c f216541i;

    /* renamed from: m, reason: collision with root package name */
    public final c f216542m;

    /* renamed from: n, reason: collision with root package name */
    public final c f216543n;

    public a(i0 i0Var) {
        super(i0Var, u1.f252765J, "ChatBotConfig", f216533o);
        this.f216537e = new c(this, u1.f252768r, null);
        this.f216538f = new c(this, u1.f252769s, null);
        this.f216539g = new c(this, u1.f252770t, null);
        this.f216540h = new c(this, u1.f252771u, null);
        this.f216541i = new c(this, u1.f252772v, null);
        this.f216542m = new c(this, u1.f252773w, null);
        this.f216543n = new c(this, u1.f252774x, null);
        this.f216536d = i0Var;
    }

    public static a O0() {
        if (f216534p == null) {
            synchronized (a.class) {
                if (f216534p == null) {
                    HashMap map = new HashMap();
                    map.put(1570978641, new a$$a());
                    b0 b0VarU = j1.u();
                    b0VarU.c(b0VarU.f345459f.f427745b, map, false);
                    f216534p = new a(b0VarU.f345459f);
                }
            }
        }
        return f216534p;
    }
}
