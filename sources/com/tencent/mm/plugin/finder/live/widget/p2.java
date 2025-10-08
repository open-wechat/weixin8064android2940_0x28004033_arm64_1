package com.tencent.mm.plugin.finder.live.widget;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class p2 extends c75.v {

    /* renamed from: a */
    public final /* synthetic */ z2 f112776a;

    /* renamed from: b */
    public final /* synthetic */ FinderObject f112777b;

    public p2(z2 z2Var, FinderObject finderObject) {
        this.f112776a = z2Var;
        this.f112777b = finderObject;
    }

    @Override // c75.v
    public void d(View view, long j16, long j17, boolean z16, long j18) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        FinderObject finderObject = this.f112777b;
        z2 z2Var = this.f112776a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAfterNextLiveInfoWidget", "on report new live valid expose", null);
            z2Var.b(finderObject, yc2.u1.f434601x, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAfterNextLiveInfoWidget", "on report new live expose time =" + j18, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("exp_time", j18);
        z2Var.b(finderObject, yc2.u1.f434602y, jSONObject);
    }
}
