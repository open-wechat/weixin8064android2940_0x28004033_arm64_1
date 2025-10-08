package com.tencent.mm.plugin.finder.live.widget;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.rv1;

/* loaded from: classes.dex */
public final class fq extends vh5.l implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ int f111826d;

    /* renamed from: e */
    public final /* synthetic */ rv1 f111827e;

    /* renamed from: f */
    public final /* synthetic */ iq f111828f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fq(int i16, rv1 rv1Var, iq iqVar, Continuation continuation) {
        super(2, continuation);
        this.f111826d = i16;
        this.f111827e = rv1Var;
        this.f111828f = iqVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fq(this.f111826d, this.f111827e, this.f111828f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        fq fqVar = (fq) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        fqVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        rv1 rv1Var = this.f111827e;
        if (this.f111826d != rv1Var.getInteger(18)) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", "3");
            jSONObject.put("notice_id", String.valueOf(rv1Var.getString(4)));
            jSONObject.put("notice_send_type", String.valueOf(rv1Var.getInteger(18)));
            pp2.qa.wf(qaVar, 51L, jSONObject.toString(), null, 4, null);
        }
        this.f111828f.Q();
        return oh5.f0.f319900a;
    }
}
