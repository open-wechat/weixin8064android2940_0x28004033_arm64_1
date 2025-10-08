package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.content.Context;
import android.os.Environment;
import com.tencent.mm.autogen.events.BannerOnInitEvent;
import com.tencent.mm.autogen.events.BannerToAddEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f194916d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f194917e;

    public l(q qVar, Context context) {
        this.f194917e = qVar;
        this.f194916d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        final q qVar = this.f194917e;
        Context context = this.f194916d;
        if (context == null) {
            qVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BannerHelper", "The context is null and stop initializing.", null);
            return;
        }
        if (qVar.f195106s) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BannerHelper", "TabView has destroyed, return.", null);
            return;
        }
        final LinkedList linkedList = new LinkedList();
        final LinkedList linkedList2 = new LinkedList();
        final LinkedList linkedList3 = new LinkedList();
        final LinkedList linkedList4 = new LinkedList();
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<BannerToAddEvent> iListener = new IListener<BannerToAddEvent>(b0Var) { // from class: com.tencent.mm.ui.conversation.BannerHelper$2
            {
                this.__eventId = 1216409744;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                BannerToAddEvent bannerToAddEvent = (BannerToAddEvent) iEvent;
                yp4.b bVar = bannerToAddEvent.f51345g.f213802c;
                if (bVar == null || bVar.f438413h == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.BannerHelper", "banner is null, event:%s", bannerToAddEvent);
                    return false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BannerHelper", "now add banner:%s, hc:%d", bVar, Integer.valueOf(qVar.hashCode()));
                dl.p0 p0Var = bannerToAddEvent.f51345g;
                if (p0Var.f213800a) {
                    linkedList.add(bVar);
                    return false;
                }
                int i16 = p0Var.f213801b;
                if (i16 == 1) {
                    linkedList2.add(bVar);
                    return false;
                }
                if (i16 != 2) {
                    linkedList4.add(bVar);
                    return false;
                }
                linkedList3.add(bVar);
                return false;
            }
        };
        qVar.f195101n = iListener;
        iListener.alive();
        BannerOnInitEvent bannerOnInitEvent = new BannerOnInitEvent();
        bannerOnInitEvent.f51344g.f213729a = (Activity) context;
        bannerOnInitEvent.e();
        BannerToAddEvent bannerToAddEvent = new BannerToAddEvent();
        bannerToAddEvent.f51345g.f213802c = (yp4.b) com.tencent.mm.ui.conversation.banner.j.a(context, com.tencent.mm.ui.conversation.banner.i.MAIN_FRAME_BANNER, null);
        bannerToAddEvent.e();
        yp4.b bVar = (yp4.b) com.tencent.mm.ui.conversation.banner.j.a(context, com.tencent.mm.ui.conversation.banner.i.NET_WARN_BANNER, null);
        BannerToAddEvent bannerToAddEvent2 = new BannerToAddEvent();
        dl.p0 p0Var = bannerToAddEvent2.f51345g;
        p0Var.f213802c = bVar;
        p0Var.f213801b = 1;
        bannerToAddEvent2.e();
        if (Environment.getExternalStorageDirectory().getAbsolutePath().toLowerCase().contains("appclone")) {
            yp4.b bVar2 = (yp4.b) com.tencent.mm.ui.conversation.banner.j.a(context, com.tencent.mm.ui.conversation.banner.i.STORAGE_PERMISSION_BANNER, null);
            BannerToAddEvent bannerToAddEvent3 = new BannerToAddEvent();
            dl.p0 p0Var2 = bannerToAddEvent3.f51345g;
            p0Var2.f213802c = bVar2;
            p0Var2.f213801b = 1;
            bannerToAddEvent3.e();
        }
        yp4.b bVar3 = (yp4.b) com.tencent.mm.ui.conversation.banner.j.a(context, com.tencent.mm.ui.conversation.banner.i.OTHER_ONLINE_BANNER, null);
        BannerToAddEvent bannerToAddEvent4 = new BannerToAddEvent();
        dl.p0 p0Var3 = bannerToAddEvent4.f51345g;
        p0Var3.f213802c = bVar3;
        p0Var3.f213800a = false;
        p0Var3.f213801b = 1;
        bannerToAddEvent4.e();
        com.tencent.mm.ui.conversation.banner.q0 q0Var = (com.tencent.mm.ui.conversation.banner.q0) com.tencent.mm.ui.conversation.banner.j.a(context, com.tencent.mm.ui.conversation.banner.i.TRY_NEW_INIT_BANNER, null);
        BannerToAddEvent bannerToAddEvent5 = new BannerToAddEvent();
        dl.p0 p0Var4 = bannerToAddEvent5.f51345g;
        p0Var4.f213802c = q0Var;
        p0Var4.f213800a = false;
        p0Var4.f213801b = 2;
        bannerToAddEvent5.e();
        com.tencent.mm.ui.conversation.banner.e eVar = (com.tencent.mm.ui.conversation.banner.e) com.tencent.mm.ui.conversation.banner.j.a(context, com.tencent.mm.ui.conversation.banner.i.AD_BANNER, null);
        BannerToAddEvent bannerToAddEvent6 = new BannerToAddEvent();
        dl.p0 p0Var5 = bannerToAddEvent6.f51345g;
        p0Var5.f213802c = eVar;
        p0Var5.f213800a = false;
        p0Var5.f213801b = 3;
        bannerToAddEvent6.e();
        sw4.e eVar2 = (sw4.e) com.tencent.mm.ui.conversation.banner.j.a(context, com.tencent.mm.ui.conversation.banner.i.CHATTING_MONITORED_HINT, new Object[]{pt0.c.Main});
        BannerToAddEvent bannerToAddEvent7 = new BannerToAddEvent();
        dl.p0 p0Var6 = bannerToAddEvent7.f51345g;
        p0Var6.f213802c = eVar2;
        p0Var6.f213800a = true;
        bannerToAddEvent7.e();
        qVar.f195101n.dead();
        LinkedList linkedList5 = new LinkedList();
        linkedList5.addAll(linkedList);
        linkedList5.addAll(linkedList2);
        linkedList5.addAll(linkedList3);
        linkedList5.addAll(linkedList4);
        Collections.sort(linkedList5, new m(qVar));
        ((rd5.t0) rd5.t0.f344539d).B(new n(qVar, linkedList5, linkedList, linkedList2, linkedList3, linkedList4));
    }
}
