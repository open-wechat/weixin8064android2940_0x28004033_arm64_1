package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import java.util.HashMap;
import kotlin.coroutines.Continuation;
import wq4.oz2;
import wq4.qz2;

/* loaded from: classes6.dex */
public final class m2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f89003d;

    /* renamed from: e, reason: collision with root package name */
    public Object f89004e;

    /* renamed from: f, reason: collision with root package name */
    public Object f89005f;

    /* renamed from: g, reason: collision with root package name */
    public long f89006g;

    /* renamed from: h, reason: collision with root package name */
    public int f89007h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ qz2 f89008i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ long f89009m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ oz2 f89010n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ HashMap f89011o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m2(qz2 qz2Var, long j16, oz2 oz2Var, HashMap map, Continuation continuation) {
        super(2, continuation);
        this.f89008i = qz2Var;
        this.f89009m = j16;
        this.f89010n = oz2Var;
        this.f89011o = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m2(this.f89008i, this.f89009m, this.f89010n, this.f89011o, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0120  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r36) {
        /*
            Method dump skipped, instructions count: 1019
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.m2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
