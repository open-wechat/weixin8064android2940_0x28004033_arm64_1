package com.tencent.mm.plugin.account.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f69398d;

    /* renamed from: e */
    public Object f69399e;

    /* renamed from: f */
    public Object f69400f;

    /* renamed from: g */
    public int f69401g;

    /* renamed from: h */
    public final /* synthetic */ GateWayMobileUI f69402h;

    /* renamed from: i */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f69403i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(GateWayMobileUI gateWayMobileUI, com.tencent.mm.ui.widget.dialog.r3 r3Var, Continuation continuation) {
        super(2, continuation);
        this.f69402h = gateWayMobileUI;
        this.f69403i = r3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a2(this.f69402h, this.f69403i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b8 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 213
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.account.ui.a2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
