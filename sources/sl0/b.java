package sl0;

import android.content.Context;
import com.tencent.mm.autogen.mmdata.rpt.CameraReportStruct;
import com.tencent.mm.media.camera.lifecycle.CameraLifecycleProxy;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.i2;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class b extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f357076d;

    /* renamed from: e */
    public final /* synthetic */ am0.h f357077e;

    /* renamed from: f */
    public final /* synthetic */ c f357078f;

    /* renamed from: g */
    public final /* synthetic */ Context f357079g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(am0.h hVar, c cVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f357077e = hVar;
        this.f357078f = cVar;
        this.f357079g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f357077e, this.f357078f, this.f357079g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357076d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        c cVar = this.f357078f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m2.j("MicroMsg.Camera.CameraKit", "setUpCamera", null);
            am0.h hVar = this.f357077e;
            am0.g gVar = hVar.f4309c;
            if (gVar != null) {
                StringBuilder sb6 = new StringBuilder("setScene sessionId:");
                int i17 = cVar.f357096d;
                sb6.append(i17);
                sb6.append(" scene:");
                int i18 = gVar.f4305a;
                sb6.append(i18);
                sb6.append(" subScene:");
                int i19 = gVar.f4306b;
                sb6.append(i19);
                m2.j("MicroMsg.Camera.CameraKit", sb6.toString(), null);
                CameraReportStruct cameraReportStructA = dm0.a.f214982a.a(i17);
                if (cameraReportStructA != null) {
                    cameraReportStructA.f52846l = i18;
                    cameraReportStructA.E = i19;
                }
            }
            if (cVar.f357097e != null) {
                m2.s("MicroMsg.Camera.CameraKit", "cameraInstance already setup,ignore operate", null);
                return f0Var;
            }
            ql0.x xVarK = cVar.k();
            i2 stateFlow = cVar.f357103u;
            xVarK.getClass();
            kotlin.jvm.internal.o.g(stateFlow, "stateFlow");
            xVarK.f337983x = stateFlow;
            am0.c cVar2 = hVar.f4308b;
            am0.b bVar = hVar.f4310d;
            cVar.getClass();
            int iB = tl0.a.f365394a.b();
            int i26 = cVar2 != null ? cVar2.f4294a : -1;
            if (!(1 <= i26 && i26 < 4)) {
                i26 = iB;
            }
            StringBuilder sb7 = new StringBuilder("createCameraInstance biz set:");
            sb7.append(cVar2 != null ? Integer.valueOf(cVar2.f4294a) : null);
            sb7.append(" config:");
            sb7.append(iB);
            m2.j("MicroMsg.Camera.CameraKit", sb7.toString(), null);
            i2 i2Var = cVar.f357103u;
            int i27 = cVar.f357096d;
            vl0.f zVar = i26 != 1 ? i26 != 2 ? i26 != 3 ? new yl0.z(i2Var, i27) : new yl0.z(i2Var, i27) : new xl0.s(i2Var, i27) : new wl0.t(i2Var, i27);
            if (cVar2 != null) {
                if (zVar.f384195i == null) {
                    m2.j("MicroMsg.Camera.BaseCameraInstance", "CameraKitCommonSetting >>  " + Boolean.valueOf(cVar2.f4297d), null);
                    zVar.f384195i = cVar2;
                }
                cVar.k().getClass();
            }
            if (bVar != null && zVar.f384196m == null) {
                m2.j("MicroMsg.Camera.BaseCameraInstance", "setCameraAbilitySetting >> " + Boolean.valueOf(bVar.f4290b) + ", " + Boolean.valueOf(bVar.f4291c) + ", " + Boolean.valueOf(bVar.f4289a), null);
                zVar.f384196m = bVar;
            }
            cVar.f357097e = zVar;
            vl0.i iVar = cVar.f357097e;
            if (iVar != null) {
                Context context = this.f357079g;
                CameraLifecycleProxy cameraLifecycleProxy = cVar.f357171s;
                ql0.x xVarK2 = cVar.k();
                c cVar3 = this.f357078f;
                this.f357076d = 1;
                if (iVar.n(context, cameraLifecycleProxy, xVarK2, cVar3, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        vl0.i iVar2 = cVar.f357097e;
        Integer num = iVar2 != null ? new Integer(iVar2.m()) : null;
        cVar.getClass();
        if (num != null) {
            num.intValue();
            dm0.a aVar2 = dm0.a.f214982a;
            int iIntValue = num.intValue();
            CameraReportStruct cameraReportStructA2 = aVar2.a(cVar.f357096d);
            if (cameraReportStructA2 != null) {
                cameraReportStructA2.f52838d = iIntValue;
            }
        }
        return f0Var;
    }
}
