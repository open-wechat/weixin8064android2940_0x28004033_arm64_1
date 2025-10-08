package xt;

import av.a2;
import bv4.n0;
import com.tencent.mm.autogen.events.ModNewContactEvent;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import cv.w0;
import dl.vj;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;
import xt.h;
import yt.h3;
import zu4.e;

/* loaded from: classes7.dex */
public abstract class h {

    /* renamed from: a */
    public static Set f427540a;

    /* renamed from: b */
    public static final IListener f427541b;

    /* renamed from: c */
    public static final op4.e f427542c;

    static {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        f427541b = new IListener<ModNewContactEvent>(b0Var) { // from class: com.tencent.mm.feature.biz.BizContactObserver$followBizListener$1
            {
                this.__eventId = 1301753576;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ModNewContactEvent event = (ModNewContactEvent) iEvent;
                o.g(event, "event");
                Set set = h.f427540a;
                vj vjVar = event.f51844g;
                String str = vjVar.f214376a;
                boolean z16 = true;
                if (str == null ? false : ((u1) ((i3) j1.s(i3.class))).fa().n(str, true).o2()) {
                    Set set2 = h.f427540a;
                    if (set2 != null) {
                        String username = vjVar.f214376a;
                        o.f(username, "username");
                        ((HashSet) set2).add(username);
                    }
                    h3 h3Var = (h3) n0.c(h3.class);
                    String str2 = vjVar.f214376a;
                    ((a2) h3Var).getClass();
                    w0 w0Var = w0.f206343a;
                    if (str2 != null && str2.length() != 0) {
                        z16 = false;
                    }
                    if (!z16) {
                        if (!w0Var.a()) {
                            m2.j("MicroMsg.BizFlutterHelper", "fetchContactCreateTimeIfNeed expt is off", null);
                        } else if (e.f447591a.c(str2) > 0) {
                            m2.j("MicroMsg.BizFlutterHelper", "fetchContactCreateTimeIfNeed create time has been fetched", null);
                        } else {
                            LinkedList linkedList = new LinkedList();
                            linkedList.add(str2);
                            w0Var.c(linkedList);
                        }
                    }
                }
                return false;
            }
        };
        f427542c = g.f427539d;
    }
}
