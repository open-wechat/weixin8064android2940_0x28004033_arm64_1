package cv;

import com.tencent.mm.autogen.events.ExptChangeEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes8.dex */
public final class n0 extends com.tencent.mm.sdk.event.n {
    public n0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExptChangeEvent event = (ExptChangeEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_biz_timeline_ad_tools, 0) == 1) {
            com.tencent.wechat.mm.biz.c0 c0VarC = a3.f206169a.c();
            if (c0VarC != null) {
                c0VarC.m(1);
            }
        } else {
            com.tencent.wechat.mm.biz.c0 c0VarC2 = a3.f206169a.c();
            if (c0VarC2 != null) {
                c0VarC2.m(0);
            }
        }
        return false;
    }
}
