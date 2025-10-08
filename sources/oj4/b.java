package oj4;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import iw1.d0;
import iw1.e0;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import oy1.e;
import wk5.i0;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f320257a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final Set f320258b;

    static {
        HashSet hashSet = new HashSet();
        f320258b = hashSet;
        hashSet.add("https://open.weixin.qq.com");
    }

    public final void a(String str) {
        if (str == null || str.length() == 0) {
            return;
        }
        Set set = f320258b;
        synchronized (set) {
            ((HashSet) set).add(str);
        }
        m2.j("AdH5URLManager", "addDisableUrl, url=" + str, null);
    }

    public final boolean b(String str) {
        if (str == null || str.length() == 0) {
            return true;
        }
        if (!(!(str == null || str.length() == 0) && (i0.w(str, "http", false) || i0.w(str, "https", false)))) {
            return true;
        }
        Set set = f320258b;
        synchronized (set) {
            if (((HashSet) set).contains(str)) {
                return true;
            }
            Iterator it = ((HashSet) set).iterator();
            while (it.hasNext()) {
                if (i0.x((String) it.next(), str, false, 2, null)) {
                    return true;
                }
            }
            return false;
        }
    }

    public final boolean c() {
        try {
            int iSa = ((e) ((e0) n0.c(e0.class))).sa(d0.clicfg_ad_intercept_high_risk_h5, 0);
            m2.j("MicroMsg.WebViewHighRiskAdH5Interceptor", "isInterceptEnabled, expt=" + iSa, null);
            return iSa > 0;
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebViewHighRiskAdH5Interceptor", "isInterceptEnabled, exp=" + th6, null);
            return false;
        }
    }

    public final boolean d(String str) {
        if (str == null || str.length() == 0) {
            return false;
        }
        return wk5.n0.A(str, "adH5Redirect=1", false, 2, null);
    }
}
