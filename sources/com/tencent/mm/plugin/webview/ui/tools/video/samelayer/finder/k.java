package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import fk2.f3;
import kotlin.Metadata;
import pp2.f5;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/k;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCLong;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class k implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        Long lValueOf = null;
        if (iPCString != null) {
            String str = iPCString.f64406d;
            if (!(str == null || str.length() == 0)) {
                f5 f5Var = (f5) n0.c(f5.class);
                String str2 = iPCString.f64406d;
                if (str2 == null) {
                    str2 = "";
                }
                w6 w6Var = (w6) f5Var;
                w6Var.getClass();
                m2.j("Finder.FinderCommonFeatureService", "tryGetFinderVideoInfoForSearch", null);
                try {
                    lf0.g gVar = new lf0.g(str2);
                    String strOptString = gVar.optString("nonceId");
                    String strOptString2 = gVar.optString("exportId");
                    FinderObject finderObjectOg = w6Var.og(0L, strOptString, 6, strOptString2 == null ? "" : strOptString2);
                    if (finderObjectOg != null) {
                        bv4.m mVarC = n0.c(f3.class);
                        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                        ((f3) mVarC).se(finderObjectOg, 6, null);
                    }
                    if (finderObjectOg != null) {
                        lValueOf = Long.valueOf(finderObjectOg.getId());
                    }
                } catch (Throwable th6) {
                    m2.s("Finder.FinderCommonFeatureService", "tryGetFinderObjectFromMp e:" + th6, null);
                }
                if (rVar != null) {
                    rVar.a(new IPCLong(lValueOf != null ? lValueOf.longValue() : 0L));
                    return;
                }
                return;
            }
        }
        m2.e("MicroMsg.WebViewVideoFinderActionHandler", "getFinderPlayInfo data invalid", null);
        if (rVar != null) {
            rVar.a(new IPCLong(0L));
        }
    }
}
