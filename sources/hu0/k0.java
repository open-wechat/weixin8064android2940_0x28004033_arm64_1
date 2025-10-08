package hu0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public final class k0 {
    public k0(kotlin.jvm.internal.i iVar) {
    }

    public final String a(String mediaId, WeakReference listenerRef) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(listenerRef, "listenerRef");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSCJavaHelper", "cancelDownloadTask taskInfo field_mediaId:".concat(mediaId), null);
        v vVarCa = c3.Ca();
        kotlinx.coroutines.flow.m2 m2VarJ3 = vVarCa != null ? vVarCa.J3(mediaId) : null;
        if (m2VarJ3 == null) {
            return null;
        }
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new x(m2VarJ3, listenerRef, null), 1, null);
        }
        return mediaId;
    }
}
