package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.UDRConstants$UDRResourceScene;

/* loaded from: classes8.dex */
public final class k0 implements wv4.h {
    @Override // wv4.h
    public boolean addToPeriod() {
        return true;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_55e88e46";
    }

    @Override // wv4.h
    public void onCallBackCheckSuccess(String projectId, String name, int i16, UDRConstants$UDRResourceScene type) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(type, "type");
        super.onCallBackCheckSuccess(projectId, name, i16, type);
        m2.j("WssUDRConfig", "onCallBackCheckSuccess, projectId: " + projectId + ", name: " + name + ", version: " + i16 + ", type: " + type, null);
    }

    @Override // wv4.h
    public void onCallBackFail(int i16, int i17, String projectId, String str, int i18, UDRConstants$UDRResourceScene type) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(type, "type");
        super.onCallBackFail(i16, i17, projectId, str, i18, type);
        m2.j("WssUDRConfig", "onCallBackFail, errNo: " + i16 + ", errCode: " + i17 + ", projectId: " + projectId + ", name: " + str + ", version: " + i18 + ", type: " + type, null);
    }

    @Override // wv4.h
    public void onCallBackSuccess(String projectId, String name, int i16, UDRConstants$UDRResourceScene type) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(type, "type");
        super.onCallBackSuccess(projectId, name, i16, type);
        m2.j("WssUDRConfig", "onCallBackSuccess, projectId: " + projectId + ", name: " + name + ", version: " + i16 + ", type: " + type, null);
    }
}
