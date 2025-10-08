package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import bv4.n0;
import com.tencent.mm.autogen.events.OnFinderVideoPluginBackgroundEvent;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.protocal.protobuf.FinderObject;
import dz0.a8;
import dz0.w6;
import fk2.b4;
import fk2.d4;
import fk2.k4;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Metadata;
import nt0.kc;
import oh5.f0;
import pp2.f5;
import pp2.i9;
import wq4.al2;
import wq4.st2;
import wq4.u06;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/c;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes2.dex */
final class c implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        st2 st2Var;
        Object next;
        WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper = (WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper) obj;
        if (webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper != null && (st2Var = webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper.f176794d) != null) {
            a8 a8Var = (a8) ((i9) n0.c(i9.class));
            a8Var.getClass();
            LinkedList linkedList = a8Var.f217062d;
            Iterator it = linkedList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                d4 d4Var = (d4) next;
                FinderObject finderObject = (FinderObject) st2Var.getCustom(0);
                if ((finderObject != null ? finderObject.getId() : 0L) == d4Var.f230251a) {
                    break;
                }
            }
            d4 d4Var2 = (d4) next;
            al2 al2Var = new al2();
            al2Var.set(5, 184);
            al2Var.set(1, ((w6) ((f5) n0.c(f5.class))).lc(26, 33, al2Var.getInteger(5)));
            if (d4Var2 != null) {
                long jC = kc.c();
                d4Var2.f230269j = jC;
                d4Var2.M = jC - d4Var2.f230253b;
                b4 b4Var = d4.f230249p0;
                u06 u06VarD = b4Var.d(d4Var2, al2Var);
                StringBuilder sb6 = new StringBuilder("stat:");
                b4Var.c(u06VarD, "stopPlayVideoInMp");
                sb6.append(f0.f319900a);
                vc5.g.c("stopPlayVideoInMp", sb6.toString());
                k4 k4Var = k4.f230413a;
                LinkedList linkedList2 = new LinkedList();
                linkedList2.add(u06VarD);
                k4Var.b(linkedList2, al2Var, 0);
                linkedList.remove(d4Var2);
            }
        }
        OnFinderVideoPluginBackgroundEvent onFinderVideoPluginBackgroundEvent = new OnFinderVideoPluginBackgroundEvent();
        onFinderVideoPluginBackgroundEvent.f51918g.getClass();
        onFinderVideoPluginBackgroundEvent.e();
        if (rVar != null) {
            rVar.a(IPCVoid.f64407d);
        }
    }
}
