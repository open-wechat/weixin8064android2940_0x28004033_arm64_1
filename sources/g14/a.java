package g14;

import android.app.Activity;
import android.os.Handler;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import i14.c0;
import i14.d0;
import java.lang.ref.WeakReference;

/* loaded from: classes15.dex */
public enum a {
    IML;

    public o a(Activity activity, c0 c0Var, d0 d0Var, Handler handler) {
        if (c0Var == null || d0Var == null) {
            m2.e("MicroMsg.SoterControllerFactory", "hy: reqmodel or resp model is null", null);
            return null;
        }
        if ((c0Var.f266236a & 1) != 0 && dd5.a.n(a3.f181960a)) {
            return new m(new WeakReference(activity), c0Var, d0Var, handler);
        }
        m2.e("MicroMsg.SoterControllerFactory", "hy: no matching: %d", Byte.valueOf(c0Var.f266236a));
        return null;
    }
}
