package bw4;

import com.tencent.mm.udr.api.WxUdrResource;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c1;
import wv4.h;

/* loaded from: classes.dex */
public final class e implements h {
    @Override // wv4.h
    public boolean addToPeriod() {
        return false;
    }

    @Override // wv4.h
    public HashMap getParameter() {
        return c1.h(new l("HasPostFinder", 1L));
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_24f21f76";
    }

    @Override // wv4.h
    public List getProjectIdList() {
        return null;
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) {
        o.g(resource, "resource");
    }
}
