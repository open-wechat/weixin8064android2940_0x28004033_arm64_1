package com.tencent.mm.plugin.appbrand.widget.recent;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.io.IOException;
import wq4.aj3;

/* loaded from: classes8.dex */
public class q implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AppBrandCommonUsedTaskView f86760a;

    public q(AppBrandCommonUsedTaskView appBrandCommonUsedTaskView) {
        this.f86760a = appBrandCommonUsedTaskView;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        AppBrandCommonUsedTaskView appBrandCommonUsedTaskView;
        com.tencent.mm.protobuf.f fVar;
        m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "fetchCommonUsedDataFromServer errType:%d, errCode:%d, errCode:%s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 0 || i17 != 0 || oVar == null || (fVar = oVar.f66621b.f66604a) == null) {
            synchronized (this.f86760a.f86619t) {
                appBrandCommonUsedTaskView = this.f86760a;
                appBrandCommonUsedTaskView.f86617r = false;
            }
            appBrandCommonUsedTaskView.post(new p(this));
            return;
        }
        if (fVar instanceof aj3) {
            m2.j("MicroMsg.AppBrandTask.AppBrandCommonUsedTaskView", "get common used app request success", null);
            aj3 aj3Var = (aj3) oVar.f66621b.f66604a;
            AppBrandCommonUsedTaskView.b(this.f86760a, aj3Var, true);
            aj3 aj3Var2 = k.f86729a;
            m2.j("MicroMsg.AppBrandCommonUsedCache", "setResponse", null);
            synchronized (k.f86730b) {
                k.f86729a = aj3Var;
            }
            if (aj3Var != null) {
                try {
                    r4.H("appbrand_multi_task_mmkv_name").A("appbrand_multi_task_common_used_resp_key", new String(pn5.a.b(aj3Var.toByteArray(), false)));
                } catch (IOException unused) {
                    m2.j("MicroMsg.AppBrandCommonUsedCache", "setResponse, encode error", null);
                }
            }
            synchronized (this.f86760a.f86619t) {
                this.f86760a.f86617r = false;
            }
        }
    }
}
