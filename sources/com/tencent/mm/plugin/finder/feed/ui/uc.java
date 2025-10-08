package com.tencent.mm.plugin.finder.feed.ui;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class uc extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public boolean f104784d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f104785e;

    /* renamed from: f, reason: collision with root package name */
    public int f104786f;

    /* renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f104787g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderLiveVisitorRoleUI f104788h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uc(FinderLiveVisitorRoleUI finderLiveVisitorRoleUI, Continuation continuation) {
        super(2, continuation);
        this.f104788h = finderLiveVisitorRoleUI;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        uc ucVar = new uc(this.f104788h, continuation);
        ucVar.f104787g = obj;
        return ucVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((uc) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x009a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0108  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 299
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.uc.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
