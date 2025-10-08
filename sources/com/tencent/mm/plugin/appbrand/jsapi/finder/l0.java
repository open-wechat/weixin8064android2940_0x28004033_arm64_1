package com.tencent.mm.plugin.appbrand.jsapi.finder;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class l0 implements ue.k {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f76424a;

    /* renamed from: b */
    public final /* synthetic */ int f76425b;

    /* renamed from: c */
    public final /* synthetic */ m0 f76426c;

    public l0(m0 m0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f76426c = m0Var;
        this.f76424a = lVar;
        this.f76425b = i16;
    }

    @Override // ue.k
    public void onResult(int i16, Intent intent) {
        m0 m0Var = this.f76426c;
        try {
            try {
                JSONObject jSONObject = new JSONObject();
                int i17 = this.f76425b;
                com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f76424a;
                if (i16 == -1) {
                    jSONObject.put("isSuccess", true);
                    jSONObject.put("isCancel", false);
                    lVar.a(i17, a.a("", 0, jSONObject));
                } else if (i16 == 0) {
                    jSONObject.put("isSuccess", false);
                    jSONObject.put("isCancel", true);
                    lVar.a(i17, a.a("", 1, jSONObject));
                } else {
                    jSONObject.put("isSuccess", false);
                    jSONObject.put("isCancel", false);
                    lVar.a(i17, a.a("", i16, jSONObject));
                }
            } catch (Exception e16) {
                m2.j("MicroMsg.Finder.JsApiShareFinderEndorsementToFriend", e16.getMessage(), null);
            }
        } finally {
            m0Var.getClass();
        }
    }
}
