package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f111386d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f111387e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, String str, Continuation continuation) {
        super(2, continuation);
        this.f111386d = captureDataManager$CaptureVideoNormalModel;
        this.f111387e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f111386d, this.f111387e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return new Long(com.tencent.mm.vfs.w6.d(this.f111386d.f146448f, this.f111387e, false));
    }
}
