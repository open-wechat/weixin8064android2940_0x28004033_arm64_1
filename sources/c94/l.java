package c94;

import android.app.ProgressDialog;
import android.content.Context;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.repairer.config.ting.RepairerConfigTingOpenAdType;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.pigeon.ting.TingADErrorCode;
import com.tencent.pigeon.ting.TingADResult;
import gf5.mz;
import gf5.zz;
import j11.w0;
import kotlin.Result;
import kotlin.jvm.internal.c0;
import kotlin.jvm.internal.h0;
import pa0.f2;
import rd5.t0;
import rd5.u0;
import tw4.e1;
import v55.c1;
import vj.j8;
import yr.b4;

/* loaded from: classes13.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public static final l f21068a = new l();

    /* renamed from: b, reason: collision with root package name */
    public static final Object f21069b = new Object();

    public static final void c(di5.l lVar, c0 c0Var, h0 h0Var, TingADErrorCode tingADErrorCode) {
        synchronized (f21069b) {
            if (c0Var.f292771d) {
                return;
            }
            c0Var.f292771d = true;
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(new TingADResult(Long.valueOf(tingADErrorCode.ordinal())))));
            d(h0Var);
        }
    }

    public static final void d(h0 h0Var) {
        ProgressDialog progressDialog = (ProgressDialog) h0Var.f292782d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        h0Var.f292782d = null;
    }

    public final void a(int i16, String str) {
        ((f2) ((j8) n0.c(j8.class))).fa("AdOpen", i16, str);
    }

    public final void b(zz adSchemeInfo, long j16, di5.l callback, Context context) {
        kotlin.jvm.internal.o.g(adSchemeInfo, "adSchemeInfo");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlin.jvm.internal.o.g(context, "context");
        mz mzVar = adSchemeInfo.f246802g[1] ? adSchemeInfo.f246799d : new mz();
        String str = mzVar.f242556i[1] ? mzVar.f242551d : "";
        m2.j("MicroMsg.TingAdHelper", "openAD appId:" + str + ", scene:" + j16, null);
        long jCurrentTimeMillis = System.currentTimeMillis();
        c0 c0Var = new c0();
        c0 c0Var2 = new c0();
        h0 h0Var = new h0();
        if (str == null || wk5.n0.K(str)) {
            c(callback, c0Var, h0Var, TingADErrorCode.OPEN_FAIL);
            return;
        }
        a(1, null);
        ((oc) ((b5) n0.c(b5.class))).fa("", str, -1, false);
        int i16 = 0;
        h0Var.f292782d = e1.P(context, js4.m.a(context).getString(R.string.f46545yv), js4.m.a(context).getString(R.string.f46576zq), true, true, new j(callback, c0Var, h0Var));
        u0 u0Var = t0.f344539d;
        k kVar = new k(h0Var, callback, c0Var);
        t0 t0Var = (t0) u0Var;
        t0Var.getClass();
        t0Var.z(kVar, 30000L, false);
        w0 w0Var = new w0();
        w0Var.f275952b = str;
        w0Var.f275967k = (int) j16;
        if (c1.f378898a.g(new RepairerConfigTingOpenAdType()) == 0) {
            i16 = 2;
        }
        w0Var.f275954c = i16;
        w0Var.f275971o = new i(callback, c0Var, h0Var);
        h0 h0Var2 = new h0();
        g gVar = new g(c0Var2, context, w0Var, h0Var2, c0Var, jCurrentTimeMillis, h0Var, callback, str);
        h0Var2.f292782d = gVar;
        ((t51.s) ((b4) n0.c(b4.class))).aa(str, gVar);
        ((oc) ((b5) n0.c(b5.class))).Pa(w0Var, new h(callback, c0Var, h0Var));
    }
}
