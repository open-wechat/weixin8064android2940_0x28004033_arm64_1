package gs0;

import android.content.Context;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.dialog.o3;
import di5.l;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;

/* loaded from: classes6.dex */
public final class g {

    /* renamed from: a */
    public static final g f255585a = new g();

    /* renamed from: b */
    public static final oh5.g f255586b = h.a(a.f255576d);

    public boolean a(String scene) {
        o.g(scene, "scene");
        boolean z16 = b().getBoolean(scene.concat("_enabled"), false);
        m2.j("MaasPermissionCheckHelp", "checkPermission for " + scene + ", hasPermission: " + z16, null);
        return z16;
    }

    public final r4 b() {
        return (r4) ((n) f255586b).getValue();
    }

    public void c(String scene, Context context, l resultOk, l resultFail) {
        o.g(scene, "scene");
        o.g(context, "context");
        o.g(resultOk, "resultOk");
        o.g(resultFail, "resultFail");
        d(scene, context, false, R.layout.c9b, resultOk, resultFail);
    }

    public final void d(String str, Context context, boolean z16, int i16, l lVar, l lVar2) {
        View view;
        if (b().getBoolean(str + "_enabled", false)) {
            m2.j("MaasPermissionCheckHelp", "requestPermission has permission, no need to request for " + str, null);
            lVar.invoke(Boolean.FALSE);
            return;
        }
        m2.j("MaasPermissionCheckHelp", "requestPermission for " + str, null);
        b().putBoolean(str + "_requested", true);
        o3 o3Var = new o3(context, 1, 0, true);
        o3Var.m(context.getText(R.string.sg), context.getText(R.string.hh_));
        Button button = o3Var.f198548t;
        if (button != null) {
            oj.p0(button.getPaint());
        }
        Button button2 = o3Var.f198549u;
        if (button2 != null) {
            oj.p0(button2.getPaint());
        }
        o3Var.i(i16);
        if (o.b(str, "scene_finder_v2") && (view = o3Var.f198538g) != null) {
            ((TextView) view.findViewById(R.id.q9l)).setText(R.string.lnd);
        }
        o3Var.l(new b(lVar2));
        d dVar = new d(lVar2, o3Var);
        f fVar = new f(str, lVar, o3Var);
        o3Var.D = dVar;
        o3Var.E = fVar;
        o3Var.A();
    }
}
