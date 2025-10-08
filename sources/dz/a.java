package dz;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.plugin.appbrand.service.h5;
import com.tencent.mm.plugin.game.luggage.p1;
import com.tencent.mm.plugin.game.luggage.s1;
import com.tencent.mm.sdk.platformtools.m2;
import d20.a0;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import qt1.s;
import rd5.t0;
import rd5.u0;

@cv4.b
/* loaded from: classes6.dex */
public class a extends w implements ez.e {

    /* renamed from: e, reason: collision with root package name */
    public static final String f217037e = vj0.b.u();

    /* renamed from: f, reason: collision with root package name */
    public static final String f217038f;

    /* renamed from: g, reason: collision with root package name */
    public static final String f217039g;

    /* renamed from: d, reason: collision with root package name */
    public final Set f217040d = new HashSet();

    static {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(vj0.b.h() + "/emoji/");
        sb6.append("egg_spring/");
        String string = sb6.toString();
        f217038f = string;
        f217039g = string + "innerLuckyBag.wxam";
    }

    public void aa(String str) {
        ((HashSet) this.f217040d).add(str);
        ((a0) ((e20.f) n0.c(e20.f.class))).getClass();
        if (p1.c(str) != null) {
            m2.j("MicroMsg.EggSpringFeatureService", "has prefetch %s", str);
            return;
        }
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_egg_preload_url, 1);
        m2.j("MicroMsg.EggSpringFeatureService", "prefetch %s: config %s", str, Integer.valueOf(iSa));
        if (iSa == 1) {
            e20.f fVar = (e20.f) n0.c(e20.f.class);
            ((e20.f) n0.c(e20.f.class)).getClass();
            c cVar = new c(this);
            ((a0) fVar).getClass();
            p1.e(s1.class, str, cVar);
        }
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        m2.j("MicroMsg.EggSpringFeatureService", "onAccountInitialized", null);
        ot4.d.b(new b(this), "init_egg_spring_dir");
        mv0.g gVarK = ((cu1.h) ((gz.g) ((s) n0.c(s.class))).aa()).K();
        if (gVarK == null || gVarK.f307228d.isEmpty()) {
            return;
        }
        Iterator it = gVarK.f307228d.iterator();
        while (it.hasNext()) {
            final mv0.e eVar = (mv0.e) it.next();
            if (eVar.f307211q == 5) {
                h5 h5Var = (h5) n0.c(h5.class);
                if (h5Var != null) {
                    mv0.h hVar = eVar.f307216v;
                    m2.j("MicroMsg.EggSpringFeatureService", "registerPkgSpecs success, username:%s, appId:%s", hVar.f307235e, hVar.f307234d);
                    mv0.h hVar2 = eVar.f307216v;
                    h5Var.xa(hVar2.f307235e, hVar2.f307234d, 1189);
                } else {
                    u0 u0Var = t0.f344539d;
                    Runnable runnable = new Runnable() { // from class: dz.a$$a
                        @Override // java.lang.Runnable
                        public final void run() {
                            h5 h5Var2 = (h5) n0.c(h5.class);
                            if (h5Var2 != null) {
                                mv0.e eVar2 = eVar;
                                mv0.h hVar3 = eVar2.f307216v;
                                m2.j("MicroMsg.EggSpringFeatureService", "registerPkgSpecs success by last check, username:%s, appId:%s", hVar3.f307235e, hVar3.f307234d);
                                mv0.h hVar4 = eVar2.f307216v;
                                h5Var2.xa(hVar4.f307235e, hVar4.f307234d, 1189);
                            }
                        }
                    };
                    t0 t0Var = (t0) u0Var;
                    t0Var.getClass();
                    t0Var.z(runnable, 10000L, false);
                    m2.j("MicroMsg.EggSpringFeatureService", "registerPkgSpecs Failed, IWxaPkgDownloaderExportService Null", null);
                }
            }
        }
    }
}
