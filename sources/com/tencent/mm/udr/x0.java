package com.tencent.mm.udr;

import com.tencent.mm.udr.api.WxUdrResource;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class x0 implements wv4.h {
    @Override // wv4.h
    public boolean addToPeriod() {
        return true;
    }

    @Override // wv4.h
    public HashMap getParameter() {
        return null;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_aea21419";
    }

    @Override // wv4.h
    public void haveSpecifiedResource(String projectId, String name, int i16, int i17, int i18) {
        kotlin.jvm.internal.o.g(projectId, "projectId");
        kotlin.jvm.internal.o.g(name, "name");
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) {
        kotlin.jvm.internal.o.g(resource, "resource");
    }
}
