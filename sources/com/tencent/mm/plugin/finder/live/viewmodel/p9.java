package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Intent;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import org.json.JSONObject;
import qb2.ge;
import wq4.o15;
import wq4.yw3;

/* loaded from: classes2.dex */
public final class p9 {
    public p9(kotlin.jvm.internal.i iVar) {
    }

    public final Intent a(Intent intent, String str, o15 o15Var) {
        kotlin.jvm.internal.o.g(intent, "intent");
        intent.putExtra("FINDER_PRODUCT_LAST_GLOBAL_MSG_ID", str);
        if (o15Var != null) {
            intent.putExtra("FINDER_PRODUCT_TRACE_EXTRA_INFO", o15Var.toByteArray());
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", "fillTraceInfoToIntent lastGMsgId:" + str + ", traceExtraInfo:" + d(o15Var), null);
        return intent;
    }

    public final FinderJumpInfo b(String str, FinderJumpInfo jumpInfo) {
        kotlin.jvm.internal.o.g(jumpInfo, "jumpInfo");
        yw3 lite_app_info = jumpInfo.getLite_app_info();
        String string = lite_app_info != null ? lite_app_info.getString(2) : null;
        try {
            JSONObject jSONObject = new JSONObject(string == null ? "" : string);
            if (!(str == null || str.length() == 0)) {
                jSONObject.put("entrance_msg", str);
            }
            string = jSONObject.toString();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", "fillTraceInfoToLiteApp lastGMsgID:" + str + ", finalQuery:" + string, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderProductTraceUIC", th6, "", new Object[0]);
        }
        yw3 lite_app_info2 = jumpInfo.getLite_app_info();
        if (lite_app_info2 != null) {
            lite_app_info2.set(2, string);
        }
        return jumpInfo;
    }

    public final j11.w0 c(String str, j11.w0 bundle) {
        kotlin.jvm.internal.o.g(bundle, "bundle");
        j11.p0 p0Var = bundle.f275965i;
        ge geVar = p0Var instanceof ge ? (ge) p0Var : null;
        if (geVar == null) {
            geVar = new ge();
        }
        geVar.f334413u = str == null ? "" : str;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductTraceUIC", "fillTraceInfoToWeApp lastGMsgId:" + str + ", ", null);
        bundle.f275965i = geVar;
        return bundle;
    }

    public final String d(o15 o15Var) {
        if (o15Var == null) {
            return "";
        }
        return "feedId:" + ah0.v.t(o15Var.getLong(0)) + ", liveId:" + ah0.v.t(o15Var.getLong(1));
    }
}
