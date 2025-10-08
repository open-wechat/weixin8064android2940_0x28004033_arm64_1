package com.tencent.mm.plugin.appbrand.launch.magicbrush_frame;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes8.dex */
public final class l extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f79431d;

    /* renamed from: e */
    public Object f79432e;

    /* renamed from: f */
    public Object f79433f;

    /* renamed from: g */
    public int f79434g;

    /* renamed from: h */
    public /* synthetic */ Object f79435h;

    /* renamed from: i */
    public final /* synthetic */ WAMagicBrushFrameLaunchParams f79436i;

    /* renamed from: m */
    public final /* synthetic */ m f79437m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(WAMagicBrushFrameLaunchParams wAMagicBrushFrameLaunchParams, m mVar, Continuation continuation) {
        super(2, continuation);
        this.f79436i = wAMagicBrushFrameLaunchParams;
        this.f79437m = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        l lVar = new l(this.f79436i, this.f79437m, continuation);
        lVar.f79435h = obj;
        return lVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((l) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e3 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0197  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r30) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launch.magicbrush_frame.l.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
