package com.tencent.mm.plugin.appbrand.backgroundrunning;

import android.app.NotificationManager;
import android.content.Context;
import com.tencent.mm.autogen.events.VoipEvent;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.p5;
import com.tencent.mm.sdk.platformtools.x8;
import dl.x00;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes8.dex */
public class b1 extends bv4.w implements x0 {

    /* renamed from: i */
    public static NotificationManager f72537i;

    /* renamed from: d */
    public LinkedHashMap f72538d;

    /* renamed from: f */
    public List f72540f;

    /* renamed from: h */
    public final IListener f72542h;

    /* renamed from: e */
    public final HashSet f72539e = new HashSet();

    /* renamed from: g */
    public final l5 f72541g = new z0(this);

    public b1() {
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f72542h = new IListener<VoipEvent>(b0Var) { // from class: com.tencent.mm.plugin.appbrand.backgroundrunning.MMBackgroundRunningManagerService$2
            {
                this.__eventId = -797557590;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                VoipEvent voipEvent = (VoipEvent) iEvent;
                if (voipEvent == null) {
                    return false;
                }
                x00 x00Var = voipEvent.f52286g;
                m2.j("MicroMsg.MMBackgroundRunningManagerService", "receive VoipEvent:[%s, %s]", Integer.valueOf(x00Var.f214529f), Integer.valueOf(x00Var.f214525b));
                int i16 = x00Var.f214525b;
                if (i16 != 7 && i16 != 3) {
                    return false;
                }
                this.f72527d.aa();
                return false;
            }
        };
    }

    public void aa() {
        Iterator it = ((ArrayList) fa()).iterator();
        while (it.hasNext()) {
            AppBrandBackgroundRunningApp appBrandBackgroundRunningApp = (AppBrandBackgroundRunningApp) it.next();
            MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel = new MMBackgroundRunningOperationParcel();
            String str = appBrandBackgroundRunningApp.f72504d;
            mMBackgroundRunningOperationParcel.f72528d = str;
            mMBackgroundRunningOperationParcel.f72529e = 72;
            mMBackgroundRunningOperationParcel.f72530f = 2;
            if (!x8.K0(str)) {
                m2.j("MicroMsg.MMBackgroundRunningManagerService", "sendOperation from MM process, operation:%s", mMBackgroundRunningOperationParcel);
                com.tencent.mm.plugin.appbrand.ipc.j0.b(mMBackgroundRunningOperationParcel.f72528d, mMBackgroundRunningOperationParcel);
            }
        }
    }

    public void da() {
        Iterator it = ((ArrayList) fa()).iterator();
        while (it.hasNext()) {
            AppBrandBackgroundRunningApp appBrandBackgroundRunningApp = (AppBrandBackgroundRunningApp) it.next();
            MMBackgroundRunningOperationParcel mMBackgroundRunningOperationParcel = new MMBackgroundRunningOperationParcel();
            String str = appBrandBackgroundRunningApp.f72504d;
            mMBackgroundRunningOperationParcel.f72528d = str;
            mMBackgroundRunningOperationParcel.f72529e = 20;
            mMBackgroundRunningOperationParcel.f72530f = 2;
            if (!x8.K0(str)) {
                m2.j("MicroMsg.MMBackgroundRunningManagerService", "sendOperation from MM process, operation:%s", mMBackgroundRunningOperationParcel);
                com.tencent.mm.plugin.appbrand.ipc.j0.b(mMBackgroundRunningOperationParcel.f72528d, mMBackgroundRunningOperationParcel);
            }
        }
    }

    public List fa() {
        LinkedHashMap linkedHashMap = this.f72538d;
        return linkedHashMap == null ? new ArrayList() : new ArrayList(linkedHashMap.values());
    }

