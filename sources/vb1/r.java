package vb1;

import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.xa;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class r implements xa {

    /* renamed from: a */
    public final /* synthetic */ t f380773a;

    public r(t tVar) {
        this.f380773a = tVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.appcache.xa
    public void b(String name, h8 handle) {
        kotlin.jvm.internal.o.g(name, "name");
        kotlin.jvm.internal.o.g(handle, "handle");
        m2.e(this.f380773a.f380777a, "reportWxaPkgParseError name:" + name + ", pkg:" + handle.b(), null);
    }
}
