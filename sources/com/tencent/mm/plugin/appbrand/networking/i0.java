package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class i0 implements wv4.i {
    @Override // wv4.i
    public void a(int i16, int i17, String projectId, String str, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        String str2 = "udr resource download fail, errNo: " + i16 + ", errCode: " + i17 + ", projectId: " + projectId + ", name: " + str + ", version: " + i18;
        int i19 = uk.b.f373543a;
        m2.j("WsSwitcherLogic", str2, null);
    }

    @Override // wv4.i
    public void c(String projectId, String name, int i16) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        String str = "udr resource download success, projectId: " + projectId + ", name: " + name + ", version: " + i16;
        int i17 = uk.b.f373543a;
        m2.j("WsSwitcherLogic", str, null);
    }
}
