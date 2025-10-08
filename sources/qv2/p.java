package qv2;

import android.content.Context;
import android.graphics.Point;
import android.os.Build;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import fk.d0;
import fk.e0;
import fk.q0;
import fk.t0;
import fk.x;
import java.io.IOException;
import tq4.lf;
import vn.w0;
import zc1.n0;
import zc1.o0;

/* loaded from: classes8.dex */
public class p implements zc.h {
    private static final String TAG = "MicroMsg.LuggageGameJsRuntimeImpl";
    private boolean firstCreate = true;
    private Context mContext;
    private q0 mEngine;

    public p(Context context) {
        this.mContext = context;
        init();
    }

    @Override // vc.p
    public void addJavascriptInterface(Object obj, String str) {
        q0 q0Var = this.mEngine;
        q0Var.getClass();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        ((fk.a) q0Var.f230072b).h(new t0(q0Var, obj, str, JavascriptInterface.class), false);
    }

    @Override // zc.h
    public void destroy() {
        this.mEngine.c();
        ((fk.a) this.mEngine.f230072b).g();
        this.mContext = null;
    }

    @Override // vc.p
    public void evaluateJavascript(String str, ValueCallback valueCallback) {
        this.mEngine.d(str, new o(this, valueCallback));
    }

    @Override // vc.p
    public Context getContext() {
        return this.mContext;
    }

    @Override // vc.p
    public String getUserAgent() {
        return o0.a(a3.f181960a, "", (n0) uc.f.a(n0.class)) + " v8";
    }

    public void init() {
        boolean z16 = x.f230164a;
        e0 e0Var = new e0(null);
        if (e0Var.B == null) {
            e0Var.B = new q0(e0Var, e0Var.b(), new d0(e0Var));
        }
        q0 q0Var = e0Var.B;
        this.mEngine = q0Var;
        q0Var.f(1, new n(this));
        addJavascriptInterface(new l(), "WxGameJsCoreNative");
    }

    @Override // zc.h
    public void injectInitScript() throws IOException {
        this.mEngine.d(zc1.h.e("luggage_mm_adapter.js"), null);
        Point pointB = nk.b(a3.f181960a);
        int iA = ((pointB.y - nk.a(a3.f181960a)) - nk.h(a3.f181960a)) - nk.c(a3.f181960a);
        float fG = is4.a.g(a3.f181960a);
        String strC = w4.c(a3.f181960a);
        evaluateJavascript(String.format(zc1.h.e("game_jscore_system_info.js"), String.valueOf(pointB.x), String.valueOf(iA), String.valueOf(pointB.x), String.valueOf(pointB.y), String.valueOf(fG), strC, Build.BRAND, w0.m(), String.format("0x%08X", Integer.valueOf(lf.f366626g)), "Android-" + Build.VERSION.SDK_INT, k2.f(a3.f181960a), Boolean.valueOf(oj.C())), null);
    }
}
