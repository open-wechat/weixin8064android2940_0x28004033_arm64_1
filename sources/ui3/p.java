package ui3;

import android.os.Bundle;
import android.util.Range;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ oh5.l f373169d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CameraKitRecordViewLayout f373170e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(oh5.l lVar, CameraKitRecordViewLayout cameraKitRecordViewLayout, Continuation continuation) {
        super(2, continuation);
        this.f373169d = lVar;
        this.f373170e = cameraKitRecordViewLayout;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f373169d, this.f373170e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Bundle bundle = (Bundle) this.f373169d.f319908e;
        if (bundle == null) {
            return null;
        }
        int i16 = bundle.getInt("camera_int_3", -1);
        float f16 = bundle.getFloat("camera_float_1", 0.0f);
        float f17 = bundle.getFloat("camera_float_2", 0.0f);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitRecordViewLayout", "CAMERA_OPEN >>  " + i16 + " minZoom: " + f16 + ". maxZoom: " + f17, null);
        t tVar = this.f373170e.f146591i;
        if (tVar == null) {
            return null;
        }
        tVar.a(i16, new Range(new Float(f16), new Float(f17)));
        return oh5.f0.f319900a;
    }
}
