package com.tencent.mm.plugin.lite;

import android.content.Context;
import bd0.p1;
import com.tencent.mm.flutter.ui.FlutterPageStyle;
import java.util.LinkedHashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f135632d;

    /* renamed from: e, reason: collision with root package name */
    public int f135633e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f135634f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f135635g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(String str, Context context, Continuation continuation) {
        super(2, continuation);
        this.f135634f = str;
        this.f135635g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f135634f, this.f135635g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        p1 p1Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f135633e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var2 = new p1(((a10.s0) ((b10.y) bv4.n0.c(b10.y.class))).ma(), "lite_app", ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Sa());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("appId", this.f135634f);
            this.f135632d = p1Var2;
            this.f135633e = 1;
            if (p1Var2.n("/", linkedHashMap, this) == aVar) {
                return aVar;
            }
            p1Var = p1Var2;
        } else {
            if (i16 != 1) {
                if (i16 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return oh5.f0.f319900a;
            }
            p1Var = (p1) this.f135632d;
            ResultKt.throwOnFailure(obj);
        }
        FlutterPageStyle flutterPageStyle = new FlutterPageStyle(0, 0, null, false, false, false, null, 0, false, false, false, null, 4095, null);
        Context context = this.f135635g;
        this.f135632d = null;
        this.f135633e = 2;
        if (p1Var.r(context, flutterPageStyle, (12 & 4) != 0 ? null : null, (12 & 8) != 0 ? null : null, this) == aVar) {
            return aVar;
        }
        return oh5.f0.f319900a;
    }
}