    /* JADX WARN: Removed duplicated region for block: B:159:0x01e3  */
    /* JADX WARN: Removed duplicated region for block: B:180:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void ga(com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningOperationParcel r9) {
        /*
            Method dump skipped, instructions count: 521
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.backgroundrunning.b1.ga(com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningOperationParcel):void");
    }

    public final void ma(List list) {
        String string;
        if (list == null || list.isEmpty()) {
            string = null;
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(String.valueOf(list.size()));
            sb6.append("|");
            Iterator it = list.iterator();
            sb6.append(((AppBrandBackgroundRunningApp) it.next()).f72504d);
            while (it.hasNext()) {
                sb6.append("#");
                sb6.append(((AppBrandBackgroundRunningApp) it.next()).f72504d);
            }
            string = sb6.toString();
        }
        String str = string;
        m2.j("MicroMsg.MMBackgroundRunningManagerService", "report background running app list changed, note:%s", str);
        v.a(null, 0, System.currentTimeMillis(), 6, str, 0);
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        m2.j("MicroMsg.MMBackgroundRunningManagerService", "onRegister MMBackgroundRunningManagerService", null);
        ((p5) bv4.n0.c(p5.class)).aa(this.f72541g);
        this.f72538d = new LinkedHashMap();
        m2.j("MicroMsg.AppBrandForegroundNotificationManager", "startListening", null);
        if (c0.f72544a == null) {
            c0.f72544a = new b0();
        }
        if (bv4.n0.h(x0.class)) {
            x0 x0Var = (x0) bv4.n0.c(x0.class);
            w0 w0Var = c0.f72544a;
            b1 b1Var = (b1) x0Var;
            if (w0Var == null) {
                b1Var.getClass();
            } else {
                synchronized (b1Var.f72539e) {
                    b1Var.f72539e.add(w0Var);
                }
            }
        }
        if (this.f72540f == null) {
            this.f72540f = new ArrayList();
            for (String str : com.tencent.mm.plugin.appbrand.task.s0.f83978h.b()) {
                ((ArrayList) this.f72540f).add(new a1(this, str));
            }
        }
        Iterator it = ((ArrayList) this.f72540f).iterator();
        while (it.hasNext()) {
            a1 a1Var = (a1) it.next();
            com.tencent.mm.ipcinvoker.d0.b(a1Var.f72532d, a1Var);
        }
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).getClass();
        com.tencent.mm.plugin.ball.service.s sVarE0 = com.tencent.mm.plugin.ball.service.s.E0();
        if (sVarE0 != null) {
            synchronized (this.f72539e) {
                this.f72539e.add(sVarE0);
            }
        }
        this.f72542h.alive();
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        m2.j("MicroMsg.MMBackgroundRunningManagerService", "onUnregister MMBackgroundRunningManagerService", null);
        da();
        ((p5) bv4.n0.c(p5.class)).ga(this.f72541g);
        m2.j("MicroMsg.AppBrandForegroundNotificationManager", "stopListening", null);
        if (c0.f72544a != null) {
            if (bv4.n0.h(x0.class)) {
                x0 x0Var = (x0) bv4.n0.c(x0.class);
                w0 w0Var = c0.f72544a;
                b1 b1Var = (b1) x0Var;
                if (w0Var == null) {
                    b1Var.getClass();
                } else {
                    synchronized (b1Var.f72539e) {
                        b1Var.f72539e.remove(w0Var);
                    }
                }
            }
            c0.f72544a = null;
        }
        Iterator it = ((ArrayList) this.f72540f).iterator();
        while (it.hasNext()) {
            com.tencent.mm.ipcinvoker.d0.j(a3.f181961b, (a1) it.next());
        }
        this.f72540f = null;
        ((vt.i0) ((wt.e0) bv4.n0.c(wt.e0.class))).getClass();
        com.tencent.mm.plugin.ball.service.s sVarE0 = com.tencent.mm.plugin.ball.service.s.E0();
        if (sVarE0 != null) {
            synchronized (this.f72539e) {
                this.f72539e.remove(sVarE0);
            }
        }
        this.f72542h.dead();
        this.f72539e.clear();
        try {
            this.f72538d.clear();
        } catch (ConcurrentModificationException unused) {
        }
        this.f72538d = null;
    }
}
