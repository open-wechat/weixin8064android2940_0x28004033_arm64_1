package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class tc0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f108405d;

    /* renamed from: e */
    public Object f108406e;

    /* renamed from: f */
    public int f108407f;

    /* renamed from: g */
    public /* synthetic */ Object f108408g;

    /* renamed from: h */
    public final /* synthetic */ kotlinx.coroutines.e1 f108409h;

    /* renamed from: i */
    public final /* synthetic */ uc0 f108410i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tc0(kotlinx.coroutines.e1 e1Var, uc0 uc0Var, Continuation continuation) {
        super(2, continuation);
        this.f108409h = e1Var;
        this.f108410i = uc0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        tc0 tc0Var = new tc0(this.f108409h, this.f108410i, continuation);
        tc0Var.f108408g = obj;
        return tc0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((tc0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0090 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x018d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r27) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 507
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.tc0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
