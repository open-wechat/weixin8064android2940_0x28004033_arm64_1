package com.tencent.mm.plugin.downloader.model;

import org.json.JSONObject;

/* loaded from: classes.dex */
public class l2 implements hx.z1 {

    /* renamed from: a */
    public final /* synthetic */ m2 f91718a;

    public l2(m2 m2Var) {
        this.f91718a = m2Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        m2 m2Var = this.f91718a;
        if (str != null) {
            m2Var.f91724f.d(t2.a(str), str);
            return;
        }
        if (jSONObject == null) {
            m2Var.f91724f.d(809, "fail");
            return;
        }
        long jOptLong = jSONObject.optLong("download_id", -1L);
        if (jOptLong <= 0) {
            m2Var.f91724f.d(809, "fail");
        } else {
            m2Var.f91724f.d(0, String.valueOf(jOptLong));
        }
    }
}
