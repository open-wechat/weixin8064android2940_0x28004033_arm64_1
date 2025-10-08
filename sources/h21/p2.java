package h21;

import com.tencent.mm.udr.api.WxUdrResource;

/* loaded from: classes6.dex */
public final class p2 implements wv4.h {

    /* renamed from: d, reason: collision with root package name */
    public static final o2 f258286d = new o2(null);

    @Override // wv4.h
    public String getProjectId() {
        return "ilinkres_97097883";
    }

    @Override // wv4.h
    public void postProcess(WxUdrResource resource) throws Throwable {
        kotlin.jvm.internal.o.g(resource, "resource");
        f258286d.a(resource);
    }
}
