package x84;

import com.tencent.mm.plugin.report.service.g0;
import gf5.jx;
import gf5.vc0;
import kotlin.jvm.internal.o;
import vj.k8;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public static final e f421531a = new e();

    public void a(jx jxVar, k8 action, vc0 enterScene) {
        o.g(action, "action");
        o.g(enterScene, "enterScene");
        action.toString();
        enterScene.toString();
        if (jxVar != null) {
            jxVar.c();
        }
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[8];
        objArr[0] = Long.valueOf(System.currentTimeMillis());
        objArr[1] = 0;
        String strC = jxVar != null ? jxVar.c() : null;
        if (strC == null) {
            strC = "";
        }
        objArr[2] = strC;
        objArr[3] = Integer.valueOf(action.f383149d);
        objArr[4] = 0;
        objArr[5] = "";
        objArr[6] = 0;
        objArr[7] = Integer.valueOf(enterScene.f245476d);
        g0Var.c(31200, objArr);
    }
}
