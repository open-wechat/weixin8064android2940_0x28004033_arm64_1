package com.tencent.mm.plugin.setting.ui.setting;

import kotlin.coroutines.Continuation;

/* loaded from: classes8.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f151946d;

    /* renamed from: e */
    public final /* synthetic */ v f151947e;

    /* renamed from: f */
    public final /* synthetic */ w80.a2 f151948f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar, w80.a2 a2Var, Continuation continuation) {
        super(2, continuation);
        this.f151947e = vVar;
        this.f151948f = a2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f151947e, this.f151948f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:148:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x01ce A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 464
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
