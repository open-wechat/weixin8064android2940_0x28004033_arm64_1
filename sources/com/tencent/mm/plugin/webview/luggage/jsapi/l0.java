package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.plugin.handoff.model.HandOffURL;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;
import wq4.eg4;

/* loaded from: classes6.dex */
public class l0 extends s5 {
    @Override // zc.c
    public String b() {
        return "currentMpInfo";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        JSONObject jSONObject = bVar.f443392b.f380908c;
        String icon = jSONObject.optString("brandIcon");
        String strOptString = jSONObject.optString("brandName");
        String strOptString2 = jSONObject.optString(FFmpegMetadataRetriever.METADATA_KEY_TITLE);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCurrentMpInfo", "doCurrentMpInfo brandIcon:%s", icon);
        if (!x8.K0(icon)) {
            ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).D.a2(icon);
            com.tencent.mm.plugin.webview.luggage.x3 x3Var = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).E;
            x3Var.getClass();
            kotlin.jvm.internal.o.g(icon, "icon");
            x3Var.f172656z = icon;
            x3Var.K(icon);
        }
        if (!x8.K0(strOptString)) {
            com.tencent.mm.plugin.webview.luggage.x3 x3Var2 = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).E;
            MultiTaskInfo multiTaskInfo = x3Var2.f13397a;
            eg4 eg4VarE0 = multiTaskInfo != null ? multiTaskInfo.E0() : null;
            if (eg4VarE0 != null) {
                eg4VarE0.set(0, strOptString);
            }
            x3Var2.I();
        }
        if (!x8.K0(strOptString2)) {
            ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).D.b2(strOptString2);
            ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).E.L(strOptString2);
        }
        HandOffURL handOffURL = ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).F;
        if (handOffURL != null) {
            if (icon == null) {
                icon = "";
            }
            handOffURL.setIcon(icon);
            if (!x8.K0(strOptString)) {
                ((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).F.setTitle(strOptString);
            }
            ((mx2.i) bv4.n0.c(mx2.i.class)).qb(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).F);
        }
        bVar.a();
    }
}
