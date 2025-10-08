package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class mv extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f112536d;

    /* renamed from: e, reason: collision with root package name */
    public Object f112537e;

    /* renamed from: f, reason: collision with root package name */
    public Object f112538f;

    /* renamed from: g, reason: collision with root package name */
    public Object f112539g;

    /* renamed from: h, reason: collision with root package name */
    public int f112540h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ux3 f112541i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ qv f112542m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ nv f112543n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mv(ux3 ux3Var, qv qvVar, nv nvVar, Continuation continuation) {
        super(2, continuation);
        this.f112541i = ux3Var;
        this.f112542m = qvVar;
        this.f112543n = nvVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new mv(this.f112541i, this.f112542m, this.f112543n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((mv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0129  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.mv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
