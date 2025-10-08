package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import ah0.v;
import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import jm2.m1;
import kotlin.Metadata;
import pp2.f5;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/h;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/FinderFeedInfoForVideoPlugin;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes2.dex */
final class h implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString != null) {
            String str = iPCString.f64406d;
            if (!(str == null || str.length() == 0)) {
                FinderObject finderObjectOg = ((w6) ((f5) n0.c(f5.class))).og(v.Y(iPCString.f64406d), null, 184, "");
                if (finderObjectOg == null) {
                    m2.e("MicroMsg.WebViewVideoFinderActionHandler", "getFinderFeedInfo failed finderObject null", null);
                    if (rVar != null) {
                        FinderFeedInfoForVideoPlugin finderFeedInfoForVideoPlugin = new FinderFeedInfoForVideoPlugin();
                        finderFeedInfoForVideoPlugin.f176787d = "";
                        rVar.a(finderFeedInfoForVideoPlugin);
                        return;
                    }
                    return;
                }
                m2.j("MicroMsg.WebViewVideoFinderActionHandler", "getFinderFeedInfo success localFeedId: " + iPCString.f64406d, null);
                if (rVar != null) {
                    FinderFeedInfoForVideoPlugin finderFeedInfoForVideoPlugin2 = new FinderFeedInfoForVideoPlugin();
                    String str2 = iPCString.f64406d;
                    finderFeedInfoForVideoPlugin2.f176787d = str2 != null ? str2 : "";
                    ((w6) ((f5) n0.c(f5.class))).getClass();
                    m1 m1Var = m1.f281151h;
                    finderFeedInfoForVideoPlugin2.f176788e = ((Boolean) m1Var.k(finderObjectOg).f319907d).booleanValue();
                    ((w6) ((f5) n0.c(f5.class))).getClass();
                    jm2.o oVar = jm2.o.f281160e;
                    finderFeedInfoForVideoPlugin2.f176789f = oVar.c(finderObjectOg);
                    ((w6) ((f5) n0.c(f5.class))).getClass();
                    finderFeedInfoForVideoPlugin2.f176790g = m1Var.l(finderObjectOg);
                    ((w6) ((f5) n0.c(f5.class))).getClass();
                    finderFeedInfoForVideoPlugin2.f176791h = oVar.b(finderObjectOg);
                    rVar.a(finderFeedInfoForVideoPlugin2);
                    return;
                }
                return;
            }
        }
        m2.e("MicroMsg.WebViewVideoFinderActionHandler", "getFinderFeedInfo localFeedId invalid", null);
        if (rVar != null) {
            FinderFeedInfoForVideoPlugin finderFeedInfoForVideoPlugin3 = new FinderFeedInfoForVideoPlugin();
            finderFeedInfoForVideoPlugin3.f176787d = "";
            rVar.a(finderFeedInfoForVideoPlugin3);
        }
    }
}
