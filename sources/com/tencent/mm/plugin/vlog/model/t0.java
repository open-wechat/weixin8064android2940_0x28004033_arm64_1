package com.tencent.mm.plugin.vlog.model;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f165650d;

    /* renamed from: e, reason: collision with root package name */
    public int f165651e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f165652f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f165653g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f165654h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f165655i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(u0 u0Var, List list, List list2, List list3, Continuation continuation) {
        super(2, continuation);
        this.f165652f = u0Var;
        this.f165653g = list;
        this.f165654h = list2;
        this.f165655i = list3;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t0(this.f165652f, this.f165653g, this.f165654h, this.f165655i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e1 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e2  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 280
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.vlog.model.t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
