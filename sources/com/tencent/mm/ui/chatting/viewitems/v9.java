package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ln2;

/* loaded from: classes3.dex */
public final class v9 extends s65.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ln2 f192856a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192857b;

    public v9(ln2 ln2Var, com.tencent.mm.storage.i8 i8Var) {
        this.f192856a = ln2Var;
        this.f192857b = i8Var;
    }

    @Override // s65.n0
    public long getExposedId(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return this.f192857b.getMsgId() + view.hashCode();
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            v52.z2 z2Var = v52.z2.f378770a;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("finderusername", this.f192856a.getString(0));
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            z2Var.a("expose_shopwindow_shard_card", string);
        }
    }
}
