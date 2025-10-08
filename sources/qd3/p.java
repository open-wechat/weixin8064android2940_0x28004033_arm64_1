package qd3;

import android.content.Context;
import bv4.n0;
import bv4.w;
import com.tencent.mm.pluginsdk.model.app.d1;
import com.tencent.mm.pluginsdk.model.app.g0;
import com.tencent.mm.pluginsdk.model.app.y;
import com.tencent.mm.pluginsdk.model.app.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import rg0.j1;

@cv4.b
/* loaded from: classes9.dex */
public class p extends w {

    /* renamed from: d */
    public com.tencent.mm.pluginsdk.model.app.e f335660d;

    /* renamed from: e */
    public com.tencent.mm.pluginsdk.model.app.l f335661e;

    /* renamed from: f */
    public y f335662f;

    /* renamed from: g */
    public z f335663g;

    /* renamed from: h */
    public g0 f335664h;

    /* renamed from: i */
    public d1 f335665i;

    /* renamed from: m */
    public com.tencent.mm.pluginsdk.model.app.f f335666m;

    public static String Ba() {
        return j1.u().e() + "share_img_tmp/";
    }

    public static p Ca() {
        return (p) n0.c(p.class);
    }

    public static void aa() {
        if (w6.k(da()) || w6.v(da())) {
            return;
        }
        m2.e("XPinOpenApi", "checkAccOpenApiPath mkdirs failed", null);
    }

    public static String da() {
        return j1.u().e() + "openapi/";
    }

    public static com.tencent.mm.pluginsdk.model.app.f fa() {
        j1.b().c();
        if (Ca().f335666m == null) {
            Ca().f335666m = new com.tencent.mm.pluginsdk.model.app.f();
        }
        return Ca().f335666m;
    }

    public static com.tencent.mm.pluginsdk.model.app.l ga() {
        j1.b().c();
        if (Ca().f335661e == null) {
            Ca().f335661e = new com.tencent.mm.pluginsdk.model.app.l();
        }
        return Ca().f335661e;
    }

    public static y ma() {
        j1.b().c();
        if (Ca().f335662f == null) {
            Ca().f335662f = new y();
        }
        return Ca().f335662f;
    }

    public static z sa() {
        j1.b().c();
        if (Ca().f335663g == null) {
            Ca().f335663g = new z(j1.u().f345459f);
        }
        return Ca().f335663g;
    }

    public static d1 ya() {
        j1.b().c();
        if (Ca().f335665i == null) {
            Ca().f335665i = new d1();
        }
        return Ca().f335665i;
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        y yVar = Ca().f335662f;
        if (yVar != null) {
            fa().a(7, yVar);
        }
        com.tencent.mm.pluginsdk.model.app.l lVar = Ca().f335661e;
        if (lVar != null) {
            ((ArrayList) lVar.f178725b).clear();
            ((ArrayList) lVar.f178726c).clear();
            lVar.f178727d.clear();
        }
        d1 d1Var = Ca().f335665i;
        if (d1Var != null) {
            d1Var.f178629d.clear();
            fa().a(1, d1Var);
        }
        com.tencent.mm.pluginsdk.model.app.f fVar = this.f335666m;
        if (fVar != null) {
            fVar.getClass();
            j1.n().f345592b.s(452, fVar);
            x3.h(new com.tencent.mm.pluginsdk.model.app.i(fVar));
        }
        if (Ca().f335663g != null) {
            ((on0.f) Ca().f335663g.f178929d).clear();
        }
        this.f335660d = null;
        this.f335663g = null;
        m2.j("XPinOpenApi", "onAccountRelease", null);
    }
}
