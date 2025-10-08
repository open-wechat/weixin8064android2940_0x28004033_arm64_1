package com.tencent.mm.plugin.fav.ui;

import java.util.ArrayList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class m8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f95598d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f95599e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p8 f95600f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f95601g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f95602h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m8(String str, p8 p8Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f95599e = str;
        this.f95600f = p8Var;
        this.f95601g = i16;
        this.f95602h = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m8(this.f95599e, this.f95600f, this.f95601g, this.f95602h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f95598d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = "[removeTag] start, current thread = " + Thread.currentThread().getName();
            int i17 = uk.b.f373543a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavTopMenu", str, null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.f95599e);
            vz1.a4 a4VarVb = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).vb();
            this.f95598d = 1;
            obj = ((a02.l) a4VarVb).L3(arrayList, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                if (i16 == 2) {
                    ResultKt.throwOnFailure(obj);
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (!((Boolean) obj).booleanValue()) {
            return f0Var;
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
        l8 l8Var = new l8(this.f95600f, this.f95601g, this.f95599e, this.f95602h, null);
        this.f95598d = 2;
        return kotlinx.coroutines.l.g(f3Var, l8Var, this) == aVar ? aVar : f0Var;
    }
}
