package eg5;

import android.text.TextUtils;
import gg5.d1;
import gg5.o0;
import gg5.o3;
import gg5.r0;
import gg5.t0;
import gg5.w3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class o extends p {

    /* renamed from: f, reason: collision with root package name */
    public static o f221262f;

    public static p V() {
        if (f221262f == null) {
            f221262f = new o();
        }
        return f221262f;
    }

    @Override // eg5.p, gg5.m0
    public boolean I() {
        return false;
    }

    @Override // eg5.p
    public o0 U(gg5.j jVar) {
        o0 o0VarB = null;
        if (jVar == null) {
            return null;
        }
        boolean z16 = false;
        if (!com.tencent.xweb.b.m().h("enable_predown_core", "tools", false)) {
            w3.a(this.f247003a, "onConfigDownLoaded, config version:" + jVar.f246954c + ", disable predown core");
            a();
            if (d1.d(XWalkEnvironment.i())) {
                t0.d(1749L, 85);
            }
            if ("armeabi-v7a".equalsIgnoreCase(gg5.a.b())) {
                if (o3.c("arm64-v8a").f247047a != -1) {
                    o3.e(-1, null, "arm64-v8a");
                }
            } else if (o3.c("armeabi-v7a").f247047a != -1) {
                o3.e(-1, null, "armeabi-v7a");
            }
            return null;
        }
        String strG = com.tencent.xweb.b.m().g("pre_down_abi", "tools");
        w3.a(this.f247003a, "onConfigDownLoaded, config version:" + jVar.f246954c + ", enable predown core:" + strG);
        if (!TextUtils.isEmpty(strG) && !strG.equalsIgnoreCase(gg5.a.b())) {
            o0VarB = new r0().b(jVar, strG, this);
            if (o0VarB != null) {
                t0.e(577L, 240L, 1L);
            }
            v(o0VarB);
        }
        if (o0VarB != null) {
            w3.a(this.f247003a, "onConfigDownLoaded, pre download version:" + o0VarB.f247046m.f247011e);
            z16 = true;
        }
        o0 o0VarL = L(o0VarB);
        if (z16 && o0VarL == o0VarB) {
            if ("armeabi-v7a".equalsIgnoreCase(o0VarB.f247046m.f247024r)) {
                t0.e(577L, 236L, 1L);
            } else if ("arm64-v8a".equalsIgnoreCase(o0VarB.f247046m.f247024r)) {
                t0.e(577L, 237L, 1L);
            }
        }
        return o0VarL;
    }

    @Override // eg5.p, gg5.m0
    public String p() {
        return "XWebCorePredown";
    }
}
