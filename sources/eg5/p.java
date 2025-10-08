package eg5;

import android.text.TextUtils;
import com.tencent.xweb.g2;
import com.tencent.xweb.t0;
import com.tencent.xweb.u0;
import gg5.n0;
import gg5.o0;
import gg5.r0;
import gg5.w3;
import gg5.x3;
import gg5.y3;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class p extends gg5.m0 {

    /* renamed from: e */
    public static p f221263e;

    public static p T() {
        if (f221263e == null) {
            f221263e = new p();
        }
        return f221263e;
    }

    @Override // gg5.m0
    public boolean I() {
        if (!(2000 <= XWalkEnvironment.h())) {
            if (!"true".equalsIgnoreCase(com.tencent.xweb.b.m().g("dis_update_immediately_when_no_xweb", "tools"))) {
                if (i().f247037d > 0) {
                    w3.a(this.f247003a, "needForceUpdate, update failed before, do not force update");
                    if (!"true".equalsIgnoreCase(com.tencent.xweb.b.m().g("allow_failed_schedule_force_update", "tools"))) {
                        return false;
                    }
                }
                w3.a(this.f247003a, "needForceUpdate, no availableVersion installed, do start download");
                return true;
            }
            w3.a(this.f247003a, "needForceUpdate, no availableVersion but dis_update_immediately_when_no_xweb is true");
        }
        return false;
    }

    public f S(o0 o0Var) {
        String str;
        int i16;
        String str2;
        int i17;
        int i18;
        String str3;
        String str4;
        boolean z16;
        boolean z17;
        String str5;
        String str6;
        try {
            boolean z18 = o0Var.f247043j;
            n0 n0Var = o0Var.f247046m;
            if (z18) {
                String str7 = o0Var.f247039f;
                if (str7 != null && !str7.isEmpty() && (str5 = n0Var.f247016j) != null && !str5.isEmpty()) {
                    String str8 = n0Var.f247016j;
                    String str9 = o0Var.f247039f;
                    str = o0Var.f247040g;
                    i16 = n0Var.f247011e;
                    str2 = n0Var.f247024r;
                    i17 = n0Var.f247030x;
                    i18 = n0Var.f247028v;
                    str3 = str8;
                    str4 = str9;
                    z16 = true;
                    z17 = z16;
                }
                str = o0Var.f247040g;
                i16 = n0Var.f247011e;
                str2 = n0Var.f247024r;
                i17 = n0Var.f247030x;
                i18 = n0Var.f247028v;
                str3 = null;
                str4 = null;
                z16 = false;
                z17 = true;
            } else {
                String str10 = o0Var.f247039f;
                if (str10 == null || str10.isEmpty()) {
                    String str11 = o0Var.f247040g;
                    i16 = n0Var.f247011e;
                    str2 = n0Var.f247024r;
                    i17 = n0Var.f247030x;
                    i18 = n0Var.f247028v;
                    str = str11;
                    str6 = null;
                } else {
                    str6 = o0Var.f247039f;
                    str = o0Var.f247040g;
                    i16 = n0Var.f247011e;
                    str2 = n0Var.f247024r;
                    i17 = n0Var.f247030x;
                    i18 = n0Var.f247028v;
                    u0 u0Var = t0.f204586a;
                    if (x3.f().getBoolean("enableDebugPackage", false)) {
                        str = "http://dldir1.qq.com/weixin/android/wxwebtest/datafile/config/packagefile/runtime_package.zip";
                    } else {
                        str4 = null;
                        str3 = str6;
                        z17 = false;
                        z16 = true;
                    }
                }
                str4 = null;
                str3 = str6;
                z16 = false;
                z17 = z16;
            }
            return new f(this, z16, str3, z17, i17, str4, str, i16, n0Var.f247012f, o0Var.f247041h, n0Var.f247023q, str2, i18, o0Var.f247044k);
        } catch (Throwable th6) {
            w3.d(this.f247003a, "getUpdateConfig error", th6);
            return null;
        }
    }

    public o0 U(gg5.j jVar) {
        if (jVar == null) {
            return null;
        }
        w3.a(this.f247003a, "onConfigDownLoaded, config version:" + jVar.f246954c + ", runtime abi:" + gg5.a.b());
        if (g2.a()) {
            k kVar = XWalkEnvironment.f321767a;
            if (!(!TextUtils.isEmpty(y3.d()))) {
                w3.a(this.f247003a, "onConfigDownLoaded, forbid download code");
                return null;
            }
        }
        o0 o0VarB = new r0().b(jVar, gg5.a.b(), this);
        v(o0VarB);
        o0 o0VarL = L(o0VarB);
        if (o0VarL != null) {
            w3.a(this.f247003a, "onConfigDownLoaded, download apk version:" + o0VarL.f247046m.f247011e);
        }
        return o0VarL;
    }

    @Override // gg5.m0
    public String j(boolean z16) {
        return !z16 ? com.tencent.xweb.b.m().g("UPDATE_SPEED_CONFIG", "tools") : com.tencent.xweb.b.m().g("UPDATE_FORWARD_SPEED_CONFIG", "tools");
    }

    @Override // gg5.m0
    public String p() {
        return "XWebCore";
    }

    @Override // gg5.m0
    public synchronized boolean u() {
        if (!super.u()) {
            return false;
        }
        if (i().f247046m.f247011e > XWalkEnvironment.g(i().f247046m.f247024r)) {
            return true;
        }
        w3.g(this.f247003a, "hasScheduler, scheduler config version lower than current version");
        return false;
    }
}
