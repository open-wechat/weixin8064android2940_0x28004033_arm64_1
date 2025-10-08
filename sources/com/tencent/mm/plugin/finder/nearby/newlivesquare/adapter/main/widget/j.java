package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.widget;

import bv4.n0;
import di5.p;
import dz0.qa;
import f12.a1;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d */
    public int f115124d;

    /* renamed from: e */
    public final /* synthetic */ String f115125e;

    /* renamed from: f */
    public final /* synthetic */ String f115126f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(String str, String str2, Continuation continuation) {
        super(2, continuation);
        this.f115125e = str;
        this.f115126f = str2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f115125e, this.f115126f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f115124d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            qa qaVar = (qa) n0.c(qa.class);
            this.f115124d = 1;
            obj = ((a1) qaVar).Ba(this.f115125e, this.f115126f, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
