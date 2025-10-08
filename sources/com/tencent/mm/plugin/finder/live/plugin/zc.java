package com.tencent.mm.plugin.finder.live.plugin;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class zc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f109260d;

    /* renamed from: e, reason: collision with root package name */
    public long f109261e;

    /* renamed from: f, reason: collision with root package name */
    public int f109262f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wc f109263g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f109264h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zc(wc wcVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f109263g = wcVar;
        this.f109264h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new zc(this.f109263g, this.f109264h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((zc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ec  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 301
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.zc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
