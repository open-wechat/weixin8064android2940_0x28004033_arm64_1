package os4;

import com.tencent.mm.ipcinvoker.e0;
import com.tencent.mm.ipcinvoker.f0;
import com.tencent.mm.ipcinvoker.wx_extension.l0;
import com.tencent.mm.ipcinvoker.wx_extension.m0;
import com.tencent.mm.ipcinvoker.wx_extension.service.Appbrand0IPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.Appbrand1IPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.Appbrand2IPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.Appbrand3IPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.Appbrand4IPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.ExdeviceIPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.MainProcessIPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.PushProcessIPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.SupportProcessIPCService;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.Set;

/* loaded from: classes6.dex */
public class j extends te0.a {
    public j(l lVar) {
    }

    public void a(te0.e eVar) {
        com.tencent.mm.ipcinvoker.extension.d dVar = new com.tencent.mm.ipcinvoker.extension.d();
        f0 f0Var = (f0) eVar;
        f0Var.getClass();
        com.tencent.mm.ipcinvoker.extension.c.a(dVar);
        com.tencent.mm.ipcinvoker.extension.c.a(new com.tencent.mm.ipcinvoker.extension.b());
        com.tencent.mm.ipcinvoker.extension.c.a(new com.tencent.mm.ipcinvoker.extension.n());
        Set set = r4.f182463i;
        l0 l0Var = new l0();
        f0Var.getClass();
        com.tencent.mm.ipcinvoker.extension.c.a(l0Var);
        com.tencent.mm.ipcinvoker.extension.c.a(new com.tencent.mm.ipcinvoker.wx_extension.e());
        com.tencent.mm.ipcinvoker.extension.c.a(new m0());
    }

    public void b(te0.d dVar) {
        e0 e0Var = (e0) dVar;
        e0Var.a(MainProcessIPCService.f64459e, MainProcessIPCService.class);
        e0Var.a(ToolsProcessIPCService.f64462e, ToolsProcessIPCService.class);
        e0Var.a(SupportProcessIPCService.f64461e, SupportProcessIPCService.class);
        e0Var.a(Appbrand0IPCService.f64449e, Appbrand0IPCService.class);
        e0Var.a(Appbrand1IPCService.f64450e, Appbrand1IPCService.class);
        e0Var.a(Appbrand2IPCService.f64451e, Appbrand2IPCService.class);
        e0Var.a(Appbrand3IPCService.f64452e, Appbrand3IPCService.class);
        e0Var.a(Appbrand4IPCService.f64453e, Appbrand4IPCService.class);
        e0Var.a(PushProcessIPCService.f64460e, PushProcessIPCService.class);
        e0Var.a(ExdeviceIPCService.f64454e, ExdeviceIPCService.class);
    }
}
