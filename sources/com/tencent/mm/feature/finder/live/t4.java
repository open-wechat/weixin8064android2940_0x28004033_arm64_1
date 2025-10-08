package com.tencent.mm.feature.finder.live;

import androidx.appcompat.app.AppCompatActivity;
import kotlin.coroutines.Continuation;
import wq4.d24;

/* loaded from: classes.dex */
public final class t4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f63049d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d24 f63050e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AppCompatActivity f63051f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v4 f63052g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.l f63053h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(d24 d24Var, AppCompatActivity appCompatActivity, v4 v4Var, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f63050e = d24Var;
        this.f63051f = appCompatActivity;
        this.f63052g = v4Var;
        this.f63053h = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t4(this.f63050e, this.f63051f, this.f63052g, this.f63053h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 281
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.feature.finder.live.t4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
