package x33;

import bv4.n0;
import com.tencent.mm.udr.api.WxUdrResource;
import j23.k0;
import j23.m0;
import java.util.ArrayList;
import java.util.Set;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public abstract class j implements wv4.h {
    @Override // wv4.h
    public void postProcess(WxUdrResource resource) {
        o.g(resource, "resource");
        Set set = k0.f276226a;
        if (((ArrayList) k0.f276229d).contains(resource.getName())) {
            w33.e eVar = (w33.e) ((i) n0.c(i.class));
            eVar.getClass();
            oh5.g gVar = m0.f276238a;
            String strG = resource.g();
            String str = (String) k0.f276236k.get(strG);
            if (str != null) {
                strG = str;
            }
            eVar.Ta(strG, resource.version, resource.getPath());
        }
    }
}
