package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class du extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f111625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f111626e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public du(CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, String str, Continuation continuation) {
        super(2, continuation);
        this.f111625d = captureDataManager$CaptureVideoNormalModel;
        this.f111626e = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new du(this.f111625d, this.f111626e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((du) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        return new Long(com.tencent.mm.vfs.w6.d(this.f111625d.f146448f, this.f111626e, false));
    }
}
