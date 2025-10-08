package kz3;

import android.content.Context;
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
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.qh;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import mh4.l2;
import sb0.e3;
import sb0.w2;
import wq4.q84;

/* loaded from: classes4.dex */
public final class b1 extends com.tencent.mm.plugin.sns.ui.listener.h1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f294685d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c1 f294686e;

    public b1(Context context, c1 c1Var) {
        this.f294685d = context;
        this.f294686e = c1Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public void a(ContextMenu menu, View v16, ContextMenu.ContextMenuInfo contextMenuInfo) {
        TimeLineObject timeLine;
        SnsMethodCalculate.markStartTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick$photoMenuListener$1");
        kotlin.jvm.internal.o.g(menu, "menu");
        kotlin.jvm.internal.o.g(v16, "v");
        if (v16.getTag() instanceof qh) {
            Object tag = v16.getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
            qh qhVar = (qh) tag;
            String str = qhVar.f160373a;
            kotlin.jvm.internal.o.e(str, "null cannot be cast to non-null type kotlin.String");
            SnsInfo snsInfoJ1 = l4.ic().J1(str);
            int i16 = qhVar.f160374b;
            HashMap map = fy3.z.f234238i;
            SnsMethodCalculate.markStartTimeMs("recordClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            l4.xd().post(new fy3.c0(snsInfoJ1, i16));
            SnsMethodCalculate.markEndTimeMs("recordClick", "com.tencent.mm.plugin.sns.ui.adapter.SnsTimeLineVendingAdapter");
            fy3.z.l(snsInfoJ1, qhVar.f160374b);
            oq4.l.g("favorite");
            Context context = this.f294685d;
            if (snsInfoJ1 != null && !snsInfoJ1.isAd()) {
                menu.add(0, 2, 0, context.getString(R.string.hjg));
            }
            ExDeviceHaveBindNetworkDeviceEvent exDeviceHaveBindNetworkDeviceEvent = new ExDeviceHaveBindNetworkDeviceEvent();
            exDeviceHaveBindNetworkDeviceEvent.f51489g.f212579c = str;
            exDeviceHaveBindNetworkDeviceEvent.e();
            if (exDeviceHaveBindNetworkDeviceEvent.f51490h.f212685a) {
                menu.add(0, 18, 0, context.getString(R.string.f46479x2));
            }
            com.tencent.mm.plugin.sns.abtest.a.b(menu, snsInfoJ1);
            MenuItem menuItemAdd = menu.add(0, 21, 0, context.getString(R.string.j_f));
            kotlin.jvm.internal.o.f(menuItemAdd, "add(...)");
            int[] iArr = new int[2];
            int width = v16.getWidth();
            int height = v16.getHeight();
            v16.getLocationInWindow(iArr);
            Intent intent = new Intent();
            intent.putExtra("img_gallery_width", width).putExtra("img_gallery_height", height).putExtra("img_gallery_left", iArr[0]).putExtra("img_gallery_top", iArr[1]);
            menuItemAdd.setIntent(intent);
            ((e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
            if (!l2.l()) {
                if (((snsInfoJ1 == null || (timeLine = snsInfoJ1.getTimeLine()) == null || !timeLine.isExcerpt) ? false : true) || !((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ma(2, 5)) {
                    menu.add(0, 26, 0, context.getString(R.string.f47173cg4));
                } else {
                    menu.add(0, 36, 0, ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).ga(2, 5));
                    ((sb0.e) ((tb0.p0) bv4.n0.c(tb0.p0.class))).sa(2, 5, tb0.o0.f362981d);
                }
                kotlin.jvm.internal.o.d(snsInfoJ1);
                TimeLineObject timeLine2 = snsInfoJ1.getTimeLine();
                kotlin.jvm.internal.o.f(timeLine2, "getTimeLine(...)");
                q84 q84Var = qhVar.f160374b < timeLine2.ContentObj.f408750h.size() ? (q84) timeLine2.ContentObj.f408750h.get(qhVar.f160374b) : new q84();
                ChatImageWebSearchActionStruct chatImageWebSearchActionStruct = new ChatImageWebSearchActionStruct();
                chatImageWebSearchActionStruct.t("");
                chatImageWebSearchActionStruct.r(pw3.x0.t0(snsInfoJ1.field_snsId));
                chatImageWebSearchActionStruct.f52909f = 10;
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
        SnsMethodCalculate.markEndTimeMs("onMMCreateContextMenu", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick$photoMenuListener$1");
    }

    @Override // com.tencent.mm.plugin.sns.ui.listener.h1
    public boolean b(View view) {
        SnsMethodCalculate.markStartTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick$photoMenuListener$1");
        kotlin.jvm.internal.o.g(view, "view");
        if (!(view.getTag() instanceof qh)) {
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick$photoMenuListener$1");
            return false;
        }
        Object tag = view.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.SnsImageViewTag");
        String str = ((qh) tag).f160373a;
        kotlin.jvm.internal.o.e(str, "null cannot be cast to non-null type kotlin.String");
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            m2.e("MicroMsg.TimelineOnCreateContextMenuListener", "onbindOnSelectedView error,localId:".concat(str), null);
            SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick$photoMenuListener$1");
            return true;
        }
        this.f294686e.e().c(view, str, snsInfoJ1.getTimeLine());
        SnsMethodCalculate.markEndTimeMs("onbindOnSelectedView", "com.tencent.mm.plugin.sns.ui.improve.item.click.ImproveSinglePhotoClick$photoMenuListener$1");
        return true;
    }
}
