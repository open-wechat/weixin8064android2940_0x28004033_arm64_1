package fy;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;

/* loaded from: classes8.dex */
public final class r extends x33.j {
    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_b516b52d";
    }

    @Override // wv4.h
    public void haveSpecifiedResource(String projectId, String name, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
        super.haveSpecifiedResource(projectId, name, i16, i17, i18);
        m2.j("MicroMsg.UDRMagicEcsPublicServiceFeatureService", "haveSpecifiedResource projectId " + projectId + ", name " + name + ", version " + i16 + " errNo " + i17 + " errCode " + i18, null);
    }

    @Override // x33.j, wv4.h
    public void postProcess(WxUdrResource resource) {
        kotlin.jvm.internal.o.g(resource, "resource");
        super.postProcess(resource);
        m2.j("MicroMsg.UDRMagicEcsPublicServiceFeatureService", "postProcess " + resource, null);
    }
}
