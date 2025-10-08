package hd2;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.udr.api.WxUdrResource;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;
import ph5.n0;

/* loaded from: classes.dex */
public final class j implements wv4.h {
    @Override // wv4.h
    public HashMap getParameter() {
        HashMap map = new HashMap();
        t tVar = t.f260675a;
        Iterator it = t.f260676b.iterator();
        while (it.hasNext()) {
            ((f) it.next()).getClass();
        }
        Set setEntrySet = map.entrySet();
        kotlin.jvm.internal.o.f(setEntrySet, "<get-entries>(...)");
        m2.j("LiveUdrResourceFeatureService", "getParameter:".concat(n0.e0(setEntrySet, null, null, null, 0, null, i.f260648d, 31, null)), null);
        return map;
    }

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_b980a9e4";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) throws Throwable {
        Object next;
        kotlin.jvm.internal.o.g(resource, "resource");
        t tVar = t.f260675a;
        Iterator it = t.f260676b.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((f) next).f260624a, resource.getName())) {
                    break;
                }
            }
        }
        f fVar = (f) next;
        if (fVar != null) {
            m2.j("LiveUdrResourceFeatureService", "postProcess " + fVar + " resourcePostPaht: " + resource.postPath, null);
            if (fVar.f260625b) {
                String str = resource.postPath;
                if (str == null || str.length() == 0) {
                    return;
                }
                String path = resource.getPath();
                String str2 = resource.postPath;
                if (str2 == null) {
                    str2 = "";
                }
                id2.e.a(path, str2);
            }
        }
    }
}
