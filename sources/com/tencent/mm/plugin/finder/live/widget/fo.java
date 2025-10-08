package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class fo extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ so f111822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CaptureDataManager$CaptureVideoNormalModel f111823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f111824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(so soVar, CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel, String str, Continuation continuation) {
        super(2, continuation);
        this.f111822d = soVar;
        this.f111823e = captureDataManager$CaptureVideoNormalModel;
        this.f111824f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fo(this.f111822d, this.f111823e, this.f111824f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fo) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        so soVar = this.f111822d;
        if (com.tencent.mm.vfs.w6.k(soVar.P3())) {
            com.tencent.mm.vfs.w6.h(soVar.P3());
        }
        return new Long(com.tencent.mm.vfs.w6.d(this.f111823e.f146448f, this.f111824f, false));
    }
}
