package c72;

import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import yc2.i4;

/* loaded from: classes13.dex */
public final class f1 {

    /* renamed from: a, reason: collision with root package name */
    public final x f20050a;

    public f1(x controller) {
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f20050a = controller;
    }

    public final void a(int i16, e80.c2 action) throws JSONException {
        kotlin.jvm.internal.o.g(action, "action");
        if (kotlin.jvm.internal.o.b(action, e80.m1.f219685c)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("type", 11);
            jSONObject.put("sub_type", i16);
            String string = jSONObject.toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            b(string);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.j1.f219679c)) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", 12);
            jSONObject2.put("sub_type", i16);
            String string2 = jSONObject2.toString();
            kotlin.jvm.internal.o.f(string2, "toString(...)");
            b(string2);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.p1.f219694c)) {
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("type", 13);
            jSONObject3.put("sub_type", i16);
            String string3 = jSONObject3.toString();
            kotlin.jvm.internal.o.f(string3, "toString(...)");
            b(string3);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.l1.f219684c)) {
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put("type", 14);
            jSONObject4.put("sub_type", i16);
            String string4 = jSONObject4.toString();
            kotlin.jvm.internal.o.f(string4, "toString(...)");
            b(string4);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.q1.f219695c) ? true : kotlin.jvm.internal.o.b(action, e80.n1.f219689c)) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("type", 15);
            jSONObject5.put("sub_type", i16);
            String string5 = jSONObject5.toString();
            kotlin.jvm.internal.o.f(string5, "toString(...)");
            b(string5);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.s1.f219700c)) {
            JSONObject jSONObject6 = new JSONObject();
            jSONObject6.put("type", 16);
            jSONObject6.put("sub_type", i16);
            String string6 = jSONObject6.toString();
            kotlin.jvm.internal.o.f(string6, "toString(...)");
            b(string6);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.o1.f219690c)) {
            JSONObject jSONObject7 = new JSONObject();
            jSONObject7.put("type", 17);
            jSONObject7.put("sub_type", i16);
            String string7 = jSONObject7.toString();
            kotlin.jvm.internal.o.f(string7, "toString(...)");
            b(string7);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.k1.f219680c)) {
            JSONObject jSONObject8 = new JSONObject();
            jSONObject8.put("type", 18);
            jSONObject8.put("sub_type", i16);
            String string8 = jSONObject8.toString();
            kotlin.jvm.internal.o.f(string8, "toString(...)");
            b(string8);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.t1.f219703c)) {
            JSONObject jSONObject9 = new JSONObject();
            jSONObject9.put("type", 19);
            jSONObject9.put("sub_type", i16);
            String string9 = jSONObject9.toString();
            kotlin.jvm.internal.o.f(string9, "toString(...)");
            b(string9);
            return;
        }
        if (kotlin.jvm.internal.o.b(action, e80.u1.f219704c)) {
            JSONObject jSONObject10 = new JSONObject();
            jSONObject10.put("type", 20);
            jSONObject10.put("sub_type", i16);
            String string10 = jSONObject10.toString();
            kotlin.jvm.internal.o.f(string10, "toString(...)");
            b(string10);
        }
    }

    public final void b(String reportStr) {
        kotlin.jvm.internal.o.g(reportStr, "reportStr");
        if (((zd2.v0) this.f20050a.business(zd2.v0.class)).P) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            qa.L6((qa) mVarC, i4.A1, reportStr, null, 4, null);
        } else {
            bv4.m mVarC2 = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            qa qaVar = (qa) mVarC2;
            yc2.a1 a1Var = yc2.a1.f433727e;
            qa.wf(qaVar, 39L, reportStr, null, 4, null);
        }
    }
}
