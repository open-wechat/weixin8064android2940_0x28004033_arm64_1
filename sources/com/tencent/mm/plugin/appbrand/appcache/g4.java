package com.tencent.mm.plugin.appbrand.appcache;

import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.mapsdk.internal.rv;
import java.io.UnsupportedEncodingException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class g4 extends gt4.c {

    /* renamed from: d */
    public final /* synthetic */ o4 f71160d;

    public g4(o4 o4Var) {
        this.f71160d = o4Var;
    }

    @Override // gt4.c
    public void a() throws JSONException, UnsupportedEncodingException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LibIncrementalTestCase[incremental]", "WriteMockLibInfo enter", null);
        String strA = f8.a();
        boolean zK0 = com.tencent.mm.sdk.platformtools.x8.K0(strA);
        o4 o4Var = this.f71160d;
        if (zK0) {
            o4.r(o4Var, "!!MockLibInfo Path Error!!");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(ProviderConstants.API_COLNAME_FEATURE_VERSION, o4Var.f71303g);
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(strA);
            r6Var.l();
            r6Var.k();
            byte[] bytes = jSONObject.toString().getBytes(rv.f32703b);
            int iT = com.tencent.mm.vfs.w6.T(r6Var.o(), bytes, 0, bytes.length);
            if (iT == 0) {
                o4Var.p(o4Var.f71306m);
                return;
            }
            o4.r(o4Var, "MockLibInfo Write Error " + iT);
        } catch (Exception e16) {
            o4.r(o4Var, "MockLibInfo Write Exception " + e16.getMessage());
        }
    }
}
