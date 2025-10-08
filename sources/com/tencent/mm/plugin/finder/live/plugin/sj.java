package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;
import wq4.e14;

/* loaded from: classes3.dex */
public final class sj extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f108287d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f108288e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e14 f108289f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ rk f108290g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj(e14 e14Var, rk rkVar, Continuation continuation) {
        super(2, continuation);
        this.f108289f = e14Var;
        this.f108290g = rkVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        sj sjVar = new sj(this.f108289f, this.f108290g, continuation);
        sjVar.f108288e = obj;
        return sjVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((sj) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.sj.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
