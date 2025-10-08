package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f79422d;

    /* renamed from: e, reason: collision with root package name */
    public Object f79423e;

    /* renamed from: f, reason: collision with root package name */
    public int f79424f;

    /* renamed from: g, reason: collision with root package name */
    public int f79425g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WAMagicBrushFrameLaunchParams f79426h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ e1 f79427i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ m f79428m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams, e1 e1Var, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f79426h = wAMagicBrushFrameLaunchParams;
        this.f79427i = e1Var;
        this.f79428m = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f79426h, this.f79427i, this.f79428m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x013a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 360
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
