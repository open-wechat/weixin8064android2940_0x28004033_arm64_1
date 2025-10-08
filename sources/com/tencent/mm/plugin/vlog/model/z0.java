package com.tencent.mm.plugin.vlog.model;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f165728d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f165729e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f165730f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(List list, Continuation continuation) {
        super(2, continuation);
        this.f165730f = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z0 z0Var = new z0(this.f165730f, continuation);
        z0Var.f165729e = obj;
        return z0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.model.z0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
