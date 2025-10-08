package uk2;

import android.os.Bundle;
import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f373623d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h1 f373624e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f373625f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Bundle f373626g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f373627h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(m82.h hVar, Continuation continuation, h1 h1Var, boolean z16, Bundle bundle, boolean z17) {
        super(2, continuation);
        this.f373623d = hVar;
        this.f373624e = h1Var;
        this.f373625f = z16;
        this.f373626g = bundle;
        this.f373627h = z17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f373623d, continuation, this.f373624e, this.f373625f, this.f373626g, this.f373627h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        c1 c1Var = (c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        c1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x056c  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r69) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 2437
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uk2.c1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
