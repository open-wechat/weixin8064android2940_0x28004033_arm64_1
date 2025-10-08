package com.tencent.mm.plugin.downloader.model;

import com.tencent.mm.plugin.lite.LiteAppCenter;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class p2 implements hx.z1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ hx.o1 f91752a;

    public p2(hx.o1 o1Var) {
        this.f91752a = o1Var;
    }

    @Override // hx.z1
    public void a(String str, JSONObject jSONObject) {
        hx.o1 o1Var = this.f91752a;
        if (str != null) {
            o1Var.d(t2.a(str), str);
        } else {
            o1Var.d(0, LiteAppCenter.FRAMEWORK_TYPE_NONE);
        }
    }
}
