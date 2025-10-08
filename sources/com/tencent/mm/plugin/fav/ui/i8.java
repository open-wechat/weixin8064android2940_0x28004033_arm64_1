package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f95516d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f95517e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ a02.a f95518f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i8(ArrayList arrayList, int i16, a02.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f95516d = arrayList;
        this.f95517e = i16;
        this.f95518f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i8(this.f95516d, this.f95517e, this.f95518f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i8 i8Var = (i8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        i8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        int i16 = this.f95517e;
        this.f95516d.add(new Integer(i16));
        String str = "[removeTag] finish tag = " + this.f95518f + ", index = " + i16 + ", current thread = " + Thread.currentThread().getName();
        int i17 = uk.b.f373543a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopMenu", str, null);
        return oh5.f0.f319900a;
    }
}
