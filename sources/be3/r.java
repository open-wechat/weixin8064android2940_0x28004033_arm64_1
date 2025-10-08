package be3;

import com.tencent.mm.plugin.recordvideo.plugin.parent.CameraKitRecordViewLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f14791d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f14792e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f14793f;

    public r(y yVar, kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.f0 f0Var2) {
        this.f14791d = yVar;
        this.f14792e = f0Var;
        this.f14793f = f0Var2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = this.f14792e.f292775d;
        int i17 = this.f14793f.f292775d;
        y yVar = this.f14791d;
        if (yVar.f14816s <= 0.0f || yVar.f14817t <= 0.0f) {
            yVar.f14816s = i16 * 0.5f;
            yVar.f14817t = i17 * 0.54f;
        }
        m2.j("MicroMsg.PalmPrintCameraSettingUIC", "[setFocusOn] run\uff1a " + yVar.f14816s + ", " + yVar.f14817t + " , screen\uff1a " + i16 + ", " + i17, null);
        CameraKitRecordViewLayout cameraKitRecordViewLayout = yVar.f14807g;
        if (cameraKitRecordViewLayout != null) {
            float f16 = yVar.f14816s;
            float f17 = yVar.f14817t;
            m2.j("MicroMsg.CameraKitRecordViewLayout", "focusOn >> " + f16 + "  " + f17, null);
            cameraKitRecordViewLayout.f146588f.h(f16, f17);
        }
    }
}
