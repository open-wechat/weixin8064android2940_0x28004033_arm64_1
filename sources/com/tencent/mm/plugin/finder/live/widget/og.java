package com.tencent.mm.plugin.finder.live.widget;

import kotlin.coroutines.Continuation;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class og extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f112709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ jo1 f112710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ah f112711f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public og(jo1 jo1Var, ah ahVar, Continuation continuation) {
        super(2, continuation);
        this.f112710e = jo1Var;
        this.f112711f = ahVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new og(this.f112710e, this.f112711f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((og) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ce A[PHI: r0
  0x00ce: PHI (r0v10 java.lang.String) = (r0v6 java.lang.String), (r0v8 java.lang.String), (r0v19 java.lang.String), (r0v20 java.lang.String) binds: [B:63:0x00ca, B:61:0x00c4, B:47:0x00a6, B:49:0x00ac] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01a0  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            Method dump skipped, instructions count: 518
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.widget.og.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
