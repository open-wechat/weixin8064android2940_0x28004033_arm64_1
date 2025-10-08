package ev0;

import com.tencent.mm.modelbase.n2;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.repairer.config.msgsync.RepairerConfigNewInitNetSceneOpt;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dv0.e2;
import dv0.m0;
import java.lang.reflect.InvocationTargetException;
import rd5.t0;
import rg0.j1;

/* loaded from: classes11.dex */
public final class w implements a {

    /* renamed from: a, reason: collision with root package name */
    public final a0 f224143a;

    /* renamed from: b, reason: collision with root package name */
    public final int f224144b;

    /* renamed from: c, reason: collision with root package name */
    public final int f224145c;

    /* renamed from: d, reason: collision with root package name */
    public final String f224146d;

    /* renamed from: e, reason: collision with root package name */
    public final m0 f224147e;

    public w(a0 reporter, int i16, int i17, String str, m0 initScene) {
        kotlin.jvm.internal.o.g(reporter, "reporter");
        kotlin.jvm.internal.o.g(initScene, "initScene");
        this.f224143a = reporter;
        this.f224144b = i16;
        this.f224145c = i17;
        this.f224146d = str;
        this.f224147e = initScene;
    }

    @Override // ev0.a
    public y a(t initController) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        kotlin.jvm.internal.o.g(initController, "initController");
        Object objL = j1.u().d().l(8198, null);
        e2.f216291a.d(x8.h(objL instanceof String ? (String) objL : null), false);
        j1.u().d().w(8197, "");
        j1.u().d().w(8198, "");
        j1.u().d().w(15, 1);
        j1.u().d().i(true);
        boolean z16 = qy1.d.g().c(new RepairerConfigNewInitNetSceneOpt()) == 1;
        m2.j("MicroMsg.NetSceneInit.dkInit", "InitEnd isNetSceneOpt:%s", Boolean.valueOf(z16));
        if (z16) {
            u0 u0Var = initController.f224124h;
            int i16 = this.f224145c;
            int i17 = this.f224144b;
            if (u0Var != null) {
                u0Var.onSceneEnd(i17, i16, this.f224146d, this.f224147e);
            }
            this.f224143a.b(i17, i16, initController.f224127n, initController.f224121e);
            n2.f66615a.a();
            m5.a.b("newinit", 10086);
        } else {
            j1.e().j(new v(initController, this));
        }
        m2.j("MicroMsg.NetSceneInit.dkInit", "removeBlockDetect", null);
        ((t0) t0.f344539d).A("initBlockDetector");
        return y.f224150d;
    }

    @Override // ev0.a
    public String b() {
        return "InitTaskEnd@" + hashCode();
    }
}
