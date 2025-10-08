package com.tencent.mm.wexnet;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class u implements wv4.i {
    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        m2.j("MicroMsg.UDRXNetNPULibsHelper", " [CheckResourceTask]: fail projectId=" + projectId + " name=" + str + " errNo=" + i16 + " errCode=" + i17, null);
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        m2.j("MicroMsg.UDRXNetNPULibsHelper", " [CheckResourceTask]: success projectId=" + projectId + " name=" + name + " version=" + i16, null);
    }
}
