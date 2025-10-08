package com.tencent.luggage.sdk.jsapi.component.service;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class a2 implements wv4.h {
    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_14beccb0";
    }

    @Override // wv4.h
    public void haveSpecifiedResource(String projectId, String name, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        m2.j("Luggage.WAUDRFeatureService", "haveSpecifiedResource: " + projectId + ", " + name + ", " + i16 + ", " + i17 + ", " + i18, null);
    }
}
