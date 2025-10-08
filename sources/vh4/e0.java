package vh4;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import gc5.r0;
import gj4.y2;
import java.lang.ref.WeakReference;
import java.util.Map;
import mx3.t0;
import org.json.JSONException;
import r90.v3;
import v80.u1;
import w80.z1;

/* loaded from: classes4.dex */
public final class e0 extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final e0 f381829d = new e0();

    @Override // gj4.q2
    public boolean a(gj4.j env, y2 msg) throws JSONException {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "handleMsg params: " + msg.f247333a, null);
        Map map = msg.f247333a;
        int i16 = w4.i(a3.f181960a);
        gj4.g gVar = env.f247399d;
        if (i16 == -1) {
            m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "network status is non_network", null);
            gVar.c(msg.f247558c, "startAdQRScan:failed. Unreachable", null);
            return true;
        }
        String strE = o1.e(map, "scanUrl");
        String strE2 = o1.e(map, "uxInfo");
        if (x8.K0(strE)) {
            m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "scanUrl is isNullOrNil", null);
            ((q90.l) ((v3) n0.c(v3.class))).aa(strE2, 3, strE, 0);
            gVar.c(msg.f247558c, "startAdQRScan:failed. Params error", null);
            return true;
        }
        kotlin.jvm.internal.o.d(strE);
        if (!wk5.i0.w(strE, "http", false) && !wk5.i0.w(strE, "https", false)) {
            m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "scanUrl not start with http or https", null);
            ((q90.l) ((v3) n0.c(v3.class))).aa(strE2, 3, strE, 0);
            gVar.c(msg.f247558c, "startAdQRScan:failed.", null);
            return true;
        }
        ((q90.l) ((v3) n0.c(v3.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getAdImgFilePath", "com.tencent.mm.feature.sns.AdQRScanService");
        String str = t0.g() + t0.j("adId", strE);
        SnsMethodCalculate.markEndTimeMs("getAdImgFilePath", "com.tencent.mm.feature.sns.AdQRScanService");
        try {
            if (x8.K0(str) || !w6.k(str)) {
                wu0.f fVar = new wu0.f();
                fVar.f417280a = true;
                fVar.f417281b = true;
                fVar.f417285f = str;
                wu0.g gVarA = fVar.a();
                vu0.a aVarB = vu0.a.b();
                kotlin.jvm.internal.o.d(str);
                kotlin.jvm.internal.o.d(strE2);
                aVarB.d(strE, gVarA, new c0(env, msg, str, strE, strE2));
            } else {
                m2.j("MicroMsg.WebSearch.StartAdQRScanJSApi", "filePath not null and file is exist", null);
                kotlin.jvm.internal.o.d(str);
                kotlin.jvm.internal.o.d(strE2);
                e(env, msg, str, strE, strE2);
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.WebSearch.StartAdQRScanJSApi", "exp is " + th6, null);
        }
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 10000;
    }

    @Override // gj4.q2
    public String c() {
        return "startAdQRScan";
    }

    public final void e(gj4.j jVar, y2 y2Var, String str, String str2, String str3) {
        v3 v3Var = (v3) n0.c(v3.class);
        Context context = jVar.f247396a;
        d0 d0Var = new d0(jVar, y2Var, str3, str2);
        q90.l lVar = (q90.l) v3Var;
        lVar.getClass();
        SnsMethodCalculate.markStartTimeMs("onClickDirect", "com.tencent.mm.feature.sns.AdQRScanService");
        pw3.a0 a0Var = new pw3.a0(context, str3);
        q90.k kVar = new q90.k(lVar, d0Var);
        SnsMethodCalculate.markStartTimeMs("onClickDirectForSearchJsapi", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        if (a0Var.f331376p == null) {
            a0Var.f331376p = new Bundle();
        }
        a0Var.f331376p.putInt("qr_url_type_key", a0Var.f331367g);
        WeakReference weakReference = a0Var.f331375o;
        if (weakReference == null) {
            kVar.a(str2, false, "contextRef is null", a0Var.f331376p);
            a0Var.m();
            m2.s("SnsAdQRHelper", "onClickDirectForSearchJsapi, contextRef is null", null);
            SnsMethodCalculate.markEndTimeMs("onClickDirectForSearchJsapi", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
        } else {
            Context context2 = (Context) weakReference.get();
            if (context2 == null) {
                kVar.a(str2, false, "context is null", a0Var.f331376p);
                a0Var.m();
                m2.s("SnsAdQRHelper", "onClickDirectForSearchJsapi, contextRef get is null", null);
                SnsMethodCalculate.markEndTimeMs("onClickDirectForSearchJsapi", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
            } else {
                a0Var.f331368h = str;
                a0Var.f331369i = str2;
                m2.j("SnsAdQRHelper", "onClickDirectForSearchJsapi, filePath is " + a0Var.f331368h, null);
                if (TextUtils.isEmpty(a0Var.f331368h)) {
                    kVar.a(str2, false, "imgPath is empty", a0Var.f331376p);
                    a0Var.m();
                    SnsMethodCalculate.markEndTimeMs("onClickDirectForSearchJsapi", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    ((u1) ((z1) n0.c(z1.class))).getClass();
                    r0.f237424h.b(context2, jCurrentTimeMillis, a0Var.f331368h, new pw3.y(a0Var, kVar, str2));
                    SnsMethodCalculate.markEndTimeMs("onClickDirectForSearchJsapi", "com.tencent.mm.plugin.sns.data.SnsAdQRHelper");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onClickDirect", "com.tencent.mm.feature.sns.AdQRScanService");
    }
}
