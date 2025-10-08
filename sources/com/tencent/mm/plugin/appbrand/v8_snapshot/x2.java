package com.tencent.mm.plugin.appbrand.v8_snapshot;

import android.os.SystemClock;
import com.eclipsesource.mmv8.snapshot.CreateSnapshotResult;
import com.tencent.mm.autogen.mmdata.rpt.AndroidWAServiceLibSnapshotQualityStruct;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f85590d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ICommLibReader f85591e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f85592f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f85593g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f85594h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ di5.a f85595i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(long j16, ICommLibReader iCommLibReader, kotlin.jvm.internal.h0 h0Var, boolean z16, boolean z17, di5.a aVar) {
        super(1);
        this.f85590d = j16;
        this.f85591e = iCommLibReader;
        this.f85592f = h0Var;
        this.f85593g = z16;
        this.f85594h = z17;
        this.f85595i = aVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        String strValueOf;
        String str;
        com.tencent.mm.vfs.x1 x1VarM;
        com.tencent.mm.vfs.x1 x1VarM2;
        CreateSnapshotResult result = (CreateSnapshotResult) obj;
        kotlin.jvm.internal.o.g(result, "result");
        j3 j3Var = j3.f85495a;
        long j16 = this.f85590d;
        ICommLibReader commLibReader = this.f85591e;
        l3 category = ((WxaPkgV8SnapshotInfo) this.f85592f.f292782d).f85420h;
        boolean z16 = this.f85593g;
        kotlin.jvm.internal.o.g(commLibReader, "commLibReader");
        kotlin.jvm.internal.o.g(category, "category");
        long jUptimeMillis = SystemClock.uptimeMillis() - j16;
        k2.f85501a.getClass();
        if (k2.f85503c) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", "onCreateSnapshotEnd, costTimeMs: " + jUptimeMillis + ", commLibReader: " + j3Var.t(commLibReader) + ", category: " + category + ", result: " + result + ", isNodeSnapshot: " + z16, null);
            if (result instanceof CreateSnapshotResult.Success) {
                StringBuilder sb6 = new StringBuilder("onCreateSnapshotEnd, snapshotSize: ");
                z7 z7VarA = z7.a(((CreateSnapshotResult.Success) result).snapshotPath);
                String str2 = z7VarA.f199965f;
                if (str2 != null) {
                    String strK = e8.k(str2, false, false);
                    if (!str2.equals(strK)) {
                        z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
                sb6.append((z2VarO.a() && (x1VarM2 = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM2.f199919c : 0L);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaCommLibV8SnapshotStats", sb6.toString(), null);
            }
        }
        if (j3Var.b()) {
            if (result instanceof CreateSnapshotResult.Success) {
                z7 z7VarA2 = z7.a(((CreateSnapshotResult.Success) result).snapshotPath);
                String str3 = z7VarA2.f199965f;
                if (str3 != null) {
                    String strK2 = e8.k(str3, false, false);
                    if (!str3.equals(strK2)) {
                        z7VarA2 = new z7(z7VarA2.f199963d, z7VarA2.f199964e, strK2, z7VarA2.f199966g, z7VarA2.f199967h);
                    }
                }
                com.tencent.mm.vfs.z2 z2VarO2 = com.tencent.mm.vfs.a3.f199467a.o(z7VarA2, null);
                strValueOf = String.valueOf((z2VarO2.a() && (x1VarM = z2VarO2.f199952a.m(z2VarO2.f199953b)) != null) ? x1VarM.f199919c : 0L);
                str = "1";
            } else {
                strValueOf = result instanceof CreateSnapshotResult.Failure ? String.valueOf(((CreateSnapshotResult.Failure) result).errno) : "-201";
                str = "0";
            }
            AndroidWAServiceLibSnapshotQualityStruct androidWAServiceLibSnapshotQualityStruct = new AndroidWAServiceLibSnapshotQualityStruct();
            androidWAServiceLibSnapshotQualityStruct.f52445d = 5;
            androidWAServiceLibSnapshotQualityStruct.r(j3Var.t(commLibReader));
            androidWAServiceLibSnapshotQualityStruct.s(fk.x.b());
            androidWAServiceLibSnapshotQualityStruct.f52448g = jUptimeMillis;
            androidWAServiceLibSnapshotQualityStruct.p(str);
            androidWAServiceLibSnapshotQualityStruct.q(strValueOf);
            androidWAServiceLibSnapshotQualityStruct.f52451j = androidWAServiceLibSnapshotQualityStruct.b("ActionParams3", category.f85527d, true);
            androidWAServiceLibSnapshotQualityStruct.f52452k = androidWAServiceLibSnapshotQualityStruct.b("ActionParams4", z16 ? "1" : "0", true);
            androidWAServiceLibSnapshotQualityStruct.k();
        }
        if (result instanceof CreateSnapshotResult.Success) {
            kotlin.jvm.internal.h0 h0Var = this.f85592f;
            WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo = (WxaPkgV8SnapshotInfo) h0Var.f292782d;
            CreateSnapshotResult.Success success = (CreateSnapshotResult.Success) result;
            boolean z17 = this.f85593g;
            wxaPkgV8SnapshotInfo.getClass();
            r6 r6Var = new r6(success.snapshotPath);
            String snapshotPath = success.snapshotPath;
            kotlin.jvm.internal.o.f(snapshotPath, "snapshotPath");
            long jY = r6Var.y();
            long jZ = r6Var.z();
            o3 o3Var = WxaPkgV8SnapshotInfo.f85413v;
            String str4 = (String) ((oh5.n) WxaPkgV8SnapshotInfo.f85414w).getValue();
            kotlin.jvm.internal.o.f(str4, "access$getCurSnapshotBaseConfig(...)");
            Map<String, Integer> contextNameToSnapshotIndexMap = success.contextNameToSnapshotIndexMap;
            kotlin.jvm.internal.o.f(contextNameToSnapshotIndexMap, "contextNameToSnapshotIndexMap");
            JSONObject jSONObject = new JSONObject();
            try {
                for (Map.Entry<String, Integer> entry : contextNameToSnapshotIndexMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue().intValue());
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaPkgV8SnapshotInfo", "generateMetaInfo, failure since " + e16, null);
            }
            String str5 = (String) ((oh5.n) WxaPkgV8SnapshotInfo.f85415x).getValue();
            kotlin.jvm.internal.o.f(str5, "access$getCurSnapshotNodeFlag(...)");
            h0Var.f292782d = WxaPkgV8SnapshotInfo.b(wxaPkgV8SnapshotInfo, 0, null, null, 0, null, snapshotPath, jY, jZ, str4, jSONObject, z17, str5, 0, 0, 0, 24607, null);
            ((rd5.t0) rd5.t0.f344539d).q(new w2(this.f85592f), "MicroMsg.WxaCommLibV8SnapshotServiceImpl");
            if (this.f85594h) {
                WxaPkgV8SnapshotInfo wxaPkgV8SnapshotInfo2 = (WxaPkgV8SnapshotInfo) this.f85592f.f292782d;
                k2.f85501a.getClass();
                if (k2.f85503c) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.NodeOnlySnapshotQuickAccessible", "snapshotInfo#set, value: " + wxaPkgV8SnapshotInfo2, null);
                }
                if (wxaPkgV8SnapshotInfo2 == null) {
                    r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
                    if (r4VarA != null) {
                        r4VarA.remove("NodeOnlySnapshotInfo#" + s3.f85572d);
                    }
                } else {
                    r4 r4VarA2 = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
                    if (r4VarA2 != null) {
                        String str6 = "NodeOnlySnapshotInfo#" + s3.f85572d;
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("snapshotPath", wxaPkgV8SnapshotInfo2.f85421i);
                        jSONObject2.put("snapshotLastModified", wxaPkgV8SnapshotInfo2.f85422m);
                        jSONObject2.put("snapshotLength", wxaPkgV8SnapshotInfo2.f85423n);
                        jSONObject2.put("snapshotBaseConfig", wxaPkgV8SnapshotInfo2.f85424o);
                        jSONObject2.put("snapshotMetaInfo", wxaPkgV8SnapshotInfo2.f85425p);
                        jSONObject2.put("snapshotNodeConfig", wxaPkgV8SnapshotInfo2.f85427r);
                        r4VarA2.putString(str6, jSONObject2.toString());
                    }
                }
            }
        }
        this.f85595i.invoke();
        return oh5.f0.f319900a;
    }
}
