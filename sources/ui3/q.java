package ui3;

import android.os.Bundle;
import android.util.Size;
import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;
import kotlin.coroutines.Continuation;

/* loaded from: classes10.dex */
public final class q implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CameraKitRecordViewLayout f373174d;

    public q(CameraKitRecordViewLayout cameraKitRecordViewLayout) {
        this.f373174d = cameraKitRecordViewLayout;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        Bundle bundle;
        oh5.l lVar = (oh5.l) obj;
        int iOrdinal = ((em0.g) lVar.f319907d).ordinal();
        CameraKitRecordViewLayout cameraKitRecordViewLayout = this.f373174d;
        if (iOrdinal == 4) {
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            return kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new p(lVar, cameraKitRecordViewLayout, null), continuation);
        }
        if (iOrdinal == 6 && (bundle = (Bundle) lVar.f319908e) != null) {
            int i16 = bundle.getInt("camera_int_1", 0);
            int i17 = bundle.getInt("camera_int_2", 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CameraKitRecordViewLayout", "First_FRAME >> previewWidth: " + i16 + ", previewHeight: " + i17, null);
            cameraKitRecordViewLayout.f146595p = true;
            u uVar = cameraKitRecordViewLayout.f146590h;
            if (uVar != null) {
                uVar.b(new Size(i16, i17));
            }
        }
        return oh5.f0.f319900a;
    }
}
