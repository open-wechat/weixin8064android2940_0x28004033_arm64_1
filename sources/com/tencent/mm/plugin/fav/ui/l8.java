package com.tencent.mm.plugin.fav.ui;

import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class l8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p8 f95570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f95571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f95572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f95573g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l8(p8 p8Var, int i16, String str, int i17, Continuation continuation) {
        super(2, continuation);
        this.f95570d = p8Var;
        this.f95571e = i16;
        this.f95572f = str;
        this.f95573g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new l8(this.f95570d, this.f95571e, this.f95572f, this.f95573g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        l8 l8Var = (l8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        l8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        p8 p8Var = this.f95570d;
        List list = p8Var.f95654e;
        int i16 = this.f95571e;
        list.remove(i16);
        String str = "[removeTag] finish tag = " + this.f95572f + ", position = " + this.f95573g + ", index = " + i16 + ", current thread = " + Thread.currentThread().getName();
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopMenu", str, null);
        p8Var.notifyDataSetChanged();
        return oh5.f0.f319900a;
    }
}
