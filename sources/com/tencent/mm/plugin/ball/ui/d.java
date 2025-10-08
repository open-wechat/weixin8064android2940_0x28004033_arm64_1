package com.tencent.mm.plugin.ball.ui;

import com.tencent.mm.plugin.ball.model.BallInfo;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class d implements fi1.f {

    /* renamed from: a */
    public final /* synthetic */ n f87866a;

    public d(n nVar) {
        this.f87866a = nVar;
    }

    @Override // fi1.e
    public void a(BallInfo ballInfo) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ballInfo);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/ui/FloatBallContainer$2", "com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", "onFloatMenuItemClicked", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;)V", this, array);
        m2.j("MicroMsg.FloatBallContainer", "onFloatMenuItemClicked", null);
        n nVar = this.f87866a;
        nVar.f87911m.a(3);
        nVar.f87902d.c(new c(this, ballInfo));
        ie0.a.h(this, "com/tencent/mm/plugin/ball/ui/FloatBallContainer$2", "com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", "onFloatMenuItemClicked", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;)V");
    }

    @Override // fi1.e
    public void b(BallInfo ballInfo, int i16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(ballInfo);
        arrayList.add(Integer.valueOf(i16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ball/ui/FloatBallContainer$2", "com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", "onFloatMenuItemRemoved", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;I)V", this, array);
        m2.j("MicroMsg.FloatBallContainer", "onFloatMenuItemRemoved", null);
        ballInfo.M.f87677m = 9;
        n nVar = this.f87866a;
        nVar.f87900b.P(ballInfo);
        if (!ballInfo.I && nVar.f87913o) {
            nVar.f87911m.a(4);
            nVar.f87902d.setCanAddFloatBallWhenHide(true);
            nVar.i();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/ball/ui/FloatBallContainer$2", "com/tencent/mm/plugin/ball/listener/OnFloatMenuViewListener", "onFloatMenuItemRemoved", "(Lcom/tencent/mm/plugin/ball/model/BallInfo;I)V");
    }
}
