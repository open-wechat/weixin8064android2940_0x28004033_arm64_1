package com.tencent.mm.plugin.profile.half_screen;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f144691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f144692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f144693f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(String str, String str2, List list, Continuation continuation) {
        super(2, continuation);
        this.f144691d = str;
        this.f144692e = str2;
        this.f144693f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h0(this.f144691d, this.f144692e, this.f144693f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Throwable {
        h0 h0Var = (h0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        h0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        rf3.h hVarA;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        t70.e eVar = (t70.e) bv4.n0.c(t70.e.class);
        String str = this.f144692e;
        String str2 = this.f144691d;
        String strAa = ((qf3.e) eVar).aa(str2, str);
        if (strAa != null && (hVarA = rf3.h.f344941m.a(str2, strAa)) != null) {
            this.f144693f.add(hVarA);
        }
        return oh5.f0.f319900a;
    }
}
