package rf0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;

/* loaded from: classes8.dex */
public class d implements wv4.h {
    @Override // wv4.h
    public boolean addToPeriod() {
        return false;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_6d2cb220";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource wxUdrResource) {
        m2.j("Kara.DiscoveryReddotEnv.UDRResource", "project_id:%s, name:%s, size:%s", wxUdrResource.f184878d, wxUdrResource.f184879e, String.valueOf(wxUdrResource.size));
        e.f344876f.e();
    }
}
