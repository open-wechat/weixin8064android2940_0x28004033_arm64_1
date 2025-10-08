package com.tencent.mm.plugin.mmsight.segment;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f140293d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SegmentClipRecyclerThumbBarView f140294e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f140295f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(SegmentClipRecyclerThumbBarView segmentClipRecyclerThumbBarView, String str, Continuation continuation) {
        super(2, continuation);
        this.f140294e = segmentClipRecyclerThumbBarView;
        this.f140295f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w0(this.f140294e, this.f140295f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f140293d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f140293d = 1;
            if (this.f140294e.c(this.f140295f, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
