package us1;

import bv4.n0;
import com.tencent.mm.plugin.downloader.model.m0;
import com.tencent.mm.plugin.downloader_app.model.r0;
import com.tencent.mm.pluginsdk.model.app.k1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;

/* loaded from: classes4.dex */
public class e implements com.tencent.mm.plugin.downloader_app.model.u {
    public void P(int i16, long j16) {
        os1.a aVarC = m0.c(j16);
        if (aVarC == null) {
            return;
        }
        m2.j("MicroMsg.DownloadStatusChangeEventListener", "onDownloadStatusChange, event = %d, appId = %s", Integer.valueOf(i16), aVarC.field_appId);
        if (r0.b(aVarC.field_appId)) {
            if (i16 == 9) {
                String str = aVarC.field_appId;
                r0.d();
                LinkedList linkedList = r0.f91958b;
                if (linkedList.contains(str)) {
                    return;
                }
                r0.f91957a.remove(str);
                linkedList.addFirst(str);
                xs1.b.c(str, 1);
                return;
            }
            if (i16 == 1 || i16 == 7) {
                ds.i0 i0Var = (ds.i0) n0.c(ds.i0.class);
                String str2 = aVarC.field_appId;
                ((cs.c) i0Var).getClass();
                com.tencent.mm.pluginsdk.model.app.m mVarG = com.tencent.mm.pluginsdk.model.app.w.g(str2);
                if (mVarG != null && k1.f(a3.f181960a, mVarG.field_packageName)) {
                    m2.j("MicroMsg.DownloadStatusChangeEventListener", "onDownloadStatusChange, hasInstall", null);
                    return;
                }
                String str3 = aVarC.field_appId;
                r0.d();
                LinkedList linkedList2 = r0.f91957a;
                if (linkedList2.contains(str3)) {
                    return;
                }
                r0.f91958b.remove(str3);
                linkedList2.addFirst(str3);
                xs1.b.c(str3, 0);
            }
        }
    }
}
