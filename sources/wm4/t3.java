package wm4;

import java.util.HashMap;

/* loaded from: classes.dex */
public final class t3 implements wv4.h {
    @Override // wv4.h
    public boolean addToPeriod() {
        return true;
    }

    @Override // wv4.h
    public HashMap getParameter() {
        HashMap map = new HashMap();
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        map.put("wevision_version", Integer.valueOf(qa5.i.f334114a));
        return map;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_c42c04f5";
    }
}
