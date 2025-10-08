package com.tencent.mm.plugin.mmsight.segment;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class b1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f140184d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f140185e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140186f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(String str, kotlin.jvm.internal.h0 h0Var, SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView, Continuation continuation) {
        super(2, continuation);
        this.f140184d = str;
        this.f140185e = h0Var;
        this.f140186f = segmentClipRecyclerThumbBarView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b1(this.f140184d, this.f140185e, this.f140186f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b1 b1Var = (b1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b1Var.invokeSuspend(f0Var);
        return f0Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:51:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0110  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r20) {
        /*
            Method dump skipped, instructions count: 305
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.segment.b1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
