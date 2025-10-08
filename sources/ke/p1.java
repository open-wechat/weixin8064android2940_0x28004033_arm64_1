package ke;

import android.app.Activity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.SkylineLogic;
import io.flutter.embedding.engine.FlutterEngine;

/* loaded from: classes8.dex */
public final class p1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f288677d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p1(z1 z1Var) {
        super(0);
        this.f288677d = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        FlutterEngine flutterEngine;
        StringBuilder sb6 = new StringBuilder("id:");
        z1 z1Var = this.f288677d;
        sb6.append(z1Var.f288746d);
        sb6.append(" attachToActivity platformPlugin:");
        sb6.append(z1Var.f288764y);
        m2.j("SkylineView", sb6.toString(), null);
        Activity activity = z1Var.f288763x;
        if (activity == null) {
            me.e eVar = z1Var.f288764y;
            if (eVar != null) {
                eVar.f304380b.setPlatformMessageHandler(null);
            }
            z1Var.f288764y = null;
        } else {
            me.e eVar2 = z1Var.f288764y;
            if ((eVar2 == null || !kotlin.jvm.internal.o.b(activity, eVar2.f304379a)) && (flutterEngine = SkylineLogic.getFlutterEngine(z1Var.f288746d)) != null) {
                z1Var.f288764y = new me.e(activity, flutterEngine.getPlatformChannel(), new o1());
            }
        }
        return oh5.f0.f319900a;
    }
}
