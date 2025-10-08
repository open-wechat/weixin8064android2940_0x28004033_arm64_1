package up3;

import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class a0 implements wv4.h {

    /* renamed from: d, reason: collision with root package name */
    public final String f374701d = q7.b("care_mode_hearing_aid");

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_902ac54f";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) throws Throwable {
        kotlin.jvm.internal.o.g(resource, "resource");
        w6.R(resource.getPath(), this.f374701d);
    }
}
