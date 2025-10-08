package pe0;

import java.lang.ref.WeakReference;
import java.util.List;

/* loaded from: classes7.dex */
public class j {

    /* renamed from: a */
    public final List f326708a;

    public j(List ppcList) {
        kotlin.jvm.internal.o.g(ppcList, "ppcList");
        this.f326708a = ppcList;
    }

    public static /* synthetic */ ct4.u b(j jVar, ct4.z zVar, WeakReference weakReference, int i16, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: attach");
        }
        if ((i16 & 2) != 0) {
            weakReference = null;
        }
        return jVar.a(zVar, weakReference);
    }

    public final ct4.u a(ct4.z pipelineState, WeakReference weakReference) {
        kotlin.jvm.internal.o.g(pipelineState, "pipelineState");
        String bizName = "CommonImageLoader@" + (System.currentTimeMillis() % 4);
        i iVar = weakReference != null ? new i(weakReference) : null;
        List componentList = this.f326708a;
        kotlin.jvm.internal.o.g(componentList, "componentList");
        kotlin.jvm.internal.o.g(bizName, "bizName");
        ct4.r rVar = new ct4.r(ph5.n0.V0(componentList), pipelineState, bizName, iVar, true);
        rVar.d();
        return new ct4.u(new WeakReference(rVar));
    }
}
