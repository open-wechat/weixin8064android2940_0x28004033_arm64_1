package com.tencent.mm.plugin.sns.ui.listener;

import android.content.Intent;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.ExDeviceHaveBindNetworkDeviceEvent;
import com.tencent.mm.autogen.mmdata.rpt.ChatImageWebSearchActionStruct;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.SnsCommentDetailUI;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.qh;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import mh4.l2;
import sb0.e3;
import sb0.w2;
import wq4.q84;

/* loaded from: classes4.dex */
public class r extends h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f159842d;

    public r(i iVar) {
        this.f159842d = iVar;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public void a(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        SnsMethodCalculate.markStartTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$16");
        if (view != null && (view.getTag() instanceof qh)) {
            qh qhVar = (qh) view.getTag();
            String str = qhVar.f160373a;
            SnsInfo snsInfoJ1 = l4.ic().J1(str);
            oq4.l.g("favorite");
            i iVar = this.f159842d;
            if (snsInfoJ1 != null && !snsInfoJ1.isAd()) {
                contextMenu.add(0, 2, 0, i.s(iVar).getString(R.string.hjg));
            }
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            exDeviceHaveBindNetworkDeviceEvent.f51489g.f212579c = str;
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                contextMenu.add(0, 18, 0, i.s(iVar).getString(R.string.f46479x2));
            }
            com.tencent.mm.plugin.sns.abtest.a.b(contextMenu, snsInfoJ1);
            MenuItem menuItemAdd = contextMenu.add(0, 21, 0, i.s(iVar).getString(R.string.j_f));
            int[] iArr = new int[2];
            int width = view.getWidth();
            int height = view.getHeight();
            view.getLocationInWindow(iArr);
            Intent intent = new Intent();
            intent.putExtra("img_gallery_width", width).putExtra("img_gallery_height", height).putExtra("img_gallery_left", iArr[0]).putExtra("img_gallery_top", iArr[1]);
            menuItemAdd.setIntent(intent);
            if ((i.s(iVar) instanceof SnsTimeLineUI) || (i.s(iVar) instanceof ImproveSnsTimelineUI) || (i.s(iVar) instanceof SnsCommentDetailUI)) {
                ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
                if (!l2.l()) {
                    if (snsInfoJ1.getTimeLine().isExcerpt || !((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(2, 5)) {
                        contextMenu.add(0, 26, 0, i.s(iVar).getString(R.string.f47173cg4));
                    } else {
                        contextMenu.add(0, 36, 0, ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ga(2, 5));
                        ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).sa(2, 5, tb0.o0.f362981d);
                    }
                    int i16 = ((i.s(iVar) instanceof SnsTimeLineUI) || (i.s(iVar) instanceof ImproveSnsTimelineUI)) ? 10 : 7;
                    TimeLineObject timeLine = snsInfoJ1.getTimeLine();
                    q84 q84Var = qhVar.f160374b < timeLine.ContentObj.f408750h.size() ? (q84) timeLine.ContentObj.f408750h.get(qhVar.f160374b) : new q84();
                    ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
                    chatImageWebSearchActionStruct.t("");
                    chatImageWebSearchActionStruct.r(pw3.x0.t0(snsInfoJ1.field_snsId));
                    chatImageWebSearchActionStruct.f52909f = i16;
                    chatImageWebSearchActionStruct.f52908e = 1;
                    chatImageWebSearchActionStruct.f52910g = 81;
                    chatImageWebSearchActionStruct.q("");
                    chatImageWebSearchActionStruct.p("");
                    chatImageWebSearchActionStruct.s(rj.k.e(f6.d(l4.ga(), q84Var.f408099d) + pw3.x0.L(q84Var)));
                    chatImageWebSearchActionStruct.f52916m = System.currentTimeMillis();
                    chatImageWebSearchActionStruct.k();
                    ((w2) ((tb0.z0) bv4.n0.c(tb0.z0.class))).getClass();
                    mh4.e3.m(chatImageWebSearchActionStruct);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$16");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$16");
        if (!(view.getTag() instanceof qh)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$16");
            return false;
        }
        String str = ((qh) view.getTag()).f160373a;
        this.f159842d.f159803k.c(view, str, l4.ic().J1(str).getTimeLine());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.listener.TimelineClickListener$16");
        return true;
    }
}
