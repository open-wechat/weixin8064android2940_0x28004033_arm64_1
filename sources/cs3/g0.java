package cs3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.vfs.w6;
import gl.d4;
import java.io.FileNotFoundException;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class g0 extends bs3.d {
    @Override // bs3.d
    public void c(bs3.b env, JSONObject data) throws IllegalAccessException, IllegalArgumentException, FileNotFoundException, InvocationTargetException {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.InstallDownloadTask");
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        long jOptLong = data.optLong(d4.COL_ID);
        String strOptString = data.optString("appId");
        boolean z16 = true;
        if (jOptLong <= 0) {
            if (strOptString == null || strOptString.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.InstallDownload", "the download id and app id are all empty!", null);
                b(g("the download id and app id are all empty!"));
                SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.InstallDownloadTask");
                return;
            }
        }
        ((gx.v1) ((hx.v1) bv4.n0.c(hx.v1.class))).getClass();
        hs1.g gVar = (hs1.g) ((com.tencent.mm.plugin.downloader.api.g) bv4.n0.c(com.tencent.mm.plugin.downloader.api.g.class));
        gVar.requireAccountInitialized();
        os1.b bVar = gVar.f264692d;
        if (strOptString != null && strOptString.length() != 0) {
            z16 = false;
        }
        os1.a aVarG0 = !z16 ? bVar.G0(strOptString) : bVar.O0(jOptLong);
        if (aVarG0 != null) {
            m70.a aVar = m70.a.f302915a;
            String str = aVarG0.field_downloadUrl;
            if (str == null) {
                str = "";
            }
            String strM = env.b().m();
            aVar.a(str, strM != null ? strM : "");
            if (aVarG0.field_status == 3 && w6.k(aVarG0.field_filePath)) {
                hx.f1 f1Var = (hx.f1) bv4.n0.c(hx.f1.class);
                m70.b.a(aVarG0.field_filePath, aVarG0.field_downloadUrl);
                long j16 = aVarG0.field_downloadId;
                f0 f0Var2 = new f0(this);
                ((gx.a) f1Var).getClass();
                rs1.l.a(j16, false, f0Var2);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("SnsAdJs.InstallDownload", "the download task isn't completed!!!", null);
                b(g("the download task isn't completed!!!"));
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("SnsAdJs.InstallDownload", "it can't find download info with the download id " + jOptLong + " or app id " + strOptString + '!', null);
            b(g("it can't find download info with the download id " + jOptLong + " or app id " + strOptString + '!'));
        }
        SnsMethodCalculate.markEndTimeMs("doAction", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.InstallDownloadTask");
    }
}
