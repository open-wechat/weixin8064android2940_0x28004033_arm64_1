package com.tencent.mm.plugin.appbrand.v8_snapshot;

import com.tencent.mm.sdk.platformtools.r4;
import kotlin.Result;
import kotlin.ResultKt;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h1 f85479a = new h1();

    public static final WxaPkgV8SnapshotInfo a(JSONObject jSONObject) {
        NodeFakeCommLibReader nodeFakeCommLibReader = new NodeFakeCommLibReader(null, 1, null);
        String strA = j2.a(nodeFakeCommLibReader);
        String strB = j2.b(nodeFakeCommLibReader);
        kotlin.jvm.internal.o.d(strB);
        int iPkgVersion = nodeFakeCommLibReader.f85410d.pkgVersion();
        l3 l3Var = l3.f85525i;
        String strOptString = jSONObject.optString("snapshotPath");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        long jOptLong = jSONObject.optLong("snapshotLastModified", 0L);
        long jOptLong2 = jSONObject.optLong("snapshotLength", 0L);
        String strOptString2 = jSONObject.optString("snapshotBaseConfig", "{}");
        kotlin.jvm.internal.o.f(strOptString2, "optString(...)");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("snapshotMetaInfo");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        String strOptString3 = jSONObject.optString("snapshotNodeConfig");
        kotlin.jvm.internal.o.f(strOptString3, "optString(...)");
        return new WxaPkgV8SnapshotInfo(0, strA, strB, iPkgVersion, l3Var, strOptString, jOptLong, jOptLong2, strOptString2, jSONObjectOptJSONObject, true, strOptString3, 0, 0, 0, 28673, null);
    }

    public final WxaPkgV8SnapshotInfo b() {
        Object objM311constructorimpl;
        r4 r4VarA = com.tencent.mm.plugin.appbrand.app.k0.f70805a.a();
        if (r4VarA == null) {
            return null;
        }
        StringBuilder sb6 = new StringBuilder("NodeOnlySnapshotInfo#");
        int i16 = s3.f85572d;
        sb6.append(s3.f85572d);
        String string = r4VarA.getString(sb6.toString(), null);
        if (string == null) {
            return null;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(a(new JSONObject(string)));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        return (WxaPkgV8SnapshotInfo) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
    }
}
