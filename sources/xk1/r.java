package xk1;

import android.os.RemoteException;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.o2;
import gj4.y2;
import java.util.HashSet;
import kotlinx.coroutines.h2;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class r implements o2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d0 f424395a;

    public r(d0 d0Var) {
        this.f424395a = d0Var;
    }

    public final boolean a(y2 y2Var, JsapiPermissionWrapper jsapiPermissionWrapper) {
        boolean zB = kotlin.jvm.internal.o.b(y2Var.f247564i, "notifyPageInfo");
        d0 d0Var = this.f424395a;
        if (zB) {
            d0Var.B1();
            d0Var.getClass();
            try {
                d0Var.F1(d0.G1(y2Var));
                d0Var.g0().c(y2Var.f247558c, "notifyPageInfo:ok", null);
                tj4.a.a(90);
                kotlinx.coroutines.l.d(h2.f293122d, null, null, new s(d0Var, null), 3, null);
                return true;
            } catch (RemoteException e16) {
                m2.n(d0Var.B1(), e16, "", new Object[0]);
                d0Var.g0().c(y2Var.f247558c, "notifyPageInfo:fail", null);
                tj4.a.a(91);
                return true;
            } catch (JSONException e17) {
                m2.n(d0Var.B1(), e17, "", new Object[0]);
                d0Var.g0().c(y2Var.f247558c, "notifyPageInfo:fail", null);
                tj4.a.a(91);
                return true;
            }
        }
        if (!kotlin.jvm.internal.o.b(y2Var.f247564i, "updatePageAuth")) {
            return false;
        }
        d0Var.B1();
        d0Var.getClass();
        tj4.a.a(80);
        String strI = d0Var.i();
        HashSet hashSet = d0Var.f424366b2;
        if (!hashSet.contains(strI)) {
            hashSet.add(strI);
            d0Var.P().r(strI, 8, new c0(d0Var, strI, y2Var));
            return true;
        }
        m2.e(d0Var.B1(), "updatePageAuth fail, url:%s already run", null);
        gj4.m mVarG0 = d0Var.g0();
        if (mVarG0 != null) {
            mVarG0.c(y2Var.f247558c, y2Var.f247564i + ":fail updating", null);
        }
        tj4.a.a(82);
        return true;
    }
}
