package nj4;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.wx_extension.j0;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import com.tencent.mm.plugin.webview.luggage.y2;
import zb0.c1;

/* loaded from: classes6.dex */
public final class v implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f311912a;

    public v(MultiTaskInfo multiTaskInfo) {
        this.f311912a = multiTaskInfo;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((c1) ((w) nVar)).getClass();
        j0 j0Var = (j0) n0.c(j0.class);
        IPCString iPCString = new IPCString(this.f311912a.field_id);
        ((z30.k) j0Var).getClass();
        ToolsProcessIPCService.a(iPCString, y2.class, null);
        return false;
    }
}
