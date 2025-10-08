package be3;

import com.tencent.mm.plugin.appbrand.jsapi.audio.b3;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f14772d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f14773e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(y yVar, Continuation continuation) {
        super(2, continuation);
        this.f14773e = yVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f14773e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f14772d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        y yVar = this.f14773e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            CameraKitRecordViewLayout cameraKitRecordViewLayout = yVar.f14807g;
            if (cameraKitRecordViewLayout != null) {
                this.f14772d = 1;
                m2.j("MicroMsg.CameraKitRecordViewLayout", b3.NAME, null);
                Object objJ = cameraKitRecordViewLayout.f146587e.j(0, false, this);
                if (objJ != aVar) {
                    objJ = f0Var;
                }
                if (objJ == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        yVar.C3(3);
        return f0Var;
    }
}
