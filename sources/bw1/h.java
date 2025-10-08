package bw1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;

/* loaded from: classes8.dex */
public class h implements wv4.h {
    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_099f9dd6";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource wxUdrResource) {
        m2.j("UdrLibWechatAccessoryFeatureService", "[postProcess] name: %s, md5: %s, path: %s", wxUdrResource.f184879e, wxUdrResource.f184882h, wxUdrResource.f184884m);
    }
}
