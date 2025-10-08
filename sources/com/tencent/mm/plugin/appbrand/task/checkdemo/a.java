package com.tencent.mm.plugin.appbrand.task.checkdemo;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.px;
import wq4.xz6;

/* loaded from: classes8.dex */
public class a implements h3 {

    /* renamed from: d */
    public final /* synthetic */ r f83802d;

    /* renamed from: e */
    public final /* synthetic */ IPCString f83803e;

    public a(b bVar, r rVar, IPCString iPCString) {
        this.f83802d = rVar;
        this.f83803e = iPCString;
    }

    @Override // com.tencent.mm.modelbase.h3
    public int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        xz6 xz6Var;
        if (n1Var.getType() != 1124) {
            m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask callback error mismatch ", null);
            return 0;
        }
        r rVar = this.f83802d;
        if (i16 == 0 && i17 == 0) {
            px pxVar = (px) oVar.f66621b.f66604a;
            IPCString iPCString = this.f83803e;
            if (pxVar == null || (xz6Var = pxVar.f407727d) == null) {
                m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask callback error nil resp", null);
                h9.da().G0(iPCString.f64406d, false);
                rVar.a(new IPCBoolean(false));
            } else {
                int i18 = xz6Var.f414777d;
                if (i18 != 0) {
                    m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask callback error,ErrCode %d", Integer.valueOf(i18));
                    h9.da().G0(iPCString.f64406d, false);
                    rVar.a(new IPCBoolean(false));
                } else {
                    m2.j("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask callback success", null);
                    h9.da().G0(iPCString.f64406d, true);
                    rVar.a(new IPCBoolean(true));
                }
            }
        } else {
            m2.e("MicroMsg.AppBrand.AppBrandCheckDemoIPCTask", "CheckDemoTask callback error, errType %d, errCode %d, errMsg %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            rVar.a(new IPCBoolean(false));
        }
        return 0;
    }
}
