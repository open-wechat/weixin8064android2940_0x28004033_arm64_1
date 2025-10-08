package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;
import wq4.o02;

/* loaded from: classes3.dex */
public final class zk0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f109308d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f109309e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ cl0 f109310f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o02 f109311g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f109312h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f109313i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ vk0 f109314m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ String f109315n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ pn f109316o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zk0(m82.h hVar, Continuation continuation, kotlinx.coroutines.x0 x0Var, cl0 cl0Var, o02 o02Var, String str, int i16, vk0 vk0Var, String str2, pn pnVar) {
        super(2, continuation);
        this.f109308d = hVar;
        this.f109309e = x0Var;
        this.f109310f = cl0Var;
        this.f109311g = o02Var;
        this.f109312h = str;
        this.f109313i = i16;
        this.f109314m = vk0Var;
        this.f109315n = str2;
        this.f109316o = pnVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zk0(this.f109308d, continuation, this.f109309e, this.f109310f, this.f109311g, this.f109312h, this.f109313i, this.f109314m, this.f109315n, this.f109316o);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        zk0 zk0Var = (zk0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        zk0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00be  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r15) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.zk0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
