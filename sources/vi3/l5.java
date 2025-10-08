package vi3;

import com.tencent.mm.autogen.mmdata.rpt.CameraActionsLogStruct;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import kotlin.coroutines.Continuation;

/* loaded from: classes13.dex */
public final class l5 implements ki3.r2, androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final li3.a f382615d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f382616e;

    /* renamed from: f, reason: collision with root package name */
    public int f382617f;

    public l5(li3.a kitContext, ui3.z status) {
        kotlin.jvm.internal.o.g(kitContext, "kitContext");
        kotlin.jvm.internal.o.g(status, "status");
        this.f382615d = kitContext;
        this.f382617f = 2;
    }

    public final Object a(boolean z16, boolean z17, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new j5(z16, this, z17, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        li3.c cVar = (li3.c) obj;
        StringBuilder sb6 = new StringBuilder("onChanged >> ");
        sb6.append(cVar);
        sb6.append(", ");
        sb6.append(cVar != null ? Boolean.valueOf(cVar.f298294b) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuSwitchFlashPlugin", sb6.toString(), null);
        if (cVar == null) {
            return;
        }
        boolean z16 = this.f382616e;
        boolean z17 = cVar.f298294b;
        if (z16 != z17) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordMenuSwitchFlashPlugin", "switchFlash >> " + z17 + ' ' + this.f382617f, null);
            int i16 = this.f382617f;
            li3.a aVar = this.f382615d;
            if (i16 == 2) {
                aVar.f298283e.e(z17);
            } else {
                aVar.f298283e.setLightTorch(z17);
            }
            StringBuilder sb7 = new StringBuilder("setClickFlashLightCount >> ");
            CameraActionsLogStruct cameraActionsLogStruct = yi3.e.f437069b;
            sb7.append(cameraActionsLogStruct != null ? cameraActionsLogStruct.f52802o : null);
            sb7.append(", ");
            CameraActionsLogStruct cameraActionsLogStruct2 = yi3.e.f437069b;
            sb7.append(cameraActionsLogStruct2 != null ? Long.valueOf(cameraActionsLogStruct2.f52800m) : null);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveRecordReporter", sb7.toString(), null);
            CameraActionsLogStruct cameraActionsLogStruct3 = yi3.e.f437069b;
            if (cameraActionsLogStruct3 != null) {
                cameraActionsLogStruct3.f52800m++;
            }
            this.f382616e = z17;
        }
    }

    @Override // ki3.r2
    public void onDetach() {
        if (this.f382616e && this.f382617f == 1) {
            this.f382615d.f298283e.setLightTorch(false);
        }
    }

    @Override // ki3.r2
    public void s(RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f382617f = configProvider.M.getInt("key_camera_light_type", 2);
        this.f382615d.E3(new k5(this));
    }
}
