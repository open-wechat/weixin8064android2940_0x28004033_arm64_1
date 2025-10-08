package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.content.Context;
import java.util.Map;
import java.util.Objects;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class oc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f176297d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f176298e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f176299f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f176300g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f176301h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oc(gj4.j jVar, kotlin.jvm.internal.h0 h0Var, String str, gj4.y2 y2Var, Continuation continuation) {
        super(2, continuation);
        this.f176298e = jVar;
        this.f176299f = h0Var;
        this.f176300g = str;
        this.f176301h = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new oc(this.f176298e, this.f176299f, this.f176300g, this.f176301h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((oc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f176297d;
        gj4.j jVar = this.f176298e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            dr.m0 m0Var = (dr.m0) bv4.n0.c(dr.m0.class);
            Context context = jVar.f247396a;
            dr.l0 l0Var = (dr.l0) this.f176299f.f292782d;
            this.f176297d = 1;
            uz0.t tVar = (uz0.t) m0Var;
            tVar.getClass();
            int iOrdinal = l0Var.ordinal();
            String str = this.f176300g;
            if (iOrdinal == 0) {
                obj = tVar.aa(context, str, this);
            } else {
                if (iOrdinal != 1) {
                    throw new oh5.j();
                }
                obj = tVar.da(context, str, this);
            }
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Map map = (Map) obj;
        Objects.toString(map);
        Object obj2 = map.get("mobile");
        String str2 = obj2 instanceof String ? (String) obj2 : null;
        Object obj3 = map.get("msgId");
        String str3 = obj3 instanceof String ? (String) obj3 : null;
        Object obj4 = map.get("carrierType");
        Integer num = obj4 instanceof Integer ? (Integer) obj4 : null;
        boolean z16 = str2 == null || str2.length() == 0;
        oh5.f0 f0Var = oh5.f0.f319900a;
        gj4.y2 y2Var = this.f176301h;
        if (!z16) {
            if (!(str3 == null || str3.length() == 0)) {
                if (!(map.get("tokens") == null) && num != null && num.intValue() != 0) {
                    jVar.f247399d.c(y2Var.f247558c, "SimAuth:ok", map);
                    return f0Var;
                }
            }
        }
        jVar.f247399d.c(y2Var.f247558c, "SimAuth:fail get number fail " + map.get("sim_auth_err"), null);
        return f0Var;
    }
}
