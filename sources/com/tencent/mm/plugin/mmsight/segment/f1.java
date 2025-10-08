package com.tencent.mm.plugin.mmsight.segment;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class f1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f140216d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ SegmentClipTimeCursorView f140217e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f1(SegmentClipTimeCursorView segmentClipTimeCursorView, Continuation continuation) {
        super(2, continuation);
        this.f140217e = segmentClipTimeCursorView;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f1(this.f140217e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f140216d;
        SegmentClipTimeCursorView segmentClipTimeCursorView = this.f140217e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = segmentClipTimeCursorView.f140126e;
            this.f140216d = 1;
            if (kotlinx.coroutines.j1.b(j16, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        segmentClipTimeCursorView.setVisibility(4);
        return oh5.f0.f319900a;
    }
}
