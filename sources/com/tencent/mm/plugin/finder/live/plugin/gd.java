package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class gd extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f106734d;

    /* renamed from: e */
    public long f106735e;

    /* renamed from: f */
    public int f106736f;

    /* renamed from: g */
    public final /* synthetic */ wc f106737g;

    /* renamed from: h */
    public final /* synthetic */ long f106738h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gd(wc wcVar, long j16, Continuation continuation) {
        super(2, continuation);
        this.f106737g = wcVar;
        this.f106738h = j16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new gd(this.f106737g, this.f106738h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((gd) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00d9  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.gd.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
