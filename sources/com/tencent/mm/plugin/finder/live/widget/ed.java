package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.ux3;

/* loaded from: classes9.dex */
public final class ed extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f111672d;

    /* renamed from: e, reason: collision with root package name */
    public Object f111673e;

    /* renamed from: f, reason: collision with root package name */
    public Object f111674f;

    /* renamed from: g, reason: collision with root package name */
    public Object f111675g;

    /* renamed from: h, reason: collision with root package name */
    public int f111676h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ ux3 f111677i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ id f111678m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ fd f111679n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed(ux3 ux3Var, id idVar, fd fdVar, Continuation continuation) {
        super(2, continuation);
        this.f111677i = ux3Var;
        this.f111678m = idVar;
        this.f111679n = fdVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new ed(this.f111677i, this.f111678m, this.f111679n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((ed) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0116  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r22) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.ed.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
