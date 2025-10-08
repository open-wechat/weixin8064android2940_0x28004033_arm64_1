package tk4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class k0 implements kf.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ z0 f365254a;

    public k0(z0 z0Var) {
        this.f365254a = z0Var;
    }

    @Override // kf.c
    public final void a(String str, int i16, int i17) throws JSONException {
        q qVar;
        z0 z0Var = this.f365254a;
        m2.s(z0Var.x(), "send video error event, what:%d, extra:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if (z0Var.J() && (qVar = z0Var.U) != null) {
            qVar.i();
            x3.h(new p(qVar));
            try {
                JSONObject jSONObjectC = qVar.c();
                String str2 = String.format(Locale.US, "%s(%d,%d)", Arrays.copyOf(new Object[]{str, Integer.valueOf(i16), Integer.valueOf(i17)}, 3));
                kotlin.jvm.internal.o.f(str2, "format(...)");
                jSONObjectC.put("errMsg", str2);
                qVar.a("onVideoError", jSONObjectC);
            } catch (JSONException e16) {
                m2.e(qVar.f365272a, "OnXWebVideoError fail", e16);
            }
        }
        kotlin.jvm.internal.o.d(str);
        b1 b1Var = z0Var.X;
        b1Var.getClass();
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.idkeyStat(1379L, 40L, 1L, false);
        m2.e("MicroMsg.WebViewVideoProfileReport", "onMediaPlayerVideoError, what:%s, extra:%s, msg:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (!x8.K0(str)) {
            if (wk5.i0.n(str, "MEDIA_ERR_NETWORK", true)) {
                g0Var.idkeyStat(1379L, 41L, 1L, false);
            } else if (wk5.i0.n(str, "MEDIA_ERR_DECODE", true)) {
                g0Var.idkeyStat(1379L, 42L, 1L, false);
            } else if (wk5.i0.n(str, "MEDIA_ERR_SRC_NOT_SUPPORTED", true)) {
                g0Var.idkeyStat(1379L, 43L, 1L, false);
            } else {
                g0Var.idkeyStat(1379L, 44L, 1L, false);
            }
        }
        a1 a1Var = b1Var.f365230a;
        a1Var.f365225m = i16;
        a1Var.f365226n = i17;
        a1Var.f365227o = str;
        z0Var.K();
    }
}
