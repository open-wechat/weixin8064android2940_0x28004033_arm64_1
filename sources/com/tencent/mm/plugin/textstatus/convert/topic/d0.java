package com.tencent.mm.plugin.textstatus.convert.topic;

import android.app.Activity;
import android.content.Context;
import c75.s0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import org.json.JSONException;
import org.json.JSONObject;
import s44.d1;
import s44.k1;

/* loaded from: classes10.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e0 f163365d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s0 f163366e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i64.e f163367f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(e0 e0Var, s0 s0Var, i64.e eVar) {
        super(2);
        this.f163365d = e0Var;
        this.f163366e = s0Var;
        this.f163367f = eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        String str;
        String statusId = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(statusId, "statusId");
        boolean zB = kotlin.jvm.internal.o.b(statusId, "-1");
        f64.o oVar = f64.o.f226133a;
        s0 s0Var = this.f163366e;
        e0 e0Var = this.f163365d;
        if (zB) {
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            e0Var.getClass();
            m2.j("MicroMsg.TextStatus.TopicSelfItemConvert", "goToSetTextStatus", null);
            d1 d1Var = new d1();
            d1Var.f218985i = 17L;
            k1.f351836a.c((Activity) context, d1Var, 1001);
            String str2 = t54.e0.f361624g;
            f64.o.h(oVar, 21L, null, 0, null, null, null, 0, 0L, 0L, null, null, null, null, str2 == null ? "" : str2, 8190, null);
        } else {
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            q2 q2Var = e0Var.f163370f;
            if (q2Var != null) {
                o2.a(q2Var, null, 1, null);
            }
            e0Var.f163370f = kotlinx.coroutines.l.d(e0Var.f163369e, null, null, new c0(context2, statusId, null), 3, null);
            Object obj3 = this.f163367f.f267390d.get(iIntValue);
            kotlin.jvm.internal.o.f(obj3, "get(...)");
            i64.a aVar = (i64.a) obj3;
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("icon_pos", iIntValue - 1);
                jSONObject.put("days_before", aVar.f267377b);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                str = string;
            } catch (JSONException unused) {
                m2.e("MicroMsg.TextStatus.TopicSelfItemConvert", "reportJumpHistoryUI error", null);
                str = "";
            }
            int i16 = aVar.f267380e;
            String str3 = (String) ph5.n0.V(aVar.f267378c);
            String str4 = t54.e0.f361624g;
            f64.o.h(oVar, 22L, str3, 0, null, null, null, 0, 0L, 0L, null, Integer.valueOf(i16), null, str, str4 == null ? "" : str4, 3068, null);
        }
        return oh5.f0.f319900a;
    }
}
