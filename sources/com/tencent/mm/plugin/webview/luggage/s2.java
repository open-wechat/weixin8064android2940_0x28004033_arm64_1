package com.tencent.mm.plugin.webview.luggage;

import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class s2 implements nj4.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v2 f172585a;

    public s2(v2 v2Var) {
        this.f172585a = v2Var;
    }

    @Override // nj4.o
    public void a(String str, JSONObject jSONObject) {
        v2 v2Var = this.f172585a;
        ((HashSet) v2Var.f172605a.L.f172627e).add("sendAppMessage");
        v2Var.f172605a.f443451i.c(new r2(this, jSONObject));
    }
}
