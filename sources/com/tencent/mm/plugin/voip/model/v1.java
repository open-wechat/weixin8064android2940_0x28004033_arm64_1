package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class v1 implements wv4.h {

    /* renamed from: d, reason: collision with root package name */
    public static final u1 f166762d = new u1(null);

    /* renamed from: e, reason: collision with root package name */
    public static final String f166763e = (vj0.b.h() + "voip") + "/Models";

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_02a59497";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) {
        kotlin.jvm.internal.o.g(resource, "resource");
        String path = resource.getPath();
        String name = resource.getName();
        u1 u1Var = f166762d;
        u1Var.a();
        String strB = u1Var.b(u1Var.c(name));
        if (strB == null) {
            com.tencent.mm.sdk.platformtools.m2.s("VoipModelUdrMgr", "No model matched for name: ".concat(name), null);
            return;
        }
        String str = f166763e + '/' + strB;
        com.tencent.mm.sdk.platformtools.m2.j("VoipModelUdrMgr", "activePath: " + path + " modelfile: " + str, null);
        long jD = w6.d(path, str, false);
        StringBuilder sb6 = new StringBuilder("results ");
        sb6.append(jD);
        com.tencent.mm.sdk.platformtools.m2.j("VoipModelUdrMgr", sb6.toString(), null);
    }
}
