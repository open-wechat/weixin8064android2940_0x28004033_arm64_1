package lx0;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import mx0.c0;
import mx0.y;
import nx0.g1;
import nx0.q0;
import ox0.t1;
import rg0.j1;

@cv4.b
/* loaded from: classes4.dex */
public class l extends w implements c0 {

    /* renamed from: n */
    public static final HashMap f301245n;

    /* renamed from: d */
    public wx0.d f301246d;

    /* renamed from: e */
    public wx0.b f301247e;

    /* renamed from: f */
    public wx0.l f301248f;

    /* renamed from: g */
    public wx0.h f301249g;

    /* renamed from: h */
    public wx0.j f301250h;

    /* renamed from: i */
    public q0 f301251i;

    /* renamed from: m */
    public wx0.f f301252m;

    static {
        HashMap map = new HashMap();
        f301245n = map;
        map.put(-923510998, new e());
        map.put(1560773163, new f());
        map.put(-565094361, new g());
        map.put(64785613, new h());
        map.put(-256987579, new i());
        map.put(340868664, new j());
        map.put(-862743677, new k());
    }

    public wx0.b aa() {
        j1.b().c();
        if (this.f301247e == null) {
            j1.i();
            this.f301247e = new wx0.b(j1.u().f345459f);
        }
        return this.f301247e;
    }

    public wx0.d da() {
        j1.b().c();
        if (this.f301246d == null) {
            j1.i();
            this.f301246d = new wx0.d(j1.u().f345459f);
        }
        return this.f301246d;
    }

    public wx0.f fa() {
        j1.b().c();
        if (this.f301252m == null) {
            j1.i();
            this.f301252m = new wx0.f(j1.u().f345459f);
        }
        return this.f301252m;
    }

    public q0 ga() {
        j1.b().c();
        if (this.f301251i == null) {
            j1.i();
            this.f301251i = new q0(j1.u().f345459f);
        }
        return this.f301251i;
    }

    public wx0.h ma() {
        j1.b().c();
        if (this.f301249g == null) {
            j1.i();
            this.f301249g = new wx0.h(j1.u().f345459f);
        }
        return this.f301249g;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        m2.j("MicroMsg.PluginOpenIM", "onAccountInitialized", null);
        ((t1) ((y) n0.c(y.class))).getClass();
        g1 g1Var = g1.f315038d;
        j1.d().a(4010, g1Var);
        j1.d().a(6849, g1Var);
        j1.d().a(5997, g1Var);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.PluginOpenIM", "onAccountRelease", null);
        ((t1) ((y) n0.c(y.class))).getClass();
        g1 g1Var = g1.f315038d;
        j1.d().s(4010, g1Var);
        j1.d().s(6849, g1Var);
        j1.d().s(5997, g1Var);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        if (a3.q()) {
            so4.b.b(new ay0.a(), "//im");
        } else {
            if (a3.v()) {
                return;
            }
            a3.m();
        }
    }

    public wx0.j sa() {
        j1.b().c();
        if (this.f301250h == null) {
            j1.i();
            this.f301250h = new wx0.j(j1.u().f345459f);
        }
        return this.f301250h;
    }

    public wx0.l ya() {
        j1.b().c();
        if (this.f301248f == null) {
            j1.i();
            this.f301248f = new wx0.l(j1.u().f345459f);
        }
        return this.f301248f;
    }
}
