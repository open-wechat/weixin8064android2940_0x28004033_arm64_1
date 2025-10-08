package com.tencent.mm.plugin.finder.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class j8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f121716d;

    /* renamed from: e, reason: collision with root package name */
    public Object f121717e;

    /* renamed from: f, reason: collision with root package name */
    public int f121718f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ FinderLivePostHelperUI f121719g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j8(FinderLivePostHelperUI finderLivePostHelperUI, Continuation continuation) {
        super(2, continuation);
        this.f121719g = finderLivePostHelperUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j8(this.f121719g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007b  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 217
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.j8.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
