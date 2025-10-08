package wv;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import hu0.c3;
import hu0.l0;
import java.lang.ref.WeakReference;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.flow.m2;
import kotlinx.coroutines.flow.q2;
import rg0.j1;
import ti1.q0;

@cv4.b
/* loaded from: classes7.dex */
public final class f extends bv4.w implements xv.x {
    public String aa(String mediaId, WeakReference listenerRef) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        kotlin.jvm.internal.o.g(listenerRef, "listenerRef");
        return l0.f265017a.a(mediaId, listenerRef);
    }

    public m2 da(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        hu0.v vVarCa = c3.Ca();
        if (vVarCa != null) {
            return vVarCa.J3(mediaId);
        }
        return null;
    }

    public m2 fa(String mediaId) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        hu0.v vVarCa = c3.Ca();
        if (vVarCa == null) {
            return null;
        }
        h2 h2VarB = q2.b(3, 0, null, 6, null);
        vVarCa.R3(new hu0.g(vVarCa, mediaId, h2VarB, null));
        return kotlinx.coroutines.flow.l.a(h2VarB);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object ga(java.lang.String r7, kotlin.coroutines.Continuation r8) {
        /*
            r6 = this;
            boolean r0 = r8 instanceof wv.c
            if (r0 == 0) goto L13
            r0 = r8
            wv.c r0 = (wv.c) r0
            int r1 = r0.f417553f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f417553f = r1
            goto L18
        L13:
            wv.c r0 = new wv.c
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f417551d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f417553f
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 != r4) goto L28
            kotlin.ResultKt.throwOnFailure(r8)
            goto L54
        L28:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L30:
            kotlin.ResultKt.throwOnFailure(r8)
            hu0.v r8 = hu0.c3.Ca()
            if (r8 == 0) goto L5d
            r0.f417553f = r4
            th5.n r2 = new th5.n
            kotlin.coroutines.Continuation r0 = uh5.f.b(r0)
            r2.<init>(r0)
            hu0.k r0 = new hu0.k
            r5 = 0
            r0.<init>(r2, r8, r7, r5)
            r8.R3(r0)
            java.lang.Object r8 = r2.a()
            if (r8 != r1) goto L54
            return r1
        L54:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r7 = r8.booleanValue()
            if (r7 == 0) goto L5d
            r3 = r4
        L5d:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r3)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: wv.f.ga(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public dm.l ma(dm.l taskInfo, WeakReference listenerRef) {
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        kotlin.jvm.internal.o.g(listenerRef, "listenerRef");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSCJavaHelper", "startCdnDownload taskInfo field_mediaId:" + taskInfo.field_mediaId, null);
        hu0.v vVarCa = c3.Ca();
        m2 m2VarS3 = vVarCa != null ? vVarCa.S3(taskInfo) : null;
        if (m2VarS3 == null) {
            return null;
        }
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope == null) {
            return taskInfo;
        }
        us4.i.d(lifecycleScope, null, new hu0.z(m2VarS3, listenerRef, null), 1, null);
        return taskInfo;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        if (a3.q()) {
            ((q0) ((co4.q) n0.c(co4.q.class))).getClass();
            nl.d0.f312535a.b(new e(this));
        }
    }

    public dm.l sa(dm.l taskInfo, WeakReference listenerRef) {
        kotlin.jvm.internal.o.g(taskInfo, "taskInfo");
        kotlin.jvm.internal.o.g(listenerRef, "listenerRef");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Cdn.CdnFSCJavaHelper", "startCdnUpload taskInfo field_mediaId:" + taskInfo.field_mediaId, null);
        hu0.v vVarCa = c3.Ca();
        m2 m2VarT3 = vVarCa != null ? vVarCa.T3(taskInfo) : null;
        if (m2VarT3 == null) {
            return null;
        }
        LifecycleScope lifecycleScope = j1.b().f345549g.f345451e;
        if (lifecycleScope == null) {
            return taskInfo;
        }
        us4.i.d(lifecycleScope, null, new hu0.b0(m2VarT3, listenerRef, null), 1, null);
        return taskInfo;
    }
}
