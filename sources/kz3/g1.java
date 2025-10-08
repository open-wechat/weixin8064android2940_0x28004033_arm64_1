package kz3;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.plugin.sns.model.d7;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import wq4.q84;

/* loaded from: classes4.dex */
public final class g1 extends com.tencent.mm.plugin.sns.ui.listener.h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h1 f294714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f294715e;

    public g1(h1 h1Var, Context context) {
        this.f294714d = h1Var;
        this.f294715e = context;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public void a(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo) {
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick$snsSightMenuListner$1");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        nz3.p pVarC = this.f294714d.c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick$snsSightMenuListner$1");
            return;
        }
        Context context = this.f294715e;
        menu.add(0, 19, 0, context.getString(R.string.b3w));
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("SIGHTCannotTransmitForFav");
        TimeLineObject timeLineObjectM1 = pVarC.m1();
        if (x8.D1(strD, 0) != 0) {
            z16 = false;
        } else {
            if (timeLineObjectM1.ContentObj.f408750h.size() > 0) {
                q84 q84Var = (q84) timeLineObjectM1.ContentObj.f408750h.get(0);
                String str = f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.W(q84Var);
                String strI = d7.i(pVarC.c1(), q84Var);
                boolean zK = w6.k(str);
                boolean zK2 = w6.k(strI);
                m2.j("MicroMsg.TimelineOnCreateContextMenuListener", "config can forward sight, thumb existed %B, video existed %B", Boolean.valueOf(zK), Boolean.valueOf(zK2));
                if (zK && zK2) {
                    z16 = true;
                }
            } else {
                m2.s("MicroMsg.TimelineOnCreateContextMenuListener", "sight item had not attch.", null);
            }
            z16 = false;
        }
        oq4.l.g("favorite");
        menu.add(0, 10, 0, context.getString(R.string.hjg));
        if (z16) {
            m2.j("MicroMsg.TimelineOnCreateContextMenuListener", "snsSightMenuListner local id:".concat(pVarC.c1()), null);
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            exDeviceHaveBindNetworkDeviceEvent.f51489g.f212579c = pVarC.c1();
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                menu.add(0, 18, 0, context.getString(R.string.f46479x2));
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick$snsSightMenuListner$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick$snsSightMenuListner$1");
        kotlin.jvm.internal.o.g(view, "view");
        h1 h1Var = this.f294714d;
        nz3.p pVarC = h1Var.c();
        if (pVarC == null) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick$snsSightMenuListner$1");
            return false;
        }
        h1Var.e().c(view, pVarC.c1(), pVarC.m1());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveVideoClick$snsSightMenuListner$1");
        return true;
    }
}
