package com.tencent.mm.plugin.setting.ui.setting;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public /* synthetic */ Object f151794d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f151795e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ v f151796f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(String str, v vVar, Continuation continuation) {
        super(2, continuation);
        this.f151795e = str;
        this.f151796f = vVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        m mVar = new m(this.f151795e, this.f151796f, continuation);
        mVar.f151794d = obj;
        return mVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a3  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 658
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.setting.ui.setting.m.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
