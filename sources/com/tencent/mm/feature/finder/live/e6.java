package com.tencent.mm.feature.finder.live;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.i01;
import wq4.s52;

/* loaded from: classes.dex */
public final class e6 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f62831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f62832e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j6 f62833f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e6(m82.h hVar, Continuation continuation, kotlin.jvm.internal.h0 h0Var, j6 j6Var) {
        super(2, continuation);
        this.f62831d = hVar;
        this.f62832e = h0Var;
        this.f62833f = j6Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e6(this.f62831d, continuation, this.f62832e, this.f62833f);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        e6 e6Var = (e6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        e6Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        s52 s52Var = (s52) ((m82.i) this.f62831d).f303345b;
        i01 i01Var = new i01();
        com.tencent.mm.protobuf.g byteString = s52Var.getByteString(1);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            i01Var = null;
        } else {
            try {
                i01Var.parseFrom(bArrG);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        String string = i01Var != null ? i01Var.getString(0) : null;
        String str = string != null ? string : "";
        kotlin.jvm.internal.h0 h0Var = this.f62832e;
        h0Var.f292782d = str;
        com.tencent.mm.sdk.platformtools.m2.j(this.f62833f.f62933d, "getEcSource result:" + ((String) h0Var.f292782d), null);
        return oh5.f0.f319900a;
    }
}
