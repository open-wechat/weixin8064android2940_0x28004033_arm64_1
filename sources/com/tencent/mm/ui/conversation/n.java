package com.tencent.mm.ui.conversation;

import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.autogen.events.MainUIShowListviewEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f194972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f194973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f194974f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ List f194975g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ List f194976h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q f194977i;

    public n(q qVar, List list, List list2, List list3, List list4, List list5) {
        this.f194977i = qVar;
        this.f194972d = list;
        this.f194973e = list2;
        this.f194974f = list3;
        this.f194975g = list4;
        this.f194976h = list5;
    }

    @Override // java.lang.Runnable
    public void run() {
        final q qVar = this.f194977i;
        boolean z16 = qVar.f195106s;
        List list = this.f194976h;
        List list2 = this.f194975g;
        List list3 = this.f194974f;
        List list4 = this.f194973e;
        List list5 = this.f194972d;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerHelper", "Banner has destroyed.", null);
            qVar.e(list5);
            qVar.a(list5);
            list5.clear();
            list4.clear();
            list3.clear();
            list2.clear();
            list.clear();
            return;
        }
        ((LinkedList) qVar.f195094d).addAll(list4);
        ((LinkedList) qVar.f195095e).addAll(list3);
        ((LinkedList) qVar.f195096f).addAll(list2);
        ((LinkedList) qVar.f195097g).addAll(list);
        List list6 = qVar.f195098h;
        ((LinkedList) list6).addAll(list5);
        qVar.f195105r = true;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<MainUIShowListviewEvent> iListener = new IListener<MainUIShowListviewEvent>(b0Var) { // from class: com.tencent.mm.ui.conversation.BannerHelper$5
            {
                this.__eventId = -599117475;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                q qVar2 = qVar;
                if (qVar2.f195103p.getVisibility() != 0) {
                    qVar2.f195103p.setVisibility(0);
                    View view = qVar2.f195104q;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/conversation/BannerHelper$5", "callback", "(Lcom/tencent/mm/autogen/events/MainUIShowListviewEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/ui/conversation/BannerHelper$5", "callback", "(Lcom/tencent/mm/autogen/events/MainUIShowListviewEvent;)Z", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                return false;
            }
        };
        qVar.f195100m = iListener;
        iListener.alive();
        nt0.n8.b().a(qVar);
        ListAdapter adapter = qVar.f195103p.getAdapter();
        r3 r3Var = adapter instanceof r3 ? (r3) adapter : null;
        if (r3Var != null) {
            r3Var.f195901o = false;
        }
        Iterator it = list6.iterator();
        while (it.hasNext()) {
            qVar.f195103p.addHeaderView(((yp4.b) it.next()).f438413h);
        }
        if (r3Var != null) {
            r3Var.f195901o = true;
            r3Var.v(false, false);
        }
        p pVar = new p(qVar);
        qVar.f195099i = pVar;
        rg0.j1.i();
        rg0.j1.n().a(pVar);
        qVar.h();
    }
}
