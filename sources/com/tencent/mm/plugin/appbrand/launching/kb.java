package com.tencent.mm.plugin.appbrand.launching;

import java.util.concurrent.TimeUnit;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONObject;
import wq4.cj3;

/* loaded from: classes8.dex */
public final class kb extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f79856d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f79857e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f79858f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ z6 f79859g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb(String str, int i16, z6 z6Var, Continuation continuation) {
        super(2, continuation);
        this.f79857e = str;
        this.f79858f = i16;
        this.f79859g = z6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new kb(this.f79857e, this.f79858f, this.f79859g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((kb) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        JSONObject jSONObject;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f79856d;
        z6 z6Var = this.f79859g;
        String str = this.f79857e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                com.tencent.mm.plugin.appbrand.appcache.x xVar = new com.tencent.mm.plugin.appbrand.appcache.x(str, this.f79858f);
                this.f79856d = 1;
                obj = xVar.d(this);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            cj3 cj3Var = (cj3) obj;
            String str2 = cj3Var.f396456d;
            if (str2 == null || str2.length() == 0) {
                eb.b("CgiGetWxaDebugInfo-ext_json_empty", z6Var);
                return Boolean.FALSE;
            }
            try {
                jSONObject = new JSONObject(cj3Var.f396456d);
            } catch (Exception unused) {
                jSONObject = null;
            }
            if (jSONObject != null) {
                String str3 = this.f79857e;
                String strOptString = jSONObject.optString("checkSumMd5");
                String strOptString2 = jSONObject.optString("downloadURL");
                if (!(strOptString == null || strOptString.length() == 0)) {
                    if (!(strOptString2 == null || strOptString2.length() == 0)) {
                        com.tencent.mm.plugin.appbrand.app.h9.ga().k(str3, 1, strOptString2, strOptString, 0L, TimeUnit.HOURS.toSeconds(2L) + com.tencent.mm.sdk.platformtools.x8.i1());
                    }
                }
            }
            if (((a5) com.tencent.mm.plugin.appbrand.app.h9.Ma(a5.class)).O0(str, 1, cj3Var.f396456d, true)) {
                com.tencent.luggage.sdk.processes.r.u(com.tencent.mm.plugin.appbrand.task.s0.f83978h.a(), this.f79857e, 1, false, 4, null);
            }
            return Boolean.TRUE;
        } catch (com.tencent.mm.ipcinvoker.wx_extension.d e16) {
            eb.b("CgiGetWxaDebugInfo-ERROR-" + e16, z6Var);
            return Boolean.FALSE;
        }
    }
}
