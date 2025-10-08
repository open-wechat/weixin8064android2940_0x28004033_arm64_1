package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderContact;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.th1;

/* loaded from: classes.dex */
public final class j7 extends s65.n0 {

    /* renamed from: a */
    public final /* synthetic */ int f110049a;

    /* renamed from: b */
    public final /* synthetic */ th1 f110050b;

    public j7(int i16, th1 th1Var) {
        this.f110049a = i16;
        this.f110050b = th1Var;
    }

    @Override // s65.n0
    public void onViewExposed(View view, long j16, long j17, boolean z16) throws JSONException {
        kotlin.jvm.internal.o.g(view, "view");
        if (z16) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 1);
            jSONObject.put("list_order", this.f110049a);
            th1 th1Var = this.f110050b;
            FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
            jSONObject.put("user_useranme", finderContact != null ? finderContact.getUsername() : null);
            jSONObject.put("user_identity", th1Var.getInteger(7));
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0.Ma((yc2.p0) mVarC, yc2.q3.M1, jSONObject.toString(), 0L, null, null, null, null, null, 252, null);
        }
    }
}
