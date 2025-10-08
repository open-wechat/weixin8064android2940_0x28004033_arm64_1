package ve1;

import android.os.Build;
import android.text.TextUtils;
import androidx.exifinterface.media.ExifInterface;
import com.eclipsesource.mmv8.V8ScriptEvaluateRequest;
import com.tencent.mm.plugin.appbrand.appcache.g0;
import com.tencent.mm.plugin.appbrand.appcache.u9;
import com.tencent.mm.plugin.appbrand.appcache.x3;
import com.tencent.mm.plugin.appbrand.appstorage.k1;
import com.tencent.mm.plugin.appbrand.ff;
import com.tencent.mm.plugin.appbrand.n9;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.e3;
import com.tencent.mm.sdk.platformtools.m2;
import fk.j3;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes8.dex */
public abstract class a extends n9 {
    @Override // com.tencent.mm.plugin.appbrand.n9
    public void a(ArrayList arrayList, String str, boolean z16, String str2) throws JSONException {
        super.a(arrayList, str, z16, str2);
        arrayList.add(new l(this.f81070a.n0() + "shared_buffer.js", zc1.h.e("wxa_library/shared_buffer.js"), (String) null, this.f81070a.getAppId(), this.f81070a.a0()));
        arrayList.add(new l(this.f81070a.n0() + "android.js", zc1.h.e("wxa_library/android.js"), (String) null, this.f81070a.getAppId(), this.f81070a.a0()));
        arrayList.add(new l(this.f81070a.n0() + "lazy_load.js", zc1.h.e("wxa_library/lazy_load.js"), (String) null, this.f81070a.getAppId(), this.f81070a.a0()));
        arrayList.add(e("WAWorker.js"));
        if (ym5.l.c("wxlib", str2) || g0.b(this.f81070a.getRuntime().f70472o.f72851g)) {
            return;
        }
        arrayList.add(new j3(this.f81070a.n0() + "WASourceMap.js", ff.c(this.f81070a)));
        arrayList.add(new j3(this.f81070a.n0() + "sourcemapSysinfo", String.format("typeof __wxSourceMap !== 'undefined' && (__wxSourceMap.__system = 'Android %s')", Build.VERSION.RELEASE)));
    }

    @Override // com.tencent.mm.plugin.appbrand.n9
    public j3 e(String str) {
        String strN = this.f81070a.z().n(str);
        V8ScriptEvaluateRequest v8ScriptEvaluateRequest = new V8ScriptEvaluateRequest();
        v8ScriptEvaluateRequest.scriptText = strN;
        v8ScriptEvaluateRequest.scriptType = 3;
        m2.e("MicroMsg.AppBrandWorkerContainerLU", "getCommLibScript(%s), fd is null, fallback to createTextEvalRequest", str);
        String str2 = this.f81070a.n0() + k1.i(str);
        String str3 = ExifInterface.GPS_MEASUREMENT_INTERRUPTED + this.f81070a.z().i();
        v8ScriptEvaluateRequest.scriptName = str2;
        v8ScriptEvaluateRequest.cacheCategory = str;
        v8ScriptEvaluateRequest.cacheKey = str3;
        l lVar = new l(str2, v8ScriptEvaluateRequest, (String) null, this.f81070a.getAppId(), this.f81070a.a0());
        lVar.f381268f = this.f81070a.z();
        return lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.n9
    public j3 f(String str) {
        j3 j3Var;
        if (TextUtils.isEmpty(this.f81070a.q0(str))) {
            x3 x3VarOpenReadPartialInfo = u9.o(this.f81070a.getRuntime(), false).openReadPartialInfo(str);
            if (x3VarOpenReadPartialInfo == null) {
                Object[] objArr = new Object[2];
                t8 t8Var = this.f81070a;
                objArr[0] = t8Var != null ? t8Var.getAppId() : null;
                objArr[1] = str;
                m2.s("MicroMsg.AppBrandWorkerContainerLU", "getUsrScript for appId:%s, path:%s, file not found", objArr);
                return null;
            }
            String str2 = this.f81070a.r0() + str;
            j3Var = new j3(str2, e3.d(str, x3VarOpenReadPartialInfo, str2));
        } else {
            j3Var = super.f(str);
        }
        return new l(j3Var, ff.a(this.f81070a.getRuntime(), str, this.f81070a.r0()), this.f81070a.getAppId(), this.f81070a.a0());
    }
}
